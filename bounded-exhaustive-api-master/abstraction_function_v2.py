#!/usr/bin/env python3
"""Función de abstracción simplificada de un diagrama de clases B-UML.

Para cada clase del modelo dice qué getters del código Java hay que llamar para
leer un objeto (por ejemplo, uno deserializado de un .ser de BEAPI) y
reconstruirlo como objeto del modelo:

* attributes:   atributo del modelo, su tipo B-UML y el getter Java que lo lee;
* associations: extremo de asociación (rol) que la clase puede navegar, el tipo
                y la multiplicidad del otro lado, el getter Java que lo lee
                (devuelve un objeto o una List si la multiplicidad es *), y el
                rol opuesto. El rol opuesto permite reconocer que A.x -> B y
                B.y -> A son el mismo link, y no contarlo dos veces;
* enumerations: los literales de cada enumeración (constantes Java del mismo nombre).

Cada clase lista también lo que hereda (marcado "de <Padre>"), así que para leer
un objeto alcanza con mirar la sección de su clase.

Necesita el paquete besser (y sus dependencias, p.ej. antlr4). Si no está instalado,
lo busca en la variable BESSER_HOME o subiendo desde la carpeta del script hasta
encontrar un directorio que contenga besser/BUML.

Uso:
    python abstraction_function_v2.py MODELO [--output txt|json] [-f ARCHIVO]

MODELO es un .py B-UML (define un DomainModel) o un .json del editor web (proyecto
o diagrama de clases). --output elige el formato (txt por defecto). Sin -f se escribe
<modelo>.abstraction.<txt|json> en el directorio actual; con -f - se escribe en la
salida estándar.
"""
import argparse
import json
import os
import runpy
import sys


def _add_besser_to_path():
    """Si besser no se puede importar, agrega a sys.path BESSER_HOME o el primer ancestro con besser/BUML."""
    try:
        import besser  # noqa: F401
        return
    except ImportError:
        pass
    candidates = [os.environ["BESSER_HOME"]] if os.environ.get("BESSER_HOME") else []
    folder = os.path.dirname(os.path.abspath(__file__))
    while True:
        candidates.append(folder)
        parent = os.path.dirname(folder)
        if parent == folder:
            break
        folder = parent
    for folder in candidates:
        if os.path.isdir(os.path.join(folder, "besser", "BUML")):
            sys.path.insert(0, folder)
            return
    raise SystemExit("no se encuentra el paquete besser: instálelo (pip install -e <BESSER>) "
                     "o defina BESSER_HOME con la raíz del repositorio BESSER")


_add_besser_to_path()

from besser.BUML.metamodel.structural import (  # noqa: E402
    BinaryAssociation, DomainModel, UNLIMITED_MAX_MULTIPLICITY,
)

from serdump.editor_v4 import for_besser  # noqa: E402

FORMAT = "besser-abstraction-simple/1.0"


# ---------------------------------------------------------------- carga del modelo
def class_diagram_json(data: dict) -> dict:
    """Diagrama de clases de un JSON del editor web: si es un proyecto, su diagrama de clases activo
    (currentDiagramIndices); si no, el propio diagrama."""
    if "project" not in data:
        return data
    project = data["project"]
    diagrams = project["diagrams"].get("ClassDiagram")
    if not diagrams:
        raise SystemExit("el proyecto no tiene diagramas de clases")
    if isinstance(diagrams, list):
        index = (project.get("currentDiagramIndices") or {}).get("ClassDiagram", 0)
        diagrams = diagrams[index if 0 <= index < len(diagrams) else 0]
    return diagrams


def load_model(path: str) -> DomainModel:
    """DomainModel de un .py B-UML o de un .json del editor web (conversor JSON -> B-UML de BESSER)."""
    if path.endswith(".py"):
        found = [v for v in runpy.run_path(path).values() if isinstance(v, DomainModel)]
        if not found:
            raise SystemExit(f"{path} no define ningún DomainModel")
        return found[0]
    try:
        from besser.utilities.web_modeling_editor.backend.services.converters.json_to_buml.class_diagram_processor \
            import process_class_diagram
    except ModuleNotFoundError as e:
        raise SystemExit(f"falta el módulo '{e.name}', una dependencia de BESSER: use el python del entorno "
                         f"virtual de BESSER o instale sus dependencias (pip install -r <BESSER>/requirements.txt)")
    with open(path, encoding="utf-8") as f:
        return process_class_diagram(for_besser(class_diagram_json(json.load(f))))


# ------------------------------------------------- nombres Java (java_template.py.j2)
def upper_first(name: str) -> str:
    """Como la plantilla: name[0]|upper ~ name[1:] (no str.capitalize, que pasa el resto a minúsculas)."""
    return name[:1].upper() + name[1:]


def realized_java_ends(model: DomainModel) -> dict:
    """{(asociación, extremo): {"owner": clase Java que tiene el campo, "get": getter}} para los extremos
    que la plantilla Java convierte en campo (copia de abstraction_function.realized_java_ends):
    * autoasociación (ambos extremos del mismo tipo): cada extremo navegable es un campo de esa clase;
    * asociación entre clases distintas: cada clase realiza el extremo opuesto si es navegable."""
    realized, processed_self = {}, set()
    for cls in model.classes_sorted_by_inheritance():
        for assoc in cls.associations:
            if not isinstance(assoc, BinaryAssociation):
                continue
            first, second = list(assoc.ends)
            if first.type.name == second.type.name:   # autoasociación
                if assoc.name in processed_self:
                    continue
                processed_self.add(assoc.name)
                for end in (first, second):
                    if end.is_navigable:
                        realized[(assoc.name, end.name)] = {"owner": cls.name, "get": "get" + upper_first(end.name)}
                continue
            far = second if first.type.name == cls.name else first
            if far.is_navigable:
                realized[(assoc.name, far.name)] = {"owner": cls.name, "get": "get" + upper_first(far.name)}
    return realized


