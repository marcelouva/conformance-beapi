#!/usr/bin/env python3
"""Evalúa los invariantes OCL de un proyecto JSON del editor BESSER."""
import argparse
import json
import re
import sys
from pathlib import Path

from serdump.bocl import Bocl, find_association, is_kind_of
from serdump.conformance import BOCL_SUPPORTED_CALLS
from serdump.errors import SerDumpError


# Operaciones documentadas en ocl_supported.txt que pueden fallar o dar resultados erróneos.
PARTIAL_CALLS = {
    "allInstances", "collect", "select", "reject", "oclIsTypeOf",
    "includes", "excludes",
}


def warnings_for(expression):
    """Señala limitaciones conocidas, sin presentar el análisis como exhaustivo."""
    text = re.sub(r"'(?:''|[^'])*'|--[^\n]*", " ", expression)
    calls = re.findall(r"(?:->|\.)\s*([A-Za-z_]\w*)\s*\(", text)
    notes = []
    for name in dict.fromkeys(calls):
        if name not in BOCL_SUPPORTED_CALLS:
            notes.append(f"{name}(): operación no soportada o no verificada")
        elif name in PARTIAL_CALLS:
            notes.append(f"{name}(): soporte parcial o resultado potencialmente incorrecto")
    if re.search(r"\bnull\b", text, re.IGNORECASE):
        notes.append("null: B-OCL puede evaluar incorrectamente esta expresión")
    if re.search(r"\b(?!Date\b)[A-Za-z_]\w*\s*::\s*[A-Za-z_]\w*", text):
        notes.append("referencia con '::': soporte limitado (allInstances o literales de enumeración)")
    for name in dict.fromkeys(re.findall(r"\bDate\s*::\s*([A-Za-z_]\w*)\s*\(", text)):
        if name != "today":
            notes.append(f"Date::{name}(): soporte no verificado o comportamiento incorrecto")
    return notes


def diagrams_from(data):
    if not isinstance(data, dict) or not isinstance(data.get("project"), dict):
        raise SerDumpError("el JSON no contiene un proyecto del editor BESSER")
    diagrams = data["project"].get("diagrams")
    if not isinstance(diagrams, dict):
        raise SerDumpError("el proyecto no contiene project.diagrams")
    classes, objects = diagrams.get("ClassDiagram"), diagrams.get("ObjectDiagram")
    if not isinstance(classes, list) or not classes:
        raise SerDumpError("el proyecto no contiene diagramas de clases")
    if not isinstance(objects, list) or not objects:
        raise SerDumpError("el proyecto no contiene diagramas de objetos")
    if not all(isinstance(d, dict) and isinstance(d.get("model"), dict) for d in classes + objects):
        raise SerDumpError("hay un diagrama sin model válido")
    return classes, objects


def class_for(diagram, classes):
    reference = (diagram.get("references") or {}).get("ClassDiagram")
    if reference:
        matches = [c for c in classes if c.get("id") == reference]
        if len(matches) != 1:
            raise SerDumpError(f"referencia a diagrama de clases no encontrada o ambigua: {reference}")
        return matches[0]
    if len(classes) != 1:
        raise SerDumpError("el diagrama de objetos no indica qué diagrama de clases utiliza")
    return classes[0]


