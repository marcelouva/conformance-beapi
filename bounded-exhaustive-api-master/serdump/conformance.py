"""--conformance: evalúa con B-OCL los invariantes OCL del diagrama de clases sobre el diagrama de objetos
de cada instancia, identifica qué objetos los violan y escribe un informe (en inglés básico).

    checker = ConformanceChecker(TextFormatter(abstraction))   # importa BESSER: falla enseguida si falta
    result = checker.check(class_diagram, instances)           # calcula
    ConformanceReport(result, project_path).write(path)        # escribe"""
import re
from dataclasses import dataclass, field
from typing import Any, Dict, List, Tuple

from .bocl import Bocl, is_kind_of
from .buml_editor import InstanceDiagram
from .graph import ObjectGraph, ReadError
from .text_output import TextFormatter

# resultado de un invariante en una instancia
PASS, VIOLATED, NOT_EVALUATED, NO_OBJECTS = "PASS", "VIOLATED", "NOT EVALUATED", "NO OBJECTS"
RESULTS = (PASS, VIOLATED, NOT_EVALUATED, NO_OBJECTS)

# operaciones OCL (x->op(...) o x.op(...)) que bocl.evaluator.Evaluator sabe traducir; cualquier otra
# (isEmpty, notEmpty, sum, matches, first, ...) cae en una rama genérica que no emite nada útil: la expresión
# Python queda incompleta (SyntaxError) o, como en matches(), se reduce a un string que siempre vale True.
BOCL_SUPPORTED_CALLS = {"size", "includes", "excludes", "forAll", "exists", "select", "reject", "collect",
                        "allInstances", "oclIsTypeOf", "today", "addDays"}
BOCL_CALL_HINTS = {
    "isEmpty": "write '->size() = 0' instead of '->isEmpty()'",
    "notEmpty": "write '->size() > 0' instead of '->notEmpty()'",
    "matches": "B-OCL ignores matches(): it always takes it as true",
}
PARSE_FAILED = "The B-OCL interpreter could not parse this constraint correctly."


# ===================================================================================== resultados
@dataclass
class ViolationGroup:
    """Instancias en las que un invariante lo violan los mismos objetos."""
    instances: List[int]                    # en orden
    linked: List[str]                       # objetos enlazados a los culpables, en la primera instancia


@dataclass
class InvariantResult:
    constraint: Any                         # restricción de B-UML (name, expression, context)
    instances: Dict[str, List[int]] = field(default_factory=lambda: {r: [] for r in RESULTS})
    errors: Dict[Tuple[str, ...], List[int]] = field(default_factory=dict)       # explicación -> instancias
    violations: Dict[Tuple[str, ...], ViolationGroup] = field(default_factory=dict)  # culpables -> grupo

    @property
    def name(self) -> str:
        return self.constraint.name


@dataclass
class ConformanceResult:
    domain_name: str
    class_diagram_title: str
    total: int                              # instancias evaluadas
    invariants: List[InvariantResult]       # por nombre
    instances: Dict[str, int]               # PASS / VIOLATED / NOT EVALUATED -> instancias (todos los invariantes)


