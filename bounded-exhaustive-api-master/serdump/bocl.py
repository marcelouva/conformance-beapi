"""Adaptador de BESSER y B-OCL: lo único del paquete que los importa, y sólo al crear un Bocl (con
--conformance). Sin --conformance el paquete usa sólo la biblioteca estándar.

Cómo evalúa B-OCL (bocl.OCLWrapper + bocl.evaluator.Evaluator):
  1. el invariante se parsea con la gramática ANTLR de BESSER (BOCLLexer/BOCLParser) y BOCLVisitorImpl
     construye un AST con los elementos del modelo de dominio (Property, OperationCallExpression, ...);
  2. Evaluator recorre el AST para CADA objeto de la clase de contexto y arma una expresión Python
     reemplazando self.atributo por su valor en ese objeto; une las de todos los objetos con 'and';
  3. evalúa esa expresión con eval(): True = se cumple, False = se viola, excepción = no evaluable."""
import os
import sys
from typing import Tuple

from .editor_v4 import for_besser
from .errors import SerDumpError


class Bocl:
    """Operaciones de BESSER/B-OCL que usa la conformidad, con nombre y tipos claros."""

    def __init__(self):
        _make_besser_importable()
        try:
            from antlr4 import CommonTokenStream, InputStream
            from besser.BUML.metamodel.object import Link, LinkEnd
            from besser.BUML.notations.ocl.BOCLLexer import BOCLLexer
            from besser.BUML.notations.ocl.BOCLParser import BOCLParser
            from besser.BUML.notations.ocl.error_handling import BOCLErrorListener, BOCLSyntaxError
            from besser.BUML.notations.ocl.visitor import BOCLVisitorImpl
            from besser.utilities.web_modeling_editor.backend.services.converters import (
                process_class_diagram, process_object_diagram)
            from bocl.evaluator import Evaluator
        except ModuleNotFoundError as e:
            raise SerDumpError(f"--conformance: falta el módulo '{e.name}'. Use el python del entorno virtual "
                               f"de BESSER (p.ej. ../venv/bin/python ser_dump.py ...) o instale sus dependencias "
                               f"(pip install -r <BESSER>/requirements.txt)")
        self._CommonTokenStream, self._InputStream = CommonTokenStream, InputStream
        self._BOCLLexer, self._BOCLParser, self._BOCLVisitorImpl = BOCLLexer, BOCLParser, BOCLVisitorImpl
        self._BOCLErrorListener, self._BOCLSyntaxError = BOCLErrorListener, BOCLSyntaxError
        self._process_class_diagram, self._process_object_diagram = process_class_diagram, process_object_diagram
        self._Link, self._LinkEnd, self._Evaluator = Link, LinkEnd, _kind_of_evaluator(Evaluator)

    # ------------------------------------------------------------------------------ modelos
    def domain_model(self, class_diagram: dict):
        """DomainModel de B-UML del diagrama de clases del editor (con sus restricciones OCL)."""
        return self._process_class_diagram(for_besser(class_diagram))

    def object_model(self, class_diagram: dict, diagram: dict, domain):
        """ObjectModel de B-UML de un diagrama de objetos del editor.

        Los objetos los crea BESSER (process_object_diagram); los links se crean acá, porque BESSER elige
        el extremo de la asociación por el tipo del objeto y falla cuando la herencia tiene más de un
        nivel (Adam -> Man -> Person: 'Expected 2 link ends but got 0') y, en asociaciones reflexivas
        (Person - Person), conecta ambos extremos al objeto origen. Acá el extremo se elige por rol: el
        origen del ObjectLink corresponde al rol 'source' de la relación del diagrama de clases."""
        model = diagram["model"]

        def is_link(r):
            return r.get("type") == "ObjectLink"

        objects_only = dict(model, referenceDiagramData=for_besser(class_diagram)["model"],
                            relationships={k: r for k, r in model["relationships"].items() if not is_link(r)})
        om = self._process_object_diagram(for_besser(dict(diagram, model=objects_only)), domain)
        # name_ y no name: si la clase tiene un atributo 'name' (Author, Library), Object.name devuelve su valor
        objects = {(getattr(o, "name_", None) or o.name): o for o in om.objects}
        element_name = {k: e["name"] for k, e in model["elements"].items()}
        class_relationships = class_diagram["model"]["relationships"]
        class_name = {k: e.get("name") for k, e in class_diagram["model"]["elements"].items()}
        for r in filter(is_link, model["relationships"].values()):
            rel = class_relationships[r["associationId"]]
            sides = {side: (rel[side].get("role") or class_name[rel[side]["element"]].lower(),
                            class_name[rel[side]["element"]]) for side in ("source", "target")}
            association = find_association(domain, rel.get("name"), sides.values())
            ends = {e.name: e for e in association.ends}
            connections = []
            for side, (role, _) in sides.items():
                obj = objects[element_name[r[side]["element"]]]
                connections.append(self._LinkEnd(name=f"{role}_end", association_end=ends[role], object=obj))
            self._Link(name=r.get("name") or association.name, association=association, connections=connections)
        return om

    # ------------------------------------------------------------------------- invariantes
    def parse(self, constraint, domain, om) -> Tuple[object, str]:
        """(AST del invariante, nombre de la clase de contexto), como bocl.OCLWrapper.evaluate."""
        listener = self._BOCLErrorListener()
        lexer = self._BOCLLexer(self._InputStream(constraint.expression))
        lexer.removeErrorListeners()
        lexer.addErrorListener(listener)
        parser = self._BOCLParser(self._CommonTokenStream(lexer))
        parser.removeErrorListeners()
        parser.addErrorListener(listener)
        tree = parser.oclFile()
        if listener.has_errors():
            raise self._BOCLSyntaxError(listener.errors)
        visitor = self._BOCLVisitorImpl(domain, om, constraint.context)
        return visitor.visit(tree), visitor.context_name

    def evaluate(self, ast, om, context_name) -> bool:
        """Resultado del invariante en el modelo de objetos (todos los objetos de contexto juntos)."""
        return bool(self._Evaluator().evaluate(ast, om, context_name))

    def evaluate_object(self, ast, om, context_name, obj) -> Tuple[bool, str]:
        """(resultado, expresión Python) para UN objeto de contexto: el mismo cálculo que evaluate, sin la
        conjunción sobre todos los objetos. Sirve para saber qué objeto viola el invariante."""
        ev = self._Evaluator()
        ev.om, ev.context_name = om, context_name
        expression = [""]
        ev.update_logical_exp(ast, expression, obj)
        ev._preprocess(expression)
        return bool(eval(expression[0])), expression[0].strip()

    def is_syntax_error(self, exc: Exception) -> bool:
        return isinstance(exc, self._BOCLSyntaxError)