def object_model(bocl, class_diagram, diagram, domain):
    """Usa el adaptador existente para v3 y la misma construcción de links para v4."""
    model, classes = diagram["model"], class_diagram["model"]
    if "elements" in model and "elements" in classes:
        return bocl.object_model(class_diagram, diagram, domain)
    if not all("nodes" in m and "edges" in m for m in (model, classes)):
        raise SerDumpError("formato de diagramas incompatible: se esperan ambos v3 o ambos v4")

    links = [edge for edge in model["edges"] if edge.get("type") == "ObjectLink"]
    objects_only = dict(model, referenceDiagramData=classes,
                        edges=[edge for edge in model["edges"] if edge.get("type") != "ObjectLink"])
    om = bocl._process_object_diagram(dict(diagram, model=objects_only), domain)
    objects = {(getattr(obj, "name_", None) or obj.name): obj for obj in om.objects}
    names = {node["id"]: node.get("data", {}).get("name") for node in model["nodes"]}
    class_names = {node["id"]: node.get("data", {}).get("name") for node in classes["nodes"]}
    associations = {edge["id"]: edge for edge in classes["edges"]}
    for link in links:
        association_edge = associations[link["data"]["associationId"]]
        data = association_edge.get("data", {})
        sides = {
            side: (data.get(side + "Role") or class_names[association_edge[side]].lower(),
                   class_names[association_edge[side]])
            for side in ("source", "target")
        }
        association = find_association(domain, data.get("name"), sides.values())
        ends = {end.name: end for end in association.ends}
        connections = [
            bocl._LinkEnd(name=f"{role}_end", association_end=ends[role],
                          object=objects[names[link[side]]])
            for side, (role, _) in sides.items()
        ]
        bocl._Link(name=link.get("data", {}).get("name") or association.name,
                   association=association, connections=connections)
    return om


def evaluate_project(data, bocl):
    classes, diagrams = diagrams_from(data)
    domains = {}
    problems = False
    violated = False
    for index, diagram in enumerate(diagrams, 1):
        print(f"\n=== Diagrama {index}: {diagram.get('title') or diagram.get('id') or '(sin nombre)'} ===")
        try:
            class_diagram = class_for(diagram, classes)
            key = id(class_diagram)
            if key not in domains:
                domains[key] = bocl.domain_model(class_diagram)
            domain = domains[key]
            om = object_model(bocl, class_diagram, diagram, domain)
        except Exception as exc:
            print(f"ERROR al convertir el modelo: {type(exc).__name__}: {exc}")
            problems = True
            continue

        constraints = sorted((c for c in domain.constraints if re.search(r"\binv\b", c.expression)),
                             key=lambda c: c.name or "")
        if not constraints:
            print("No hay invariantes OCL en el diagrama de clases.")
            problems = True
            continue
        for constraint in constraints:
            print(f"\n{constraint.name}: {constraint.expression}")
            notes = warnings_for(constraint.expression)
            for note in notes:
                print(f"  AVISO: {note}")
            problems |= bool(notes)
            try:
                ast, context = bocl.parse(constraint, domain, om)
            except Exception as exc:
                print(f"  NO EVALUADO (análisis OCL): {type(exc).__name__}: {exc}")
                problems = True
                continue
            if not any(is_kind_of(obj.classifier, context) for obj in om.objects):
                print("  SIN OBJETOS del contexto (cumplimiento por vacuidad)")
                continue
            try:
                ok = bocl.evaluate(ast, om, context)
            except Exception as exc:
                print(f"  NO EVALUADO (evaluación B-OCL): {type(exc).__name__}: {exc}")
                problems = True
                continue
            print(f"  {'PASS' if ok else 'VIOLATED'}" + (" (resultado no fiable: ver avisos)" if notes else ""))
            violated |= not ok
    return 2 if problems else 1 if violated else 0


def main(argv=None):
    parser = argparse.ArgumentParser(
        description="Evalúa invariantes OCL de un proyecto JSON BESSER con diagramas de objetos. "
                    "Salida: 0 si cumple, 1 si hay violaciones, 2 si hay errores o avisos.")
    parser.add_argument("proyecto", type=Path, help="proyecto JSON exportado por el editor BESSER")
    args = parser.parse_args(argv)
    try:
        with args.proyecto.open(encoding="utf-8") as file:
            data = json.load(file)
        diagrams_from(data)
        bocl = Bocl()
        print(f"Proyecto: {args.proyecto}")
        print("Aviso: la detección de limitaciones de B-OCL no es exhaustiva.")
        return evaluate_project(data, bocl)
    except (OSError, UnicodeError, json.JSONDecodeError, SerDumpError) as exc:
        print(f"error: {type(exc).__name__}: {exc}", file=sys.stderr)
        return 2
    except MemoryError:
        print("error: memoria insuficiente para cargar el JSON completo; use un proyecto más pequeño",
              file=sys.stderr)
        return 2


if __name__ == "__main__":
    sys.exit(main())