# ========================================================================================= cálculo
class ConformanceChecker:
    """Evalúa los invariantes y, cuando uno se viola, repite la evaluación objeto por objeto para saber
    QUÉ objetos lo violan; los escribe con la notación del .txt (TextFormatter)."""

    def __init__(self, formatter: TextFormatter):
        self.bocl = Bocl()
        self.formatter = formatter

    def check(self, class_diagram: dict, instances: List[InstanceDiagram]) -> ConformanceResult:
        domain = self.bocl.domain_model(class_diagram)
        constraints = sorted((c for c in domain.constraints if re.search(r"\binv\b", c.expression)),
                             key=lambda c: c.name or "")
        results = [InvariantResult(c) for c in constraints]
        totals = {PASS: 0, VIOLATED: 0, NOT_EVALUATED: 0}
        for item in instances:
            try:
                om = self.bocl.object_model(class_diagram, item.diagram, domain)
            except Exception as e:
                # BESSER no puede representar la instancia (p.ej. una fecha de año <= 0, que Java admite y
                # el tipo date de Python no): ningún invariante se puede evaluar en ella.
                reason = ("BESSER could not convert this instance into a B-UML object model.",
                          f"BESSER message: {getattr(e, 'message', None) or e}")
                for r in results:
                    r.instances[NOT_EVALUATED].append(item.index)
                    r.errors.setdefault(reason, []).append(item.index)
                totals[NOT_EVALUATED] += 1
                continue
            outcomes = [self._check_one(r, item, domain, om) for r in results]
            if VIOLATED in outcomes:
                totals[VIOLATED] += 1
            elif NOT_EVALUATED in outcomes:
                totals[NOT_EVALUATED] += 1
            else:
                totals[PASS] += 1
        return ConformanceResult(domain.name, class_diagram.get("title"), len(instances), results, totals)

    def _check_one(self, r: InvariantResult, item: InstanceDiagram, domain, om) -> str:
        """Evalúa un invariante en una instancia, lo anota en r y devuelve el resultado."""
        c = r.constraint
        context_objects = self._context_objects(om, c.context.name, item.graph)
        if not context_objects:
            r.instances[NO_OBJECTS].append(item.index)
            return NO_OBJECTS
        try:
            ast, context_name = self.bocl.parse(c, domain, om)
            ok = self.bocl.evaluate(ast, om, context_name)
        except Exception as e:
            r.instances[NOT_EVALUATED].append(item.index)
            r.errors.setdefault(tuple(self.explain_error(e, c, domain)), []).append(item.index)
            return NOT_EVALUATED
        if ok:
            r.instances[PASS].append(item.index)
            return PASS
        r.instances[VIOLATED].append(item.index)
        culprits, linked = self.violation_detail(item.graph, ast, om, context_name, context_objects)
        r.violations.setdefault(culprits, ViolationGroup([], linked)).instances.append(item.index)
        return VIOLATED

    @staticmethod
    def _context_objects(om, class_name: str, graph: ObjectGraph) -> list:
        """Objetos de la clase de contexto, en el orden del grafo (om.objects es un set: su orden depende
        de la memoria y cambiaría el informe de una corrida a otra)."""
        order = {oid: i for i, oid in enumerate(graph.objects)}
        return sorted((o for o in om.objects if is_kind_of(o.classifier, class_name)),
                      key=lambda o: order.get(object_name(o), len(order)))

    def violation_detail(self, graph: ObjectGraph, ast, om, context_name, context_objects):
        """Para un invariante violado en una instancia: (líneas con los objetos que lo violan, cada uno con la
        expresión que evaluó B-OCL y su tupla, como clave de agrupación; tuplas de los objetos enlazados a ellos)."""
        lines, culprits = [], []
        for obj in context_objects:
            name = object_name(obj)
            try:
                ok, expression = self.bocl.evaluate_object(ast, om, context_name, obj)
            except Exception as e:
                lines.append(f"{name}: B-OCL could not evaluate it on its own ({type(e).__name__}: {e})")
                continue
            if not ok:
                culprits.append(name)
                lines.append(f"{name}   (B-OCL evaluated: {expression})")
                if name in graph.objects:
                    lines.append(f"    {self.formatter.format_object(graph.objects[name])}")
        if not culprits:
            lines.append("No single object fails on its own: the invariant fails only when all objects are "
                         "evaluated together.")
        linked = [self.formatter.format_object(graph.objects[name]) for name in linked_objects(graph, culprits)]
        return tuple(lines), linked

    def explain_error(self, exc: Exception, constraint, domain) -> List[str]:
        """Explicación en inglés básico de por qué B-OCL no pudo evaluar el invariante, con el mensaje original."""
        calls = unsupported_calls(constraint.expression)
        raw = f"B-OCL message: {type(exc).__name__}: {' '.join(str(exc).split())}"
        if self.bocl.is_syntax_error(exc):
            return [PARSE_FAILED, "The OCL text has a syntax error that the B-OCL grammar does not accept.", raw]
        missing = re.match(r"Property '(\w+)' not found in context '(\w+)'", str(exc))
        if missing:
            prop, context = missing.groups()
            lines = [PARSE_FAILED, f"It looked for '{prop}' in class '{context}' and did not find it."]
            owners = classes_with_property(domain, prop)
            if owners:
                lines.append(f"'{prop}' belongs to class {', '.join(owners)}. If you read it through an iterator "
                             f"variable, write the type of the variable, for example '(x : {owners[0]} | x.{prop})'.")
            if calls:
                lines.append("Even with that fix, B-OCL may still fail:")
                lines += unsupported_note(calls)
            return lines + [raw]
        if isinstance(exc, SyntaxError):
            lines = [PARSE_FAILED, "It translated the constraint into an incomplete Python expression."]
            return lines + unsupported_note(calls) + [raw]
        lines = ["The B-OCL interpreter could not evaluate this constraint correctly."]
        return lines + unsupported_note(calls) + [raw]


