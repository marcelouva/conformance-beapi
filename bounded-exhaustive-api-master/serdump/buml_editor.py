"""Funciones sobre el JSON del editor web de BESSER (https://editor.besser-pearl.org): índice del
diagrama de clases y conversión de un ObjectGraph a un diagrama de objetos (ObjectDiagram).

Son funciones puras (salvo los UUID de los elementos nuevos): no leen ni escriben archivos. El editor
identifica todo con UUIDs y el ObjectGraph con nombres; el índice de class_diagram_index es el puente."""
import datetime
import uuid
from dataclasses import dataclass
from typing import Any, Dict, List, Tuple

from .abstraction import Abstraction
from .errors import SerDumpError
from .graph import EnumValue, ObjectGraph, OpaqueValue, ReadError

BUML_CLASS_TYPES = ("Class", "AbstractClass")
BUML_ASSOC_TYPES = ("ClassBidirectional", "ClassUnidirectional", "ClassComposition", "ClassAggregation")
OBJ_WIDTH, OBJ_HEADER, ATTR_HEIGHT, COL_GAP, ROW_GAP = 240, 40, 25, 160, 40   # geometría del editor
DIAGRAM_TITLE = "BEAPI instance %s"


@dataclass(frozen=True)
class InstanceDiagram:
    """Una instancia leída y su diagrama de objetos del editor (lo que necesita --conformance)."""
    index: int
    graph: ObjectGraph
    diagram: Dict[str, Any]


# ------------------------------------------------------------------- diagrama de clases
def class_diagram_json(data: dict) -> dict:
    """Diagrama de clases activo de un proyecto del editor (currentDiagramIndices)."""
    project = data["project"]
    diagrams = project["diagrams"].get("ClassDiagram")
    if not diagrams:
        raise SerDumpError("el proyecto no tiene diagramas de clases")
    if isinstance(diagrams, list):
        index = (project.get("currentDiagramIndices") or {}).get("ClassDiagram", 0)
        diagrams = diagrams[index if 0 <= index < len(diagrams) else 0]
    return diagrams


def class_diagram_index(model: dict) -> dict:
    """Índices por nombre del diagrama de clases del editor:
      classes:    nombre -> elemento de la clase
      ancestors:  nombre -> [la clase y sus superclases]
      attributes: nombre -> atributos propios y heredados
      ends:       [(relación, [(clase, rol) del source, (clase, rol) del target])]"""
    elements, rels = model.get("elements", {}), model.get("relationships", {}).values()
    classes = {e["name"]: e for e in elements.values() if e.get("type") in BUML_CLASS_TYPES}
    by_id = {e["id"]: e["name"] for e in classes.values()}
    parents = {}
    for r in rels:
        if r.get("type") == "ClassInheritance":
            parents.setdefault(by_id.get(r["source"]["element"]), []).append(by_id.get(r["target"]["element"]))

    def lineage(name):
        seen, todo = [], [name]
        while todo:
            c = todo.pop(0)
            if c not in seen:
                seen.append(c)
                todo += parents.get(c, [])
        return seen

    ancestors = {name: lineage(name) for name in classes}
    attributes = {name: [elements[a] for c in ancestors[name] for a in classes[c].get("attributes", [])
                         if a in elements] for name in classes}
    # el rol vacío en el editor equivale al nombre de la clase en minúscula (como en BESSER)
    ends = [(r, [(by_id.get(r[side]["element"]), r[side].get("role") or (by_id.get(r[side]["element"]) or "").lower())
                 for side in ("source", "target")])
            for r in rels if r.get("type") in BUML_ASSOC_TYPES]
    return {"classes": classes, "attributes": attributes, "ancestors": ancestors, "ends": ends}


