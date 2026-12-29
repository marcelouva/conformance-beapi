"""Función de abstracción de un diagrama de clases B-UML, en formato JSON.

Para cada clase del modelo define  qué getter del código Java hay que llamar para leer un objeto
(por ejemplo, uno deserializado de un .ser de BEAPI) y reconstruirlo como objeto del modelo.
El resultado es un dict listo para json.dumps; serdump lo lee con serdump.abstraction.load_abstraction.

Formato. Todas las claves aparecen siempre, y los diccionarios
están ordenados por nombre:

    {
      "enumerations": {
        "<Enumeración>": {
          "implemented_by": "<Enumeración>.java",                      archivo Java que la implementa
          "literals": ["<literal>", ...]                               ordenados
        }
      },
      "classes": {
        "<Clase>": {
          "implemented_by": "<Clase>.java",                            archivo Java que la implementa
          "abstract": false,
          "extends": ["<Padre>", ...],                                 padres directos, ordenados
          "attributes": {                                              propios y heredados
            "<atributo>": {"type": "<tipo B-UML>", "getter": "get<Atributo>"}
          },
          "associations": {                                            roles navegables, propios y heredados
            "<rol>": {
              "type": "<clase del otro extremo>",
              "multiplicity": "0..*",                                  '1', '0..1', '1..*', '2..5', ...
              "getter": "get<Rol>",
              "opposite": "<rol del otro extremo>",                    null si no tiene
              "association": "<nombre de la asociación>",
              "inherited_from": "<Ancestro>"                           null si el rol es de la propia clase
            }
          }
        }
      }
    }

Los getters siguen la plantilla Java de BESSER (java_template.py.j2): "get" + nombre con la primera
letra en mayúscula. "implemented_by" supone, como esa plantilla, un archivo .java por cada clase y
enumeración, con su mismo nombre; no se comprueba que exista. Solo aparecen los roles que esa plantilla
convierte en campo (realized_java_ends).

Necesita el paquete besser. Lo busca serdump.besser_path.make_besser_importable (BESSER_HOME primero;
si no, el instalado o un ancestro de esta carpeta con besser/BUML); si no lo encuentra, el import de
este módulo falla con ImportError.
"""
import json
import os
import runpy

from serdump.besser_path import make_besser_importable
from serdump.buml_editor import class_diagram_json as project_class_diagram
from serdump.errors import SerDumpError

try:
    make_besser_importable()
except SerDumpError as e:
    raise ImportError(str(e)) from e

from besser.BUML.metamodel.structural import (  # noqa: E402
    BinaryAssociation, DomainModel, UNLIMITED_MAX_MULTIPLICITY,
)

from serdump.editor_v4 import for_besser  # noqa: E402


class AbstractionError(SerDumpError):
    """Modelo que no se puede leer: el CLI la muestra como 'error: ...'."""


# ---------------------------------------------------------------- carga del modelo
def class_diagram_json(data: dict) -> dict:
    """Diagrama de clases de un JSON del editor web: si es un proyecto, su diagrama de clases activo
    (currentDiagramIndices); si no, el propio diagrama."""
    if "project" not in data:
        return data
    try:
        return project_class_diagram(data)
    except SerDumpError as e:
        raise AbstractionError(str(e)) from e


def load_model(path: str) -> DomainModel:
    """DomainModel de un .py B-UML o de un .json del editor web (conversor JSON -> B-UML de BESSER)."""
    if path.endswith(".py"):
        found = [v for v in runpy.run_path(path).values() if isinstance(v, DomainModel)]
        if not found:
            raise AbstractionError(f"{path} no define ningún DomainModel")
        return found[0]
    try:
        from besser.utilities.web_modeling_editor.backend.services.converters.json_to_buml.class_diagram_processor \
            import process_class_diagram
    except ModuleNotFoundError as e:
        raise AbstractionError(f"falta el módulo '{e.name}', una dependencia de BESSER: use el python del entorno "
                               f"virtual de BESSER o instale sus dependencias "
                               f"(pip install -r <BESSER>/requirements.txt)")
    with open(path, encoding="utf-8") as f:
        return process_class_diagram(for_besser(class_diagram_json(json.load(f))))