def object_name(obj) -> str:
    """Nombre del objeto B-UML (Booking_1, Person_1, ...). Object.name devuelve el atributo 'name' si la
    clase tiene uno (p.ej. Person): el nombre del objeto está en name_."""
    return getattr(obj, "name_", None) or obj.name


def linked_objects(graph: ObjectGraph, names: List[str]) -> List[str]:
    """Objetos enlazados (en cualquier dirección) a los objetos `names`, en el orden del grafo."""
    wanted = set(names)
    linked = set()
    for oid, obj in graph.objects.items():
        for targets in obj.links.values():
            if isinstance(targets, ReadError):
                continue
            if oid in wanted:
                linked.update(targets)
            elif wanted.intersection(targets):
                linked.add(oid)
    return [oid for oid in graph.objects if oid in linked and oid not in wanted]


def classes_with_property(domain, name: str) -> List[str]:
    """Clases del modelo que tienen un atributo o un extremo de asociación con ese nombre."""
    owners = []
    for cls in domain.get_classes():
        try:
            props = set(cls.all_attributes()) | set(cls.all_association_ends())
        except Exception:
            props = set(getattr(cls, "attributes", set()))
        if any(p.name == name for p in props):
            owners.append(cls.name)
    return sorted(owners)


def unsupported_calls(expression: str) -> List[str]:
    """Operaciones OCL de la expresión que B-OCL no soporta, en orden de aparición."""
    found = []
    for name in re.findall(r"(?:->|\.)\s*([A-Za-z_]\w*)\s*\(", expression):
        if name not in BOCL_SUPPORTED_CALLS and name not in found:
            found.append(name)
    return found


def unsupported_note(calls: List[str]) -> List[str]:
    """Líneas del informe que explican las operaciones no soportadas y cómo evitarlas."""
    if not calls:
        return []
    lines = ["It uses OCL operations that B-OCL does not support: " + ", ".join(f"{c}()" for c in calls) + "."]
    lines += [f"Tip: {BOCL_CALL_HINTS[c]}." for c in calls if c in BOCL_CALL_HINTS]
    return lines