def find_relationship(index: dict, link: dict):
    """Relación del diagrama de clases de un link. Devuelve (relación, invertido).

    sourceEnd es el rol que navega el objeto source (el extremo del lado de la clase target) y targetEnd el
    opuesto; 'invertido' indica que el source del link es el target de la relación. Se busca primero por
    roles y, si no hay ninguna, por nombre de asociación."""
    src = index["ancestors"].get(link["sourceClass"], [link["sourceClass"]])
    dst = index["ancestors"].get(link["targetClass"], [link["targetClass"]])

    def matches(end_at_src, end_at_dst, by_role):
        (sc, sr), (dc, dr) = end_at_src, end_at_dst
        if sc not in src or dc not in dst:
            return False
        return not by_role or (dr == link["sourceEnd"] and (not link.get("targetEnd") or sr == link["targetEnd"]))

    for by_role in (True, False):
        candidates = [(r, False) for r, (s, t) in index["ends"] if matches(s, t, by_role)]
        candidates += [(r, True) for r, (s, t) in index["ends"] if matches(t, s, by_role)]
        if not by_role:
            candidates = [c for c in candidates if c[0].get("name") == link["association"]]
        if candidates:
            return candidates[0]
    raise SerDumpError("ninguna asociación del diagrama de clases corresponde al link %s.%s -> %s"
                       % (link["sourceClass"], link["sourceEnd"], link["targetClass"]))


# ------------------------------------------------------------ ObjectGraph -> diagrama de objetos
def graph_to_structure(graph: ObjectGraph, abstraction: Abstraction, index: dict) -> Tuple[dict, List[str]]:
    """El grafo como objetos con sus valores y links sin repetir: A.rol -> B y B.opuesto -> A son un solo
    link, pero A.rol -> B y B.rol -> A son dos (p.ej. spouse entre dos personas). Devuelve
    (estructura, clases de los objetos que no se pueden dibujar: no están en la función de abstracción o en
    el diagrama de clases)."""
    objects, links, seen, skipped = [], [], set(), []
    for obj in graph.objects.values():
        if not obj.known or obj.class_name not in index["classes"]:
            skipped.append(obj.class_name)
            continue
        objects.append({"id": obj.oid, "class": obj.class_name,
                        "attributes": [{"name": n, "value": editor_value(v)} for n, v in obj.attributes.items()
                                       if not isinstance(v, ReadError)]})
    drawn = {o["id"] for o in objects}
    for obj in graph.objects.values():
        if obj.oid not in drawn:
            continue
        spec = abstraction.classes[obj.spec_class]
        for role, targets in obj.links.items():
            end = spec.association(role)
            if isinstance(targets, ReadError) or end is None:
                continue
            for target in targets:
                key = (end.association, frozenset(((role, target), (end.opposite, obj.oid))))
                if target not in drawn or key in seen:
                    continue
                seen.add(key)
                links.append({"association": end.association, "source": obj.oid, "sourceClass": obj.class_name,
                              "sourceEnd": role, "target": target,
                              "targetClass": graph.objects[target].class_name, "targetEnd": end.opposite})
    return {"root": graph.root, "objects": objects, "links": links}, skipped


def editor_value(v):
    """Valor como lo muestra el editor en 'atributo = valor'."""
    if isinstance(v, EnumValue):
        return v.literal
    if isinstance(v, bool):
        return "true" if v else "false"
    if isinstance(v, (datetime.date, datetime.time)):
        return v.isoformat()
    if isinstance(v, OpaqueValue):
        return v.text
    return v