# ------------------------------------------------------------ función de abstracción


def multiplicity(prop) -> str:
    """'0..1', '1', '0..*', '1..*' ..."""
    low, high = prop.multiplicity.min, prop.multiplicity.max
    high = "*" if high >= UNLIMITED_MAX_MULTIPLICITY else str(high)
    return str(low) if str(low) == high else f"{low}..{high}"


def ancestors(cls) -> list:
    """La clase y sus ancestros, primero la propia y después los padres por nivel (orden estable)."""
    result, level = [cls], sorted(cls.parents(), key=lambda c: c.name)
    while level:
        result += [c for c in level if c not in result]
        level = sorted({p for c in level for p in c.parents()}, key=lambda c: c.name)
    return result


def abstraction(model: DomainModel) -> dict:
    """Función de abstracción simplificada, como dict (es lo que se escribe en JSON)."""
    java_ends = realized_java_ends(model)

    # extremos de asociación que realiza cada clase Java: {clase: [(asociación, extremo, opuesto)]}
    owned = {}
    for assoc in model.associations:
        for end in assoc.ends:
            java = java_ends.get((assoc.name, end.name))
            if java is None:   # extremo no navegable: ninguna clase lo puede leer
                continue
            others = [e for e in assoc.ends if e is not end]
            owned.setdefault(java["owner"], []).append((assoc, end, others[0] if others else None))

    classes = {}
    for cls in sorted(model.get_classes(), key=lambda c: c.name):
        attributes, associations = {}, {}
        for origin in ancestors(cls):
            inherited = {} if origin is cls else {"inherited_from": origin.name}
            for attr in sorted(origin.attributes, key=lambda a: a.name):
                # un atributo redefinido en la subclase tapa el del padre
                attributes.setdefault(attr.name, {
                    "type": attr.type.name,
                    "getter": "get" + upper_first(attr.name),
                    **({"multiplicity": multiplicity(attr)} if multiplicity(attr) != "1" else {}),
                    **inherited})
            for assoc, end, opposite in sorted(owned.get(origin.name, []), key=lambda t: t[1].name):
                associations.setdefault(end.name, {
                    "type": end.type.name,
                    "multiplicity": multiplicity(end),
                    "getter": java_ends[(assoc.name, end.name)]["get"],
                    "opposite": opposite.name if opposite is not None else None,
                    "association": assoc.name,
                    **inherited})
        classes[cls.name] = {
            "abstract": cls.is_abstract,
            "extends": sorted(p.name for p in cls.parents()),
            "attributes": attributes,
            "associations": associations,
        }

    enumerations = {e.name: sorted(lit.name for lit in e.literals)
                    for e in sorted(model.get_enumerations(), key=lambda e: e.name)}

    return {"format": FORMAT, "model": model.name, "enumerations": enumerations, "classes": classes}


def to_text(data: dict) -> str:
    """La misma información que el JSON, en texto con columnas alineadas."""
    lines = [f"# Función de abstracción del modelo {data['model']}  ({data['format']})",
             "#   atributo     tipo       getter",
             "#   rol          tipo[mult] getter       opposite: rol del otro extremo  (asociación)",
             ""]

    def table(rows):
        widths = [max(len(r[i]) for r in rows) for i in range(len(rows[0]) - 1)]
        return [("        " + "  ".join(c.ljust(w) for c, w in zip(r, widths)) + r[-1]).rstrip() for r in rows]

    for name, literals in data["enumerations"].items():
        lines += [f"Enumeration {name}", "    literals: " + ", ".join(literals), ""]

    for name, cls in data["classes"].items():
        header = f"Class {name}"
        if cls["abstract"]:
            header = "Abstract " + header
        if cls["extends"]:
            header += " extends " + ", ".join(cls["extends"])
        lines.append(header)

        def origin(item):
            return f"   (de {item['inherited_from']})" if "inherited_from" in item else ""

        lines.append("    getters:")
        if cls["attributes"]:
            lines += table([(attr, a["type"] + (f"[{a['multiplicity']}]" if "multiplicity" in a else ""),
                             a["getter"], origin(a)) for attr, a in cls["attributes"].items()])
        else:
            lines.append("        (ninguno)")

        lines.append("    associations:")
        if cls["associations"]:
            lines += table([(role, f"{e['type']}[{e['multiplicity']}]", e["getter"],
                             f"opposite: {e['opposite'] or '-'}",
                             f"   ({e['association']})" + origin(e)) for role, e in cls["associations"].items()])
        else:
            lines.append("        (ninguna)")
        lines.append("")
    return "\n".join(lines)


def main():
    parser = argparse.ArgumentParser(description=__doc__.split("\n")[0])
    parser.add_argument("model", help="modelo B-UML .py o .json del editor web (proyecto o diagrama de clases)")
    parser.add_argument("--output", choices=("txt", "json"), default="txt", help="formato de salida (txt por defecto)")
    parser.add_argument("-f", "--file",
                        help="archivo de salida; '-' = salida estándar (por defecto <modelo>.abstraction.<formato>)")
    args = parser.parse_args()

    data = abstraction(load_model(args.model))
    text = json.dumps(data, indent=2, ensure_ascii=False) + "\n" if args.output == "json" else to_text(data)

    path = args.file or f"{os.path.splitext(os.path.basename(args.model))[0]}.abstraction.{args.output}"
    if path == "-":
        sys.stdout.write(text)
        return
    with open(path, "w", encoding="utf-8") as f:
        f.write(text)
    print(f"función de abstracción -> {path}", file=sys.stderr)


if __name__ == "__main__":
    main()