def is_kind_of(classifier, class_name: str) -> bool:
    """El objeto de esta clase es instancia de class_name (ella misma o una superclase), como en OCL."""
    if classifier.name == class_name:
        return True
    parents = getattr(classifier, "all_parents", None)          # los tipos primitivos no tienen herencia
    return parents is not None and any(p.name == class_name for p in parents())


def _kind_of_evaluator(Evaluator):
    """Evaluator de B-OCL con dos correcciones: la herencia y las asociaciones reflexivas.

    Herencia: elige los objetos por 'es de la clase o de una subclase'.
    B-OCL compara el nombre exacto de la clase al elegir los objetos de contexto, en allInstances() y
    en los iteradores (closure, forAll, ...). Con herencia (Person <- Man <- Adam) un invariante de
    Person no veía a ningún Man ni Woman.

    Asociaciones reflexivas: al navegar un rol, B-OCL devuelve el objeto de ese extremo en todos los links
    del objeto, aunque sea él mismo. Si Adam tiene de progenitora a Eve, Eve.parents daba [Eve] y no []."""
    from bocl.evaluator import LoopExp

    class KindOfEvaluator(Evaluator):
        def get_valid_objects(self, context_name, objs):
            return [o for o in objs.instances if is_kind_of(o.classifier, context_name)]

        def check_in_link_ends(self, obj, source):
            """Objetos enlazados a obj por el rol source: obj tiene que estar en el otro extremo del link."""
            return [end.object for link in obj.links for end in link.connections
                    if end.association_end.name == source.name
                    and any(other is not end and other.object is obj for other in link.connections)]

        def update_logical_exp(self, tree, logical_exp, obj):
            if isinstance(tree, LoopExp) and obj is not None and hasattr(obj, "classifier") \
                    and obj.classifier.name != self.context_name and is_kind_of(obj.classifier, self.context_name):
                self._handle_loop(tree, obj, logical_exp, tree.source)
                return
            super().update_logical_exp(tree, logical_exp, obj)

    return KindOfEvaluator


def find_association(domain, name: str, ends):
    """La asociación de B-UML de una relación del diagrama de clases: la que tiene esos extremos (rol, clase).

    No alcanza con el nombre: si dos relaciones se llaman igual (Library-Book y Author-Book, ambas
    'books'), BESSER renombra la segunda ('books_1'). El nombre sólo desempata."""
    wanted = set(ends)
    candidates = [a for a in domain.associations if {(e.name, e.type.name) for e in a.ends} == wanted]
    if not candidates:
        raise SerDumpError(f"no hay en el modelo B-UML una asociación con los extremos "
                           f"{', '.join(f'{r}: {c}' for r, c in sorted(wanted))}")
    return next((a for a in candidates if a.name == name), candidates[0])


def _make_besser_importable():
    """BESSER_HOME, si está definido, elige qué BESSER usar aunque haya otro instalado (p.ej. para
    comparar versiones). Si no, se usa el instalado o se lo busca subiendo desde la carpeta de este
    archivo hasta un directorio que contenga besser/BUML."""
    home = os.environ.get("BESSER_HOME")
    if home:
        if not os.path.isdir(os.path.join(home, "besser", "BUML")):
            raise SerDumpError(f"BESSER_HOME={home} no contiene besser/BUML")
        sys.path.insert(0, home)
        return
    try:
        import besser  # noqa: F401
        return
    except ImportError:
        pass
    candidates = []
    folder = os.path.dirname(os.path.abspath(__file__))
    while os.path.dirname(folder) != folder:
        candidates.append(folder)
        folder = os.path.dirname(folder)
    root = next((c for c in candidates if os.path.isdir(os.path.join(c, "besser", "BUML"))), None)
    if root is None:
        raise SerDumpError("--conformance necesita BESSER: instálelo o defina BESSER_HOME")
    sys.path.insert(0, root)