def object_diagram(structure: dict, number: int, class_diagram: dict, index: dict, now: str) -> dict:
    """Una estructura (de graph_to_structure) como ObjectDiagram del editor web de BESSER."""
    objects = structure["objects"]

    # disposición: una columna por distancia (en links) a la raíz; los no alcanzables, en una columna extra
    adjacent = {}
    for link in structure["links"]:
        adjacent.setdefault(link["source"], []).append(link["target"])
        adjacent.setdefault(link["target"], []).append(link["source"])
    level, todo = {structure["root"]: 0}, [structure["root"]]
    while todo:
        o = todo.pop(0)
        for n in adjacent.get(o, []):
            if n not in level:
                level[n] = level[o] + 1
                todo.append(n)
    extra_col = max(level.values()) + 1

    column_y, elements, boxes = {}, {}, {}
    for o in objects:
        cls = index["classes"][o["class"]]
        values = {a["name"]: a.get("value") for a in o["attributes"]}
        class_attrs = [a for a in index["attributes"][o["class"]] if a["name"] in values]
        col = level.get(o["id"], extra_col)
        box = {"x": col * (OBJ_WIDTH + COL_GAP), "y": column_y.get(col, 0),
               "width": OBJ_WIDTH, "height": OBJ_HEADER + ATTR_HEIGHT * len(class_attrs)}
        column_y[col] = box["y"] + box["height"] + ROW_GAP
        oid = str(uuid.uuid4())
        boxes[o["id"]] = (oid, box)
        attr_ids = []
        for i, a in enumerate(class_attrs):
            aid = str(uuid.uuid4())
            attr_ids.append(aid)
            v = values[a["name"]]
            # se copian las propiedades del atributo de la clase (attributeType, visibility, ...)
            elements[aid] = dict(a, id=aid, type="ObjectAttribute", owner=oid, attributeId=a["id"],
                                 name=a["name"] if v is None else "%s = %s" % (a["name"], v),
                                 bounds={"x": box["x"] + 0.5, "y": box["y"] + OBJ_HEADER + 0.5 + ATTR_HEIGHT * i,
                                         "width": OBJ_WIDTH - 1, "height": ATTR_HEIGHT})
        # el mismo nombre que en el .txt (Booking_1), para poder cruzar ambas salidas
        elements[oid] = {"id": oid, "name": o["id"], "type": "ObjectName", "owner": None, "bounds": box,
                         "attributes": attr_ids, "methods": [], "classId": cls["id"], "className": cls["name"]}

    relationships = {}
    for link in structure["links"]:
        rel, reverse = find_relationship(index, link)
        (sid, sbox), (tid, tbox) = boxes[link["source"]], boxes[link["target"]]
        if reverse:
            (sid, sbox), (tid, tbox) = (tid, tbox), (sid, sbox)
        bounds, path, sdir, tdir = link_geometry(sbox, tbox)
        lid = str(uuid.uuid4())
        relationships[lid] = {"id": lid, "name": link["association"] or rel.get("name"), "type": "ObjectLink",
                              "owner": None, "bounds": bounds, "path": path,
                              "source": {"direction": sdir, "element": sid},
                              "target": {"direction": tdir, "element": tid},
                              "isManuallyLayouted": False, "associationId": rel["id"]}

    all_boxes = [b for _, b in boxes.values()] or [{"x": 0, "y": 0, "width": 0, "height": 0}]
    model = class_diagram["model"]
    return {
        "id": str(uuid.uuid4()),
        "title": DIAGRAM_TITLE % number,
        "model": {
            "version": model.get("version", "3.0.0"),
            "type": "ObjectDiagram",
            "size": {"width": max(b["x"] + b["width"] for b in all_boxes) + COL_GAP,
                     "height": max(b["y"] + b["height"] for b in all_boxes) + ROW_GAP},
            "interactive": {"elements": {}, "relationships": {}},
            "elements": elements,
            "relationships": relationships,
            "assessments": {},
            "referenceDiagramData": model,
        },
        "lastUpdate": now,
        "references": {"ClassDiagram": class_diagram["id"]},
    }


def link_geometry(s: dict, t: dict):
    """Camino ortogonal entre dos objetos: (bounds absolutos, path relativo a ellos, dirección source/target)."""
    sy, ty = s["y"] + s["height"] / 2.0, t["y"] + t["height"] / 2.0
    if s["x"] == t["x"]:    # misma columna: sale y entra por la derecha
        sdir = tdir = "Right"
        p1, p2 = (s["x"] + s["width"], sy), (t["x"] + t["width"], ty)
        mx = max(p1[0], p2[0]) + COL_GAP / 2.0
    else:
        forward = s["x"] < t["x"]
        sdir, tdir = ("Right", "Left") if forward else ("Left", "Right")
        p1 = (s["x"] + s["width"], sy) if forward else (s["x"], sy)
        p2 = (t["x"], ty) if forward else (t["x"] + t["width"], ty)
        mx = (p1[0] + p2[0]) / 2.0
    points = [p1, (mx, p1[1]), (mx, p2[1]), p2]
    x0, y0 = min(p[0] for p in points), min(p[1] for p in points)
    bounds = {"x": x0, "y": y0, "width": max(p[0] for p in points) - x0, "height": max(p[1] for p in points) - y0}
    return bounds, [{"x": p[0] - x0, "y": p[1] - y0} for p in points], sdir, tdir
