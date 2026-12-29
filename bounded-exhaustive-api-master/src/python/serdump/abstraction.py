"""La función de abstracción: para cada clase del modelo, qué getter devuelve cada atributo y cada
extremo de asociación. Se lee del .json que escribe el paquete abstraction (python -m abstraction);
el formato está documentado en abstraction/function.py. Solo se usan las claves enumerations y classes: las
demás del primer nivel (format y model, en archivos anteriores) se ignoran."""
import json
from dataclasses import dataclass, field
from typing import Dict, List, Optional

from .errors import SerDumpError


@dataclass(frozen=True)
class AttributeSpec:
    name: str
    type: str                       # tipo B-UML: int, str, date, una enumeración...
    getter: str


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
    enumerations: Dict[str, List[str]]                  # enumeración -> literales
    classes: Dict[str, ClassSpec]


def load_abstraction(path: str) -> Abstraction:
    """Lee la función de abstracción (.json)."""
    try:
        with open(path, encoding="utf-8") as f:
            data = json.load(f)
    except OSError as e:
        raise SerDumpError(f"no se puede leer la función de abstracción {path}: {e.strerror}")
    except json.JSONDecodeError as e:
        raise SerDumpError(f"{path}: la función de abstracción no es un JSON válido "
                           f"(línea {e.lineno}, columna {e.colno}): {e.msg}")
    return abstraction_from_json(data, path)


def abstraction_from_json(data: dict, path: str = "") -> Abstraction:
    """Abstraction del dict leído del .json. Una clave que falta es un error que dice dónde."""
    where = f"{path}: " if path else ""
    if not isinstance(data, dict):
        raise SerDumpError(f"{where}la función de abstracción no es un objeto JSON: "
                           f"regenérela con 'python -m abstraction MODELO'")

    def get(obj: dict, key: str, context: str):
        if key not in obj:
            raise SerDumpError(f"{where}falta la clave '{key}' en {context}")
        return obj[key]

    classes = {}
    for name, c in get(data, "classes", "la función de abstracción").items():
        context = f"la clase {name}"
        classes[name] = ClassSpec(
            name, bool(get(c, "abstract", context)), list(get(c, "extends", context)),
            [AttributeSpec(attr, get(a, "type", f"{context}, atributo {attr}"),
                           get(a, "getter", f"{context}, atributo {attr}"))
             for attr, a in get(c, "attributes", context).items()],
            [AssociationSpec(role, *(get(e, key, f"{context}, rol {role}")
                                     for key in ("type", "multiplicity", "getter", "opposite", "association",
                                                 "inherited_from")))
             for role, e in get(c, "associations", context).items()])
    enumerations = {}
    for name, enumeration in get(data, "enumerations", "la función de abstracción").items():
        if isinstance(enumeration, list):               # archivos anteriores: directamente los literales
            enumerations[name] = enumeration
        else:
            enumerations[name] = list(get(enumeration, "literals", f"la enumeración {name}"))
    return Abstraction(enumerations, classes)
