"""La función de abstracción: para cada clase del modelo, qué getter devuelve cada atributo y cada
extremo de asociación. Se lee del .txt o del .json que escribe abstraction_function_v2.py."""
import json
import re
from dataclasses import dataclass, field
from typing import Dict, List, Optional

from .errors import SerDumpError


@dataclass(frozen=True)
class AttributeSpec:
    name: str
    type: str                       # tipo B-UML: int, str, date, una enumeración...
    getter: str
    inherited_from: Optional[str] = None


@dataclass(frozen=True)
class AssociationSpec:
    role: str                       # nombre del extremo navegable
    type: str                       # clase del otro lado
    multiplicity: str               # '1', '0..1', '0..*', ...
    getter: str
    opposite: Optional[str]         # rol del extremo opuesto
    association: str
    inherited_from: Optional[str] = None

    @property
    def many(self) -> bool:
        """True si el extremo admite más de un objeto (límite superior * o mayor que 1)."""
        upper = self.multiplicity.split("..")[-1]
        return upper == "*" or int(upper) > 1


@dataclass
class ClassSpec:
    name: str
    abstract: bool = False
    extends: List[str] = field(default_factory=list)
    attributes: List[AttributeSpec] = field(default_factory=list)      # propios y heredados
    associations: List[AssociationSpec] = field(default_factory=list)  # propios y heredados

    def association(self, role: str) -> Optional[AssociationSpec]:
        return next((e for e in self.associations if e.role == role), None)


@dataclass
class Abstraction:
    model: str
    enumerations: Dict[str, List[str]]
    classes: Dict[str, ClassSpec]


def load_abstraction(path: str) -> Abstraction:
    """Lee la función de abstracción en formato .json (si empieza con '{') o .txt."""
    try:
        with open(path, encoding="utf-8") as f:
            text = f.read()
    except OSError as e:
        raise SerDumpError(f"no se puede leer la función de abstracción {path}: {e.strerror}")
    if text.lstrip().startswith("{"):
        return abstraction_from_json(json.loads(text))
    return abstraction_from_text(text, path)


def abstraction_from_json(data: dict) -> Abstraction:
    classes = {}
    for name, c in data["classes"].items():
        classes[name] = ClassSpec(
            name, bool(c.get("abstract")), list(c.get("extends") or []),
            [AttributeSpec(attr, a["type"], a["getter"], a.get("inherited_from"))
             for attr, a in c.get("attributes", {}).items()],
            [AssociationSpec(role, e["type"], e["multiplicity"], e["getter"], e.get("opposite"),
                             e.get("association", ""), e.get("inherited_from"))
             for role, e in c.get("associations", {}).items()])
    return Abstraction(data.get("model", ""), dict(data.get("enumerations", {})), classes)


# ------------------------------------------------------------------------- formato de texto
_INHERITED = r"(?:\s+\(de (?P<origin>\w+)\))?"
_RE_MODEL = re.compile(r"^# Función de abstracción del modelo (?P<model>\S+)")
_RE_ENUM = re.compile(r"^Enumeration (?P<name>\w+)\s*$")
_RE_LITERALS = re.compile(r"^\s+literals:\s*(?P<literals>.*)$")
_RE_CLASS = re.compile(r"^(?P<abstract>Abstract )?Class (?P<name>\w+)(?: extends (?P<parents>[\w, ]+))?\s*$")
_RE_SECTION = re.compile(r"^\s+(?P<section>getters|associations):\s*$")
_RE_NONE = re.compile(r"^\s+\((ninguno|ninguna)\)\s*$")
_RE_ATTRIBUTE = re.compile(r"^\s+(?P<name>\w+)\s+(?P<type>\S+)\s+(?P<getter>\w+)" + _INHERITED + r"\s*$")
_RE_ASSOCIATION = re.compile(
    r"^\s+(?P<role>\w+)\s+(?P<type>\w+)\[(?P<mult>[^\]]+)\]\s+(?P<getter>\w+)\s+opposite:\s+(?P<opposite>\S+)"
    r"\s+\((?P<assoc>\w+)\)" + _INHERITED + r"\s*$")


def abstraction_from_text(text: str, path: str = "") -> Abstraction:
    """Parser línea a línea. Estado: la enumeración o la clase que se está leyendo y, dentro de una
    clase, la sección (getters / associations). Una línea que no encaja es un error con su ubicación."""
    model, enumerations, classes = "", {}, {}
    enum, cls, section = None, None, None
    for number, line in enumerate(text.splitlines(), 1):
        if m := _RE_MODEL.match(line):
            model = m["model"]
        if not line.strip() or line.lstrip().startswith("#"):
            continue
        if m := _RE_ENUM.match(line):
            enum, cls, section = m["name"], None, None
            enumerations[enum] = []
        elif enum and (m := _RE_LITERALS.match(line)):
            enumerations[enum] = [lit.strip() for lit in m["literals"].split(",") if lit.strip()]
        elif m := _RE_CLASS.match(line):
            parents = [p.strip() for p in (m["parents"] or "").split(",") if p.strip()]
            enum, cls, section = None, ClassSpec(m["name"], bool(m["abstract"]), parents), None
            classes[cls.name] = cls
        elif cls and (m := _RE_SECTION.match(line)):
            section = m["section"]
        elif cls and _RE_NONE.match(line):
            pass
        elif cls and section == "getters" and (m := _RE_ATTRIBUTE.match(line)):
            cls.attributes.append(AttributeSpec(m["name"], m["type"], m["getter"], m["origin"]))
        elif cls and section == "associations" and (m := _RE_ASSOCIATION.match(line)):
            opposite = None if m["opposite"] == "-" else m["opposite"]
            cls.associations.append(AssociationSpec(m["role"], m["type"], m["mult"], m["getter"], opposite,
                                                    m["assoc"], m["origin"]))
        else:
            raise SerDumpError(f"{path}:{number}: línea no reconocida en la función de abstracción:\n    {line}")
    return Abstraction(model, enumerations, classes)