# ------------------------------------------------- nombres Java (java_template.py.j2)
def getter_name(name: str) -> str:
    """Como la plantilla: 'get' ~ name[0]|upper ~ name[1:] (no str.capitalize, que pasa el resto a minúsculas)."""
    return "get" + name[:1].upper() + name[1:]


def java_file_name(name: str) -> str:
    """Archivo Java que implementa una clase o una enumeración."""
    return f"{name}.java"


def realized_java_ends(model: DomainModel) -> dict:
    """{(asociación, extremo): clase Java que tiene el campo} para los extremos que la plantilla Java
    convierte en campo:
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
                        realized[(assoc.name, end.name)] = cls.name
                continue
            far = second if first.type.name == cls.name else first
            if far.is_navigable:
                realized[(assoc.name, far.name)] = cls.name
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


def owned_ends(model: DomainModel) -> dict:
    """{clase Java: [(asociación, extremo, opuesto)]}: los roles que cada clase puede leer con un getter.
    Un extremo no navegable no está: ninguna clase lo puede leer."""
    java_ends = realized_java_ends(model)
    owned = {}
    for assoc in model.associations:
        for end in assoc.ends:
            owner = java_ends.get((assoc.name, end.name))
            if owner is None:
                continue
            others = [e for e in assoc.ends if e is not end]
            owned.setdefault(owner, []).append((assoc, end, others[0] if others else None))
    return owned


def class_abstraction(cls, owned: dict) -> dict:
    """Entrada de una clase: sus atributos y roles, propios y heredados (lo de la propia clase tapa
    lo del padre con el mismo nombre)."""
    attributes, associations = {}, {}
    for origin in ancestors(cls):
        inherited_from = None if origin is cls else origin.name
        for attr in origin.attributes:
            attributes.setdefault(attr.name, {"type": attr.type.name, "getter": getter_name(attr.name)})
        for assoc, end, opposite in owned.get(origin.name, []):
            associations.setdefault(end.name, {
                "type": end.type.name,
                "multiplicity": multiplicity(end),
                "getter": getter_name(end.name),
                "opposite": opposite.name if opposite is not None else None,
                "association": assoc.name,
                "inherited_from": inherited_from,
            })
    return {
        "implemented_by": java_file_name(cls.name),
        "abstract": cls.is_abstract,
        "extends": sorted(p.name for p in cls.parents()),
        "attributes": dict(sorted(attributes.items())),
        "associations": dict(sorted(associations.items())),
    }


def enumeration_abstraction(enumeration) -> dict:
    """Entrada de una enumeración: el archivo Java que la implementa y sus literales."""
    return {
        "implemented_by": java_file_name(enumeration.name),
        "literals": sorted(literal.name for literal in enumeration.literals),
    }


def abstraction(model: DomainModel) -> dict:
    """Función de abstracción del modelo, como dict (formato en el docstring del módulo)."""
    owned = owned_ends(model)
    return {
        "enumerations": {e.name: enumeration_abstraction(e)
                         for e in sorted(model.get_enumerations(), key=lambda e: e.name)},
        "classes": {cls.name: class_abstraction(cls, owned)
                    for cls in sorted(model.get_classes(), key=lambda c: c.name)},
    }


def to_json(data: dict) -> str:
    """Texto del archivo .json: sangría de 2 espacios, UTF-8 sin escapar y salto de línea final."""
    return json.dumps(data, indent=2, ensure_ascii=False) + "\n"


def default_output(model_path: str) -> str:
    """<modelo>.abstraction.json en el directorio actual."""
    return f"{os.path.splitext(os.path.basename(model_path))[0]}.abstraction.json"