# ========================================================================================= informe
class ConformanceReport:
    """El informe de un ConformanceResult: resumen (tabla por invariante) y detalle por invariante (por qué
    no se pudo evaluar y qué objetos lo violan, con las instancias de los mismos objetos juntas).
    max_groups limita los grupos de violaciones que se muestran por invariante (0 = todos)."""

    def __init__(self, result: ConformanceResult, project_path: str = "", max_groups: int = 10):
        self.result = result
        self.project_path = project_path
        self.max_groups = max_groups

    def write(self, path: str):
        with open(path, "w", encoding="utf-8") as f:
            f.write("\n".join(self.lines()) + "\n")

    def lines(self) -> List[str]:
        res = self.result
        lines = ["OCL CONFORMANCE REPORT (B-OCL)",
                 "",
                 f"Project:      {self.project_path}",
                 f"Domain model: {res.domain_name} (class diagram '{res.class_diagram_title}')",
                 f"Checked:      {res.total} instances (one object diagram per BEAPI instance)",
                 f"Invariants:   {len(res.invariants)}",
                 "",
                 "What the results mean:",
                 "  PASS           the invariant is true in the instance.",
                 "  VIOLATED       the invariant is false in the instance.",
                 "  NOT EVALUATED  B-OCL could not evaluate the invariant, so the result is unknown.",
                 "                 It is not counted as a violation.",
                 "  NO OBJECTS     the instance has no object of the context class,",
                 "                 so the invariant is true.",
                 "",
                 "=== SUMMARY ===",
                 ""] + self.summary_lines()
        lines += ["", "=== DETAILS BY INVARIANT ==="]
        for n, r in enumerate(res.invariants, 1):
            lines += [""] + self.invariant_detail(n, r)
        return lines

    def summary_lines(self) -> List[str]:
        """Tabla con un renglón por invariante y el resultado de las instancias con todos juntos."""
        res = self.result
        width = max([len("Invariant")] + [len(r.name) + 2 for r in res.invariants])
        lines = ["Invariant".ljust(width) + "".join(f"  {r}" for r in RESULTS),
                 "-" * width + "".join("  " + "-" * len(r) for r in RESULTS)]
        warned = False
        for r in res.invariants:
            mark = " *" if r.instances[PASS] and unsupported_calls(r.constraint.expression) else ""
            warned = warned or bool(mark)
            lines.append((r.name + mark).ljust(width)
                         + "".join(f"  {len(r.instances[x]):>{len(x)}}" for x in RESULTS))
        if warned:
            lines += ["", "* B-OCL does not support some operations of this invariant: its PASS results",
                      "  may be wrong (see the details)."]
        total = res.total
        lines += ["",
                  "Instances (all invariants together):",
                  f"  {res.instances[PASS]} of {total} pass every invariant.",
                  f"  {res.instances[VIOLATED]} of {total} violate at least one invariant.",
                  f"  {res.instances[NOT_EVALUATED]} of {total} have no violation, but some invariant could not be "
                  f"evaluated."]
        return lines

    def invariant_detail(self, n: int, r: InvariantResult) -> List[str]:
        """Bloque de un invariante: resultados, por qué no se pudo evaluar y qué objetos lo violan."""
        c, total = r.constraint, self.result.total
        lines = [f"[{n}] {c.name}", f"    {' '.join(c.expression.split())}"]
        present = [x for x in RESULTS if r.instances[x]]
        if len(present) == 1:
            lines.append(f"    Result: {present[0]} in all {total} instances.")
        else:
            lines.append("    Result:")
            lines += [f"      {x:<13} {len(r.instances[x]):>5} instances: {compact_ranges(r.instances[x])}"
                      for x in present]

        calls = unsupported_calls(c.expression)
        if r.instances[PASS] and calls:
            lines += ["", "    Warning: B-OCL may report PASS even if the invariant is false."]
            lines += [f"    {line}" for line in unsupported_note(calls)]

        for explanation, idx in r.errors.items():
            where = "all instances" if len(idx) == total else f"instances {compact_ranges(idx)}"
            lines += ["", f"    Why it could not be evaluated ({where}):"]
            lines += [f"      {line}" for line in explanation]

        if r.violations:
            groups = sorted(r.violations.items(), key=lambda kv: kv[1].instances[0])   # por primera instancia
            lines += ["", "    Objects that violate it (instances with the same objects are shown together):"]
            shown = groups if self.max_groups <= 0 else groups[:self.max_groups]
            for culprits, group in shown:
                idx = group.instances
                title = f"Instance {idx[0]}" if len(idx) == 1 else \
                    f"Instances {compact_ranges(idx)} ({len(idx)} instances)"
                lines += ["", f"      {title}:"]
                lines += [f"        {line}" for line in culprits]
                if group.linked:
                    lines.append(f"        Linked objects (instance {idx[0]}):")
                    lines += [f"            {line}" for line in group.linked]
            if len(shown) < len(groups):
                rest = groups[len(shown):]
                lines += ["", f"      ... and {len(rest)} more groups "
                              f"({sum(len(g.instances) for _, g in rest)} instances). "
                              f"Use --conformance-groups 0 to see all of them."]
        return lines


def compact_ranges(numbers: List[int]) -> str:
    """[1, 2, 3, 7, 9, 10] -> '1-3, 7, 9-10'."""
    parts, numbers = [], sorted(numbers)
    i = 0
    while i < len(numbers):
        j = i
        while j + 1 < len(numbers) and numbers[j + 1] == numbers[j] + 1:
            j += 1
        parts.append(str(numbers[i]) if i == j else f"{numbers[i]}-{numbers[j]}")
        i = j + 1
    return ", ".join(parts)
