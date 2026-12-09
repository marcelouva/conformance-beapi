#!/usr/bin/env python3
"""Lee los objetos serializados por BEAPI (.ser) y los escribe en forma legible.

Qué leer de cada objeto lo dice la función de abstracción (el .txt o el .json que
escribe abstraction_function_v2.py): para cada clase, qué getter devuelve cada
atributo y cada extremo de asociación. Los getters se invocan por reflection en
la JVM, así que el código Java del modelo (.class) tiene que estar en el classpath.

Uso:
    python3 ser_dump.py SER -a ABSTRACCION [-cp CLASSPATH] [-o SALIDA] [--max N] [--java-home DIR]

    SER          archivo .ser escrito por BEAPI, o la carpeta donde BEAPI deja un .ser por clase
                 (la carpeta que recibe --serialize-objects, p.ej. serializedObjects/). Con una carpeta se leen
                 todos sus .ser en orden alfabético y se escribe un solo .txt: una sección por archivo
                 ("# ===== Adam.ser =====") y las instancias numeradas de corrido
                 ("## Instancia 12  (Adam.ser #3, raíz ...)").
    -a           función de abstracción (.txt o .json de abstraction_function_v2.py)
    -cp          clases Java compiladas del modelo (por defecto, la carpeta bin/ junto al .ser o a la carpeta)
    -o           archivo de salida (por defecto, el .ser con extensión .txt; con una carpeta, <carpeta>.txt)
    --max        escribir solo las primeras N instancias (en total)
    --java-home  JDK a usar (por defecto JAVA_HOME, o java/javac del PATH)

  Salida B-UML (como beapi_gen.py --buml):
    --buml PROYECTO.json   proyecto del editor web con el modelo de clases (el .json exportado del editor);
                           escribe una copia del proyecto con un diagrama de objetos por instancia
    --buml-output ARCHIVO  proyecto de salida (por defecto <ser>_buml.json)
    --buml-instances LISTA solo esas instancias, p.ej. 1,3,5-8 (por defecto todas las leídas)
    --buml-split           un proyecto por instancia (<salida>_<n>.json)
    --no-txt               no escribir el .txt
    --conformance          evalúa con B-OCL los invariantes OCL del modelo sobre cada diagrama de objetos y
                           escribe <salida B-UML>_conformance.txt (en inglés): por invariante, cuántas
                           instancias dan PASS / VIOLATED / NOT EVALUATED / NO OBJECTS, por qué B-OCL no
                           pudo evaluarlo y qué objetos lo violan (instancias con los mismos objetos juntas).
                           Necesita BESSER y B-OCL: ejecutar con el python del entorno virtual de BESSER.
    --conformance-groups N grupos de objetos violadores que se muestran por invariante (10; 0 = todos)

Ejemplos (desde bounded-exhaustive-api-master):
    python3 ser_dump.py caseStudies/genealogy/serializedObjects \\
        -a caseStudies/genealogy/genealogy.abstraction.txt      # -> caseStudies/genealogy/serializedObjects.txt

    python3 ser_dump.py caseStudies/nuevo_booking/booking_obj.ser \\
        -a caseStudies/nuevo_booking/nuevo_booking.abstraction.txt

    python3 ser_dump.py caseStudies/nuevo_booking/booking_obj.ser \\
        -a caseStudies/nuevo_booking/nuevo_booking.abstraction.txt \\
        --buml caseStudies/nuevo_booking/nuevo_booking.json --buml-instances 1-20

Notación de la salida, una instancia (un objeto raíz del .ser) por bloque:
    Booking_1(id=1, check_in=2000-01-02, booking_status=BookingStatus.confirmed,
              booking_contact=Employee_1, rooms=[Room_1])
Cada objeto recibe un nombre Clase_n, numerado dentro de su instancia; los
atributos se escriben como valores y las asociaciones con los nombres de los
objetos enlazados ([...] si el extremo es múltiple).

Estructura (pensada para agregar otras salidas, p.ej. un modelo de objetos B-UML):

    Abstraction        función de abstracción leída del .txt o .json
         |
    JavaSerReader      deserializa el .ser en la JVM y llama a los getters  -> ObjectGraph
         |                (un grafo por objeto raíz, sin nada de Java ni del formato de salida)
    ObjectGraphWriter  interfaz de salida: open(abstraction) / write(graph) / close()
         +-- TextWriter            escribe el .txt
         +-- BumlProjectWriter     escribe el proyecto del editor web: modelo de clases + diagramas de objetos

    ConformanceChecker     (--conformance) evalúa con B-OCL los diagramas del BumlProjectWriter

Se pueden usar varios writers a la vez: el .ser se lee una sola vez.
Sin --conformance solo usa la biblioteca estándar de Python (no necesita BESSER instalado); necesita un JDK
(javac y java), 8 o posterior.
"""
import argparse
import datetime
import json
import os
import re
import shutil
import subprocess
import sys
import tempfile
import time
import uuid
from abc import ABC, abstractmethod
from collections import Counter
from dataclasses import dataclass, field
from typing import Any, Dict, Iterator, List, Optional


# =============================================================== función de abstracción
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
        upper = self.multiplicity.split("..")[-1]
        return upper == "*" or int(upper) > 1


@dataclass
class ClassSpec:
    name: str
    abstract: bool = False
    extends: List[str] = field(default_factory=list)
    attributes: List[AttributeSpec] = field(default_factory=list)      # propios y heredados
    associations: List[AssociationSpec] = field(default_factory=list)  # propios y heredados


@dataclass
class Abstraction:
    model: str
    enumerations: Dict[str, List[str]]
    classes: Dict[str, ClassSpec]


def load_abstraction(path: str) -> Abstraction:
    """Función de abstracción de abstraction_function_v2.py, en formato .json o .txt."""
    with open(path, encoding="utf-8") as f:
        text = f.read()
    if text.lstrip().startswith("{"):
        return _abstraction_from_json(json.loads(text))
    return _abstraction_from_text(text, path)


def _abstraction_from_json(data: dict) -> Abstraction:
    classes = {}
    for name, c in data["classes"].items():
        classes[name] = ClassSpec(
            name, c.get("abstract", False), list(c.get("extends", [])),
            [AttributeSpec(attr, a["type"], a["getter"], a.get("inherited_from"))
             for attr, a in c.get("attributes", {}).items()],
            [AssociationSpec(role, e["type"], e["multiplicity"], e["getter"], e.get("opposite"),
                             e.get("association", ""), e.get("inherited_from"))
             for role, e in c.get("associations", {}).items()])
    return Abstraction(data.get("model", ""), dict(data.get("enumerations", {})), classes)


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


def _abstraction_from_text(text: str, path: str) -> Abstraction:
    model, enumerations, classes = "", {}, {}
    enum, cls, section = None, None, None
    for number, line in enumerate(text.splitlines(), 1):
        def match(regex):
            return regex.match(line)

        if m := match(_RE_MODEL):
            model = m["model"]
        if not line.strip() or line.lstrip().startswith("#"):
            continue
        if m := match(_RE_ENUM):
            enum, cls, section = m["name"], None, None
            enumerations[enum] = []
        elif enum and (m := match(_RE_LITERALS)):
            enumerations[enum] = [lit.strip() for lit in m["literals"].split(",") if lit.strip()]
        elif m := match(_RE_CLASS):
            parents = [p.strip() for p in (m["parents"] or "").split(",") if p.strip()]
            enum, cls, section = None, ClassSpec(m["name"], bool(m["abstract"]), parents), None
            classes[cls.name] = cls
        elif cls and (m := match(_RE_SECTION)):
            section = m["section"]
        elif cls and match(_RE_NONE):
            pass
        elif cls and section == "getters" and (m := match(_RE_ATTRIBUTE)):
            cls.attributes.append(AttributeSpec(m["name"], m["type"], m["getter"], m["origin"]))
        elif cls and section == "associations" and (m := match(_RE_ASSOCIATION)):
            opposite = None if m["opposite"] == "-" else m["opposite"]
            cls.associations.append(AssociationSpec(m["role"], m["type"], m["mult"], m["getter"], opposite,
                                                    m["assoc"], m["origin"]))
        else:
            raise SystemExit(f"{path}:{number}: línea no reconocida en la función de abstracción:\n    {line}")
    return Abstraction(model, enumerations, classes)


# ======================================================================= grafo de objetos
@dataclass(frozen=True)
class EnumValue:
    enumeration: str
    literal: str

    def __str__(self):
        return f"{self.enumeration}.{self.literal}"


@dataclass(frozen=True)
class OpaqueValue:
    """Valor de un tipo que no es del modelo ni primitivo (se guarda su toString())."""
    java_class: str
    text: str


@dataclass(frozen=True)
class ReadError:
    """El getter no existe o lanzó una excepción."""
    message: str


@dataclass
class ObjectInstance:
    oid: str                                # nombre del objeto: Clase_n
    class_name: str                         # clase dinámica (p.ej. Employee aunque el rol sea Person)
    attributes: Dict[str, Any]              # atributo -> int/float/bool/str/date/EnumValue/None/...
    links: Dict[str, Any]                   # rol -> lista de oid (o ReadError)
    known: bool = True                      # False: su clase no está en la función de abstracción


@dataclass
class ObjectGraph:
    """Un objeto raíz del .ser y todo lo alcanzable desde él por las asociaciones."""
    index: int                              # número de instancia (desde 1); con una carpeta, sigue entre archivos
    root: str                               # oid del objeto raíz
    objects: Dict[str, ObjectInstance]      # en orden de recorrido (el raíz primero)
    source: str = ""                        # con una carpeta: nombre del .ser del que se leyó
    source_index: int = 0                   # con una carpeta: posición dentro de ese .ser (desde 1)


# ============================================================== lectura del .ser (Java)
_JAVA_HELPER = r'''
import java.io.*;
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/** Ayudante de ser_dump.py: deserializa un .ser de BEAPI y, para cada objeto raíz, recorre el grafo
 *  llamando a los getters de la especificación. Escribe una línea JSON por objeto raíz. */
public class SerDump {
    static final Map<String, List<String[]>> ATTRS = new HashMap<String, List<String[]>>();
    static final Map<String, List<String[]>> LINKS = new HashMap<String, List<String[]>>();
    static final Set<String> CLASSES = new HashSet<String>();
    static final Set<String> WARNED = new HashSet<String>();

    public static void main(String[] args) throws Exception {
        for (String line : Files.readAllLines(Paths.get(args[0]), StandardCharsets.UTF_8)) {
            String[] p = line.split("\t");
            CLASSES.add(p[1]);
            if (p[0].equals("A")) list(ATTRS, p[1]).add(new String[] {p[2], p[3]});
            else if (p[0].equals("L")) list(LINKS, p[1]).add(new String[] {p[2], p[3]});
        }
        PrintStream out = new PrintStream(new BufferedOutputStream(new FileOutputStream(FileDescriptor.out)),
                                          false, "UTF-8");
        ObjectInputStream in = new ObjectInputStream(new BufferedInputStream(new FileInputStream(args[1])));
        int index = 0;
        while (true) {
            Object root;
            try {
                root = in.readObject();
            } catch (EOFException e) {
                break;
            }
            out.println(dump(++index, root));
            if (index % 50 == 0) out.flush();
        }
        in.close();
        out.flush();
    }

    static List<String[]> list(Map<String, List<String[]>> map, String key) {
        List<String[]> l = map.get(key);
        if (l == null) map.put(key, l = new ArrayList<String[]>());
        return l;
    }

    /** Nombre de la clase de la especificación que describe a c: la propia o el ancestro más cercano. */
    static String specClass(Class<?> c) {
        for (Class<?> k = c; k != null; k = k.getSuperclass())
            if (CLASSES.contains(k.getSimpleName())) return k.getSimpleName();
        return null;
    }

    static String dump(int index, Object root) {
        final IdentityHashMap<Object, String> ids = new IdentityHashMap<Object, String>();
        final Map<String, Integer> counters = new HashMap<String, Integer>();
        final ArrayDeque<Object> pending = new ArrayDeque<Object>();
        StringBuilder sb = new StringBuilder();
        sb.append("{\"index\":").append(index).append(",\"root\":");
        str(sb, id(root, ids, counters, pending));
        sb.append(",\"objects\":[");
        boolean first = true;
        while (!pending.isEmpty()) {
            Object o = pending.poll();
            if (!first) sb.append(',');
            first = false;
            String spec = specClass(o.getClass());
            sb.append("{\"id\":");
            str(sb, ids.get(o));
            sb.append(",\"class\":");
            str(sb, o.getClass().getSimpleName());
            sb.append(",\"known\":").append(spec != null);
            if (spec == null && WARNED.add(o.getClass().getName()))
                System.err.println("aviso: la clase " + o.getClass().getName()
                                   + " no está en la función de abstracción");
            sb.append(",\"attributes\":{");
            boolean f = true;
            for (String[] a : spec == null ? Collections.<String[]>emptyList() : list(ATTRS, spec)) {
                if (!f) sb.append(',');
                f = false;
                str(sb, a[0]);
                sb.append(':');
                try {
                    value(sb, call(o, a[1]));
                } catch (Throwable t) {
                    error(sb, t);
                }
            }
            sb.append("},\"links\":{");
            f = true;
            for (String[] l : spec == null ? Collections.<String[]>emptyList() : list(LINKS, spec)) {
                if (!f) sb.append(',');
                f = false;
                str(sb, l[0]);
                sb.append(':');
                Object v;
                try {
                    v = call(o, l[1]);
                } catch (Throwable t) {
                    error(sb, t);
                    continue;
                }
                sb.append('[');
                Collection<?> targets = v == null ? Collections.emptyList()
                        : v instanceof Collection ? (Collection<?>) v : Collections.singletonList(v);
                boolean ft = true;
                for (Object t : targets) {
                    if (t == null) continue;
                    if (!ft) sb.append(',');
                    ft = false;
                    str(sb, id(t, ids, counters, pending));
                }
                sb.append(']');
            }
            sb.append("}}");
        }
        return sb.append("]}").toString();
    }

    static String id(Object o, IdentityHashMap<Object, String> ids, Map<String, Integer> counters,
                     ArrayDeque<Object> pending) {
        String id = ids.get(o);
        if (id == null) {
            String name = o.getClass().getSimpleName();
            Integer n = counters.get(name);
            n = n == null ? 1 : n + 1;
            counters.put(name, n);
            ids.put(o, id = name + "_" + n);
            pending.add(o);
        }
        return id;
    }

    static Object call(Object o, String getter) throws Throwable {
        Method m;
        try {
            m = o.getClass().getMethod(getter);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException("no existe el getter " + o.getClass().getSimpleName() + "." + getter + "()");
        }
        try {
            return m.invoke(o);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    static void error(StringBuilder sb, Throwable t) {
        sb.append("{\"error\":");
        str(sb, t.getMessage() != null && t instanceof RuntimeException && t.getClass() == RuntimeException.class
                ? t.getMessage() : t.toString());
        sb.append('}');
    }

    static void value(StringBuilder sb, Object v) {
        if (v == null) {
            sb.append("null");
        } else if (v instanceof String || v instanceof Character) {
            str(sb, v.toString());
        } else if (v instanceof Boolean || v instanceof Integer || v instanceof Long
                   || v instanceof Short || v instanceof Byte) {
            sb.append(v);
        } else if (v instanceof Float || v instanceof Double) {
            double d = ((Number) v).doubleValue();
            if (Double.isNaN(d) || Double.isInfinite(d)) {
                sb.append("{\"special\":");
                str(sb, v.toString());
                sb.append('}');
            } else {
                sb.append(v);
            }
        } else if (v instanceof Enum) {
            sb.append("{\"enum\":");
            str(sb, ((Enum<?>) v).getDeclaringClass().getSimpleName());
            sb.append(",\"literal\":");
            str(sb, ((Enum<?>) v).name());
            sb.append('}');
        } else if (v.getClass().getName().startsWith("java.time.")) {
            sb.append("{\"temporal\":");
            str(sb, v.getClass().getSimpleName());
            sb.append(",\"text\":");
            str(sb, v.toString());
            sb.append('}');
        } else {
            sb.append("{\"other\":");
            str(sb, v.getClass().getName());
            sb.append(",\"text\":");
            str(sb, String.valueOf(v));
            sb.append('}');
        }
    }

    static void str(StringBuilder sb, String s) {
        sb.append('"');
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '"' || c == '\\') sb.append('\\').append(c);
            else if (c < 0x20) sb.append(String.format("\\u%04x", (int) c));
            else sb.append(c);
        }
        sb.append('"');
    }
}
'''


class JavaSerReader:
    """Lee un .ser de BEAPI llamando por reflection a los getters de la función de abstracción.

    Compila el ayudante Java (SerDump) en un directorio temporal, lo ejecuta con el classpath del
    modelo y convierte cada línea JSON que escribe en un ObjectGraph."""

    def __init__(self, abstraction: Abstraction, classpath: str, java_home: Optional[str] = None):
        self.abstraction = abstraction
        self.classpath = classpath
        self.java = self._tool("java", java_home)
        self.javac = self._tool("javac", java_home)

    @staticmethod
    def _tool(name: str, java_home: Optional[str]) -> str:
        home = java_home or os.environ.get("JAVA_HOME")
        path = os.path.join(home, "bin", name) if home else shutil.which(name)
        if not path or not os.path.exists(path):
            raise SystemExit(f"no se encuentra {name}: instale un JDK o indique --java-home")
        return path

    def _spec_lines(self) -> List[str]:
        lines = []
        for cls in self.abstraction.classes.values():
            lines.append(f"C\t{cls.name}")
            lines += [f"A\t{cls.name}\t{a.name}\t{a.getter}" for a in cls.attributes]
            lines += [f"L\t{cls.name}\t{e.role}\t{e.getter}" for e in cls.associations]
        return lines

    def read(self, ser_path: str, limit: Optional[int] = None) -> Iterator[ObjectGraph]:
        with tempfile.TemporaryDirectory(prefix="ser_dump_") as tmp:
            self._compile(tmp)
            spec = os.path.join(tmp, "spec.tsv")
            with open(spec, "w", encoding="utf-8") as f:
                f.write("\n".join(self._spec_lines()) + "\n")
            errors_path = os.path.join(tmp, "stderr.txt")
            with open(errors_path, "w+", encoding="utf-8") as errors:
                process = subprocess.Popen(
                    [self.java, "-cp", tmp + os.pathsep + self.classpath, "SerDump", spec, ser_path],
                    stdout=subprocess.PIPE, stderr=errors, text=True, encoding="utf-8")
                count = 0
                try:
                    for line in process.stdout:
                        yield self._graph(json.loads(line))
                        count += 1
                        if limit is not None and count >= limit:
                            break
                finally:
                    if process.poll() is None:
                        process.kill()
                    process.wait()
                errors.seek(0)
                messages = errors.read().strip()
            if process.returncode not in (0, -9) and not (limit is not None and count >= limit):
                raise SystemExit(f"error al leer {ser_path} en la JVM:\n{messages}")
            if messages and process.returncode == 0:
                print(messages, file=sys.stderr)

    def _compile(self, tmp: str):
        source = os.path.join(tmp, "SerDump.java")
        with open(source, "w", encoding="utf-8") as f:
            f.write(_JAVA_HELPER)
        # --release 8: que corra también en una JVM 8 (javac 8 no conoce la opción)
        for extra in (["--release", "8"], []):
            result = subprocess.run([self.javac, *extra, "-encoding", "UTF-8", "-d", tmp, source],
                                    capture_output=True, text=True)
            if result.returncode == 0:
                return
        raise SystemExit(f"no se pudo compilar el ayudante Java:\n{result.stderr}")

    def _graph(self, data: dict) -> ObjectGraph:
        objects = {}
        for o in data["objects"]:
            objects[o["id"]] = ObjectInstance(
                o["id"], o["class"],
                {name: self._value(v) for name, v in o["attributes"].items()},
                {role: (ReadError(v["error"]) if isinstance(v, dict) else list(v)) for role, v in o["links"].items()},
                o.get("known", True))
        return ObjectGraph(data["index"], data["root"], objects)

    @staticmethod
    def _value(v):
        if not isinstance(v, dict):
            return v                                   # None, bool, int, float, str
        if "enum" in v:
            return EnumValue(v["enum"], v["literal"])
        if "error" in v:
            return ReadError(v["error"])
        if "special" in v:
            return float(v["special"].replace("Infinity", "inf"))
        if "temporal" in v:
            parse = {"LocalDate": datetime.date.fromisoformat, "LocalDateTime": datetime.datetime.fromisoformat,
                     "LocalTime": datetime.time.fromisoformat}.get(v["temporal"])
            try:
                return parse(v["text"]) if parse else OpaqueValue("java.time." + v["temporal"], v["text"])
            except ValueError:
                return OpaqueValue("java.time." + v["temporal"], v["text"])
        return OpaqueValue(v.get("other", "?"), v.get("text", ""))


# ===================================================================== salidas (writers)
class ObjectGraphWriter(ABC):
    """Destino de los grafos leídos del .ser. Se usa como context manager:

        with TextWriter("salida.txt") as writer:
            writer.open(abstraction)
            for graph in reader.read(ser): writer.write(graph)

    Para otra salida (p.ej. un ObjectModel de B-UML) basta con implementar estos tres métodos."""

    def open(self, abstraction: Abstraction, source: str = ""):
        """Antes del primer grafo."""

    @abstractmethod
    def write(self, graph: ObjectGraph):
        """Un objeto raíz del .ser con todo lo alcanzable desde él."""

    def close(self):
        """Después del último grafo."""

    def __enter__(self):
        return self

    def __exit__(self, *exc):
        self.close()


class TextFormatter:
    """Notación de texto de los objetos: Clase_n(atributo=valor, ..., rol=Objeto|[Objetos]).
    La usan TextWriter y el informe de --conformance."""

    def __init__(self, abstraction: Abstraction):
        self.abstraction = abstraction

    def format_graph(self, graph: ObjectGraph) -> List[str]:
        return [self.format_object(obj) for obj in graph.objects.values()]

    def format_object(self, obj: ObjectInstance) -> str:
        if not obj.known:
            return f"{obj.oid}(?)"
        parts = [f"{name}={self.format_value(v)}" for name, v in obj.attributes.items()]
        specs = {e.role: e for e in self.abstraction.classes[self._spec_name(obj)].associations}
        for role, targets in obj.links.items():
            if isinstance(targets, ReadError):
                parts.append(f"{role}=!error({targets.message})")
            elif specs.get(role) is not None and specs[role].many:
                parts.append(f"{role}=[{', '.join(targets)}]")
            else:
                parts.append(f"{role}={targets[0] if targets else 'null'}"
                             + (f" +{len(targets) - 1}" if len(targets) > 1 else ""))
        return f"{obj.oid}({', '.join(parts)})"

    def _spec_name(self, obj: ObjectInstance) -> str:
        """Clase de la abstracción que describe el objeto: la suya o (si no está) un ancestro que tenga sus roles."""
        if obj.class_name in self.abstraction.classes:
            return obj.class_name
        for cls in self.abstraction.classes.values():
            if {e.role for e in cls.associations} == set(obj.links):
                return cls.name
        return next(iter(self.abstraction.classes))

    @staticmethod
    def format_value(v) -> str:
        if v is None:
            return "null"
        if isinstance(v, bool):
            return "true" if v else "false"
        if isinstance(v, str):
            return json.dumps(v, ensure_ascii=False)
        if isinstance(v, (datetime.date, datetime.time)):
            return v.isoformat()
        if isinstance(v, ReadError):
            return f"!error({v.message})"
        if isinstance(v, OpaqueValue):
            return f"<{v.java_class}: {v.text}>"
        return str(v)                                   # int, float, EnumValue


class TextWriter(ObjectGraphWriter):
    """Escribe cada instancia como líneas Clase_n(atributo=valor, ..., rol=Objeto|[Objetos])."""

    def __init__(self, path: str):
        self.path = path
        self.file = None
        self.instances = 0
        self.per_class = Counter()
        self.current_source = None

    def open(self, abstraction: Abstraction, source: str = ""):
        self.formatter = TextFormatter(abstraction)
        self.file = open(self.path, "w", encoding="utf-8")
        self.file.write(
            f"# Objetos de {source}  (modelo {abstraction.model})\n"
            "# Notación: Clase_n(atributo=valor, ..., rol=Objeto | rol=[Objetos])\n"
            "#   Clase_n numera los objetos dentro de cada instancia; null = sin valor; [] = sin enlaces.\n"
            "#   ? = la clase no está en la función de abstracción; !error = el getter falló.\n\n")

    def write(self, graph: ObjectGraph):
        self.instances += 1
        origin = ""
        if graph.source:
            if graph.source != self.current_source:
                self.current_source = graph.source
                self.file.write(f"# ===== {graph.source} =====\n\n")
            origin = f"{graph.source} #{graph.source_index}, "
        self.file.write(f"## Instancia {graph.index}  ({origin}raíz {graph.root}, {len(graph.objects)} objetos)\n")
        for obj in graph.objects.values():
            self.per_class[obj.class_name] += 1
        self.file.write("\n".join(self.formatter.format_graph(graph)) + "\n\n")
        self.file.flush()

    def close(self):
        if self.file is None:
            return
        summary = ", ".join(f"{name}={n}" for name, n in sorted(self.per_class.items()))
        self.file.write(f"# Total: {self.instances} instancias; objetos por clase: {summary or '-'}\n")
        self.file.close()
        self.file = None


class BumlProjectWriter(ObjectGraphWriter):
    """Escribe una copia del proyecto B-UML del editor web (el modelo de clases) con un diagrama de
    objetos (ObjectDiagram) por instancia, como beapi_gen.py --buml. El archivo se abre en el editor
    (https://editor.besser-pearl.org, Import project).

    Los diagramas referencian el diagrama de clases activo del proyecto, resuelto por nombre de clase,
    atributo y rol (los ids del editor no son los de la función de abstracción). Las funciones
    class_diagram_index, find_relationship, buml_object_diagram y link_geometry son las de beapi_gen.py,
    adaptadas a ObjectGraph: si cambia el formato del editor, hay que cambiar ambos archivos."""

    def __init__(self, project_path: str, output_path: str, selection: Optional[List[int]] = None,
                 split: bool = False):
        self.project_path = project_path
        self.output_path = output_path
        self.selection = set(selection) if selection else None   # índices de instancia (desde 1); None = todas
        self.split = split
        self.diagrams = []                                        # [(índice de instancia, diagrama)]
        self.graphs = {}                                          # índice de instancia -> ObjectGraph
        self.skipped = Counter()                                  # clases de objetos que no se pudieron dibujar
        self.outputs = []

    def open(self, abstraction: Abstraction, source: str = ""):
        self.abstraction = abstraction
        with open(self.project_path, encoding="utf-8") as f:
            self.data = json.load(f)
        if not isinstance(self.data.get("project"), dict) or "diagrams" not in self.data["project"]:
            raise SystemExit(f"{self.project_path} no es un proyecto del editor web de BESSER (falta project.diagrams)")
        self.class_diagram = class_diagram_json(self.data)
        self.index = class_diagram_index(self.class_diagram["model"])
        self.now = datetime.datetime.now(datetime.timezone.utc).strftime("%Y-%m-%dT%H:%M:%S.%f")[:-3] + "Z"
        self.source = source

    def write(self, graph: ObjectGraph):
        if self.selection is not None and graph.index not in self.selection:
            return
        self.diagrams.append((graph.index, buml_object_diagram(self.structure(graph), graph.index,
                                                               self.class_diagram, self.index, self.now)))
        self.graphs[graph.index] = graph          # para el informe de --conformance

    def structure(self, graph: ObjectGraph) -> dict:
        """El grafo en el formato de estructura de beapi_gen.py: objetos con sus valores y links sin repetir
        (A.rol -> B y B.opuesto -> A son un solo link)."""
        objects, links, seen = [], [], set()
        for obj in graph.objects.values():
            if not obj.known or obj.class_name not in self.index["classes"]:
                self.skipped[obj.class_name] += 1
                continue
            objects.append({"id": obj.oid, "class": obj.class_name,
                            "attributes": [{"name": n, "value": self.editor_value(v)} for n, v in obj.attributes.items()
                                           if not isinstance(v, ReadError)]})
        drawn = {o["id"] for o in objects}
        for obj in graph.objects.values():
            if obj.oid not in drawn:
                continue
            ends = {e.role: e for e in self.abstraction.classes[obj.class_name].associations}
            for role, targets in obj.links.items():
                if isinstance(targets, ReadError) or role not in ends:
                    continue
                end = ends[role]
                for target in targets:
                    key = (end.association, frozenset((obj.oid, target)))
                    if target not in drawn or key in seen:
                        continue
                    seen.add(key)
                    links.append({"association": end.association, "source": obj.oid, "sourceClass": obj.class_name,
                                  "sourceEnd": role, "target": target,
                                  "targetClass": graph.objects[target].class_name, "targetEnd": end.opposite})
        return {"root": graph.root, "objects": objects, "links": links}

    @staticmethod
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

    def close(self):
        if not hasattr(self, "data"):
            return
        if not self.diagrams:
            print("aviso: ninguna instancia seleccionada; no se escribe el proyecto B-UML", file=sys.stderr)
            return
        if self.skipped:
            print("aviso: objetos que no están en el diagrama de clases y no se dibujaron: "
                  + ", ".join(f"{c}={n}" for c, n in sorted(self.skipped.items())), file=sys.stderr)
        project = self.data["project"]
        base, ext = os.path.splitext(self.output_path)
        groups = ([(f"{base}_{i}{ext}", f"_{i}", [d]) for i, d in self.diagrams] if self.split
                  else [(self.output_path, "", [d for _, d in self.diagrams])])
        for path, suffix, group in groups:
            existing = project["diagrams"].get("ObjectDiagram", [])
            new_project = dict(project,
                               id="project_%d_%s" % (time.time() * 1000, uuid.uuid4().hex[:9]),
                               name=f"{project.get('name', 'modelo')}_beapi{suffix}",
                               createdAt=self.now,
                               diagrams=dict(project["diagrams"], ObjectDiagram=existing + group),
                               currentDiagramIndices=dict(project.get("currentDiagramIndices") or {},
                                                          ObjectDiagram=len(existing)))
            with open(path, "w", encoding="utf-8") as f:
                json.dump(dict(self.data, project=new_project), f, indent=2, ensure_ascii=False)
                f.write("\n")
            self.outputs.append(path)


# ------------------------------------------------- proyecto del editor web (como beapi_gen.py)
BUML_CLASS_TYPES = ("Class", "AbstractClass")
BUML_ASSOC_TYPES = ("ClassBidirectional", "ClassUnidirectional", "ClassComposition", "ClassAggregation")
OBJ_WIDTH, OBJ_HEADER, ATTR_HEIGHT, COL_GAP, ROW_GAP = 240, 40, 25, 160, 40   # geometría del editor
DIAGRAM_TITLE = "BEAPI instance %s"


def class_diagram_json(data: dict) -> dict:
    """Diagrama de clases activo de un proyecto del editor (currentDiagramIndices)."""
    project = data["project"]
    diagrams = project["diagrams"].get("ClassDiagram")
    if not diagrams:
        raise SystemExit("el proyecto no tiene diagramas de clases")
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
    opuesto; 'invertido' indica que el source del link es el target de la relación."""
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
    raise SystemExit("ninguna asociación del diagrama de clases corresponde al link %s.%s -> %s"
                     % (link["sourceClass"], link["sourceEnd"], link["targetClass"]))


def buml_object_diagram(structure: dict, number: int, class_diagram: dict, index: dict, now: str) -> dict:
    """Una estructura (objetos y links) como ObjectDiagram del editor web de BESSER."""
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


def parse_selection(spec: Optional[str]) -> Optional[List[int]]:
    """'1,3,5-8' -> [1, 3, 5, 6, 7, 8] (números de instancia desde 1). None -> todas."""
    if not spec:
        return None
    numbers = []
    for part in spec.split(","):
        part = part.strip()
        if re.fullmatch(r"\d+-\d+", part):
            low, high = map(int, part.split("-"))
            numbers += range(low, high + 1)
        elif part.isdigit():
            numbers.append(int(part))
        else:
            raise SystemExit(f"--buml-instances: '{part}' no es un número ni un rango (p.ej. 1,3,5-8)")
    return sorted(set(numbers))


# ================================================================ --conformance (B-OCL)
# resultado de un invariante en una instancia (el informe está en inglés básico)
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


def import_besser():
    """Módulos de BESSER y B-OCL que usa --conformance (el resto del script no los necesita).

    Si besser no está instalado, lo busca en la variable BESSER_HOME o subiendo desde la carpeta del
    script hasta un directorio que contenga besser/BUML. Las dependencias (antlr4, bocl, ...) tienen que
    estar instaladas: usar el python del entorno virtual de BESSER."""
    try:
        import besser  # noqa: F401
    except ImportError:
        candidates = [os.environ["BESSER_HOME"]] if os.environ.get("BESSER_HOME") else []
        folder = os.path.dirname(os.path.abspath(__file__))
        while os.path.dirname(folder) != folder:
            candidates.append(folder)
            folder = os.path.dirname(folder)
        root = next((c for c in candidates if os.path.isdir(os.path.join(c, "besser", "BUML"))), None)
        if root is None:
            raise SystemExit("--conformance necesita BESSER: instálelo o defina BESSER_HOME")
        sys.path.insert(0, root)
    try:
        from antlr4 import CommonTokenStream, InputStream
        from besser.BUML.notations.ocl.BOCLLexer import BOCLLexer
        from besser.BUML.notations.ocl.BOCLParser import BOCLParser
        from besser.BUML.notations.ocl.error_handling import BOCLErrorListener, BOCLSyntaxError
        from besser.BUML.notations.ocl.visitor import BOCLVisitorImpl
        from besser.utilities.web_modeling_editor.backend.services.converters import (
            process_class_diagram, process_object_diagram)
        from besser.BUML.metamodel.object import Link, LinkEnd
        from bocl.evaluator import Evaluator
    except ModuleNotFoundError as e:
        raise SystemExit(f"--conformance: falta el módulo '{e.name}'. Use el python del entorno virtual de "
                         f"BESSER (p.ej. ../venv/bin/python ser_dump.py ...) o instale sus dependencias "
                         f"(pip install -r <BESSER>/requirements.txt)")
    return dict(CommonTokenStream=CommonTokenStream, InputStream=InputStream, BOCLLexer=BOCLLexer,
                BOCLParser=BOCLParser, BOCLErrorListener=BOCLErrorListener, BOCLSyntaxError=BOCLSyntaxError,
                BOCLVisitorImpl=BOCLVisitorImpl, process_class_diagram=process_class_diagram,
                process_object_diagram=process_object_diagram, Link=Link, LinkEnd=LinkEnd,
                Evaluator=Evaluator)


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


class ConformanceChecker:
    """Evalúa con B-OCL los invariantes del diagrama de clases sobre los diagramas de objetos de cada
    instancia, como beapi_gen.py --conformance (eval_bocl_interpreter.evaluate), y además identifica qué
    objetos violan cada invariante y los escribe con la notación del .txt.

    Cómo evalúa B-OCL (bocl.OCLWrapper + bocl.evaluator.Evaluator):
      1. el invariante se parsea con la gramática ANTLR de BESSER (BOCLLexer/BOCLParser) y BOCLVisitorImpl
         construye un AST con los elementos del modelo de dominio (Property, OperationCallExpression, ...);
      2. Evaluator recorre el AST para CADA objeto de la clase de contexto y arma una expresión Python
         reemplazando self.atributo por su valor en ese objeto; une las de todos los objetos con 'and';
      3. evalúa esa expresión con eval(): True = se cumple, False = se viola, excepción = no evaluable.
    Para saber QUÉ objeto viola el invariante, este checker repite el paso 2 objeto por objeto
    (evaluate_object) y conserva la expresión Python de los que dan False."""

    def __init__(self, formatter: TextFormatter):
        self.m = import_besser()
        self.formatter = formatter

    def parse(self, constraint, domain, om):
        """AST del invariante y nombre de la clase de contexto (lo mismo que hace bocl.OCLWrapper.evaluate)."""
        m = self.m
        listener = m["BOCLErrorListener"]()
        lexer = m["BOCLLexer"](m["InputStream"](constraint.expression))
        lexer.removeErrorListeners()
        lexer.addErrorListener(listener)
        parser = m["BOCLParser"](m["CommonTokenStream"](lexer))
        parser.removeErrorListeners()
        parser.addErrorListener(listener)
        tree = parser.oclFile()
        if listener.has_errors():
            raise m["BOCLSyntaxError"](listener.errors)
        visitor = m["BOCLVisitorImpl"](domain, om, constraint.context)
        return visitor.visit(tree), visitor.context_name

    def evaluate_all(self, ast, om, context_name) -> bool:
        """Resultado del invariante en el modelo de objetos (bocl.evaluator.Evaluator.evaluate)."""
        return bool(self.m["Evaluator"]().evaluate(ast, om, context_name))

    def evaluate_object(self, ast, om, context_name, obj):
        """(resultado, expresión Python) del invariante para UN objeto de contexto: el mismo cálculo que
        Evaluator.evaluate, sin la conjunción sobre todos los objetos."""
        ev = self.m["Evaluator"]()
        ev.om, ev.context_name = om, context_name
        expression = [""]
        ev.update_logical_exp(ast, expression, obj)
        ev._preprocess(expression)
        return bool(eval(expression[0])), expression[0].strip()

    def object_model(self, class_diagram: dict, diagram: dict, domain):
        """Modelo de objetos B-UML del diagrama del editor. Los objetos los crea BESSER
        (process_object_diagram); los links los crea este método, porque BESSER elige el extremo de la
        asociación por el tipo del objeto y falla cuando la herencia tiene más de un nivel
        (Adam -> Man -> Person: 'Expected 2 link ends but got 0') y, en asociaciones reflexivas
        (Person - Person), conecta ambos extremos al objeto origen. Acá el extremo se elige por rol: el
        origen del ObjectLink corresponde al rol 'source' de la relación del diagrama de clases."""
        m = self.m
        model = diagram["model"]
        is_link = lambda r: r.get("type") == "ObjectLink"
        objects_only = dict(model, referenceDiagramData=class_diagram["model"],
                            relationships={k: r for k, r in model["relationships"].items() if not is_link(r)})
        om = m["process_object_diagram"](dict(diagram, model=objects_only), domain)
        objects = {o.name: o for o in om.objects}
        element_name = {k: e["name"] for k, e in model["elements"].items()}
        class_relationships = class_diagram["model"]["relationships"]
        class_name = {k: e.get("name") for k, e in class_diagram["model"]["elements"].items()}
        for r in filter(is_link, model["relationships"].values()):
            rel = class_relationships[r["associationId"]]
            association = next(a for a in domain.associations if a.name == rel.get("name"))
            ends = {e.name: e for e in association.ends}
            connections = []
            for side in ("source", "target"):
                role = rel[side].get("role") or class_name[rel[side]["element"]].lower()
                end = ends[role]
                obj = objects[element_name[r[side]["element"]]]
                connections.append(m["LinkEnd"](name=f"{role}_end", association_end=end, object=obj))
            m["Link"](name=r.get("name") or association.name, association=association, connections=connections)
        return om

    def check(self, class_diagram: dict, items, report_path: str, project_path: str = "",
              max_groups: int = 10) -> dict:
        """items: [(índice de instancia, ObjectGraph, diagrama de objetos del editor)]. Escribe el informe en
        report_path y devuelve {"results", "instances", "summary"}.

        El informe se agrupa por invariante: cuántas instancias dan PASS, VIOLATED, NOT EVALUATED o
        NO OBJECTS; los errores de B-OCL se explican una vez por mensaje, y las violaciones se agrupan por
        objetos culpables (instancias con las mismas tuplas van juntas). max_groups limita los grupos de
        violaciones que se muestran por invariante (0 = todos)."""
        m = self.m
        domain = m["process_class_diagram"](class_diagram)
        constraints = sorted((c for c in domain.constraints if re.search(r"\binv\b", c.expression)),
                             key=lambda c: c.name or "")
        # por invariante: instancias por resultado, errores {explicación: [instancias]} y
        # violaciones {objetos culpables: [instancias, objetos enlazados de la primera]}
        results = {c.name: {"constraint": c, **{r: [] for r in RESULTS}, "errors": {}, "violations": {}}
                   for c in constraints}
        instances = {PASS: 0, VIOLATED: 0, NOT_EVALUATED: 0}
        for index, graph, diagram in items:
            om = self.object_model(class_diagram, diagram, domain)
            violated = not_evaluated = False
            for c in constraints:
                r = results[c.name]
                context_objects = [o for o in om.objects if o.classifier.name == c.context.name]
                if not context_objects:
                    r[NO_OBJECTS].append(index)
                    continue
                try:
                    ast, context_name = self.parse(c, domain, om)
                    ok = self.evaluate_all(ast, om, context_name)
                except Exception as e:
                    r[NOT_EVALUATED].append(index)
                    r["errors"].setdefault(tuple(self.explain_error(e, c, domain)), []).append(index)
                    not_evaluated = True
                    continue
                if ok:
                    r[PASS].append(index)
                    continue
                r[VIOLATED].append(index)
                violated = True
                culprits, linked = self.violation_detail(graph, ast, om, context_name, context_objects)
                r["violations"].setdefault(culprits, [[], index, linked])[0].append(index)
            instances[VIOLATED if violated else NOT_EVALUATED if not_evaluated else PASS] += 1

        total = len(items)
        summary = self.summary_lines(results, instances, total)
        lines = ["OCL CONFORMANCE REPORT (B-OCL)",
                 "",
                 f"Project:      {project_path}",
                 f"Domain model: {domain.name} (class diagram '{class_diagram.get('title')}')",
                 f"Checked:      {total} instances (one object diagram per BEAPI instance)",
                 f"Invariants:   {len(constraints)}",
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
                 ""] + summary
        lines += ["", "=== DETAILS BY INVARIANT ==="]
        for n, r in enumerate(results.values(), 1):
            lines += [""] + self.invariant_detail(n, r, total, max_groups)
        with open(report_path, "w", encoding="utf-8") as f:
            f.write("\n".join(lines) + "\n")
        return {"results": results, "instances": instances, "summary": summary}

    @staticmethod
    def summary_lines(results: dict, instances: dict, total: int) -> List[str]:
        """Tabla con un renglón por invariante y el resultado de las instancias con todos juntos."""
        width = max([len("Invariant")] + [len(name) + 2 for name in results])
        header = "Invariant".ljust(width) + "".join(f"  {r}" for r in RESULTS)
        lines = [header, "-" * width + "".join("  " + "-" * len(r) for r in RESULTS)]
        warned = False
        for name, r in results.items():
            mark = " *" if r[PASS] and unsupported_calls(r["constraint"].expression) else ""
            warned = warned or bool(mark)
            lines.append((name + mark).ljust(width) + "".join(f"  {len(r[res]):>{len(res)}}" for res in RESULTS))
        if warned:
            lines += ["", "* B-OCL does not support some operations of this invariant: its PASS results",
                      "  may be wrong (see the details)."]
        lines += ["",
                  "Instances (all invariants together):",
                  f"  {instances[PASS]} of {total} pass every invariant.",
                  f"  {instances[VIOLATED]} of {total} violate at least one invariant.",
                  f"  {instances[NOT_EVALUATED]} of {total} have no violation, but some invariant could not be "
                  f"evaluated."]
        return lines

    @staticmethod
    def invariant_detail(n: int, r: dict, total: int, max_groups: int) -> List[str]:
        """Bloque del informe de un invariante: resultados, por qué no se pudo evaluar y qué objetos lo violan."""
        c = r["constraint"]
        lines = [f"[{n}] {c.name}", f"    {' '.join(c.expression.split())}"]
        present = [res for res in RESULTS if r[res]]
        if len(present) == 1:
            lines.append(f"    Result: {present[0]} in all {total} instances.")
        else:
            lines.append("    Result:")
            lines += [f"      {res:<13} {len(r[res]):>5} instances: {compact_ranges(r[res])}" for res in present]

        calls = unsupported_calls(c.expression)
        if r[PASS] and calls:
            lines += ["", "    Warning: B-OCL may report PASS even if the invariant is false."]
            lines += [f"    {line}" for line in unsupported_note(calls)]

        for explanation, idx in r["errors"].items():
            where = "all instances" if len(idx) == total else f"instances {compact_ranges(idx)}"
            lines += ["", f"    Why it could not be evaluated ({where}):"]
            lines += [f"      {line}" for line in explanation]

        if r["violations"]:
            groups = sorted(r["violations"].items(), key=lambda kv: kv[1][0][0])   # por primera instancia
            lines += ["", "    Objects that violate it (instances with the same objects are shown together):"]
            shown = groups if max_groups <= 0 else groups[:max_groups]
            for culprits, (idx, first, linked) in shown:
                title = f"Instance {idx[0]}" if len(idx) == 1 else \
                    f"Instances {compact_ranges(idx)} ({len(idx)} instances)"
                lines += ["", f"      {title}:"]
                lines += [f"        {line}" for line in culprits]
                if linked:
                    lines.append(f"        Linked objects (instance {first}):")
                    lines += [f"            {line}" for line in linked]
            if len(shown) < len(groups):
                rest = groups[len(shown):]
                lines += ["", f"      ... and {len(rest)} more groups ({sum(len(g[1][0]) for g in rest)} instances). "
                              f"Use --conformance-groups 0 to see all of them."]
        return lines

    def explain_error(self, exc: Exception, constraint, domain) -> List[str]:
        """Explicación en inglés básico de por qué B-OCL no pudo evaluar el invariante, con el mensaje original."""
        calls = unsupported_calls(constraint.expression)
        raw = f"B-OCL message: {type(exc).__name__}: {' '.join(str(exc).split())}"
        if isinstance(exc, self.m["BOCLSyntaxError"]):
            return [PARSE_FAILED, "The OCL text has a syntax error that the B-OCL grammar does not accept.", raw]
        missing = re.match(r"Property '(\w+)' not found in context '(\w+)'", str(exc))
        if missing:
            prop, context = missing.groups()
            lines = [PARSE_FAILED, f"It looked for '{prop}' in class '{context}' and did not find it."]
            owners = self.classes_with_property(domain, prop)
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

    @staticmethod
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

    def violation_detail(self, graph, ast, om, context_name, context_objects):
        """Para un invariante violado en una instancia: (líneas con los objetos que lo violan, cada uno con la
        expresión que evaluó B-OCL y su tupla, como clave de agrupación; tuplas de los objetos enlazados a ellos)."""
        lines, culprits = [], []
        for obj in context_objects:
            # Object.name de B-UML devuelve el atributo 'name' si la clase tiene uno (p.ej. Person):
            # el nombre del objeto (Booking_1, Person_1, ...) está en name_
            name = getattr(obj, "name_", None) or obj.name
            try:
                ok, expression = self.evaluate_object(ast, om, context_name, obj)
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
        linked = [self.formatter.format_object(graph.objects[name]) for name in self.linked_objects(graph, culprits)]
        return tuple(lines), linked

    @staticmethod
    def linked_objects(graph, names: List[str]) -> List[str]:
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


# ========================================================================= programa
def ser_files(path: str) -> List[str]:
    """El .ser indicado o, si es una carpeta, todos sus .ser en orden alfabético."""
    if not os.path.isdir(path):
        return [path]
    files = sorted(os.path.join(path, name) for name in os.listdir(path) if name.endswith(".ser"))
    if not files:
        raise SystemExit(f"no hay archivos .ser en {path}")
    return files


def read_ser_files(reader: "JavaSerReader", files: List[str], limit: Optional[int],
                   counts: Counter, tag_source: bool) -> Iterator[ObjectGraph]:
    """Lee los .ser uno tras otro numerando las instancias de corrido; counts: instancias por archivo.
    tag_source: anotar en cada grafo de qué .ser salió (al leer una carpeta)."""
    index = 0
    for path in files:
        remaining = None if limit is None else limit - index
        if remaining is not None and remaining <= 0:
            return
        name = os.path.basename(path)
        counts[name] += 0                             # que figuren también los .ser sin instancias
        for graph in reader.read(path, remaining):
            index += 1
            counts[name] += 1
            if tag_source:
                graph.source, graph.source_index, graph.index = name, graph.index, index
            yield graph


def main():
    parser = argparse.ArgumentParser(description=__doc__.split("\n")[0],
                                     formatter_class=argparse.RawDescriptionHelpFormatter)
    parser.add_argument("ser", help="archivo .ser escrito por BEAPI, o la carpeta con los .ser "
                                    "(p.ej. serializedObjects/): se leen todos y se escribe un solo .txt")
    parser.add_argument("-a", "--abstraction", required=True,
                        help="función de abstracción (.txt o .json de abstraction_function_v2.py)")
    parser.add_argument("-cp", "--classpath", help="clases Java del modelo (por defecto bin/ junto al .ser "
                                                   "o junto a la carpeta)")
    parser.add_argument("-o", "--output", help="archivo de salida (por defecto <ser>.txt, o <carpeta>.txt)")
    parser.add_argument("--max", type=int, help="escribir solo las primeras N instancias (en total)")
    parser.add_argument("--java-home", help="JDK a usar (por defecto JAVA_HOME o el del PATH)")
    buml = parser.add_argument_group("salida B-UML (proyecto del editor web con diagramas de objetos)")
    buml.add_argument("--buml", metavar="PROYECTO.json",
                      help="proyecto del editor web con el modelo de clases; escribe una copia con un diagrama "
                           "de objetos por instancia")
    buml.add_argument("--buml-output", metavar="ARCHIVO",
                      help="proyecto de salida (por defecto <ser>_buml.json)")
    buml.add_argument("--buml-instances", metavar="LISTA",
                      help="instancias a incluir, p.ej. 1,3,5-8 (por defecto todas las leídas)")
    buml.add_argument("--buml-split", action="store_true",
                      help="un proyecto por instancia: <salida>_<n>.json")
    buml.add_argument("--no-txt", action="store_true", help="no escribir el .txt (solo con --buml)")
    buml.add_argument("--conformance", action="store_true",
                      help="evaluar con B-OCL los invariantes del modelo sobre cada diagrama de objetos; el informe "
                           "va a <salida B-UML>_conformance.txt (necesita --buml y el python de BESSER)")
    buml.add_argument("--conformance-groups", type=int, default=10, metavar="N",
                      help="grupos de objetos que violan cada invariante que se muestran en el informe "
                           "(por defecto 10; 0 = todos)")
    args = parser.parse_args()
    if args.conformance and not args.buml:
        raise SystemExit("--conformance necesita --buml PROYECTO.json (los invariantes están en su diagrama de clases)")

    from_folder = os.path.isdir(args.ser)
    files = ser_files(args.ser)
    # .ser suelto: bin/ en su carpeta; carpeta de .ser: bin/ junto a ella (ambos casos: el padre de args.ser)
    classpath = args.classpath or os.path.join(os.path.dirname(os.path.abspath(args.ser.rstrip(os.sep))), "bin")
    if not args.classpath and not os.path.isdir(classpath):
        raise SystemExit(f"no existe {classpath}: indique con -cp dónde están los .class del modelo")
    if (args.buml_output or args.buml_instances or args.buml_split) and not args.buml:
        raise SystemExit("--buml-output, --buml-instances y --buml-split necesitan --buml PROYECTO.json")
    if args.no_txt and not args.buml:
        raise SystemExit("--no-txt solo tiene sentido con --buml")
    base = args.ser.rstrip(os.sep) if from_folder else os.path.splitext(args.ser)[0]

    writers = []
    if not args.no_txt:
        writers.append(TextWriter(args.output or base + ".txt"))
    if args.buml:
        writers.append(BumlProjectWriter(args.buml, args.buml_output or base + "_buml.json",
                                         parse_selection(args.buml_instances), args.buml_split))

    abstraction = load_abstraction(args.abstraction)
    # antes de leer el .ser: si faltan BESSER o B-OCL, que falle enseguida
    checker = ConformanceChecker(TextFormatter(abstraction)) if args.conformance else None
    reader = JavaSerReader(abstraction, classpath, args.java_home)
    count = 0
    per_file = Counter()
    source = os.path.basename(args.ser.rstrip(os.sep))
    if from_folder:
        source += "/ (" + ", ".join(os.path.basename(f) for f in files) + ")"
    try:
        for writer in writers:
            writer.open(abstraction, source)
        for graph in read_ser_files(reader, files, args.max, per_file, from_folder):
            count += 1
            for writer in writers:
                writer.write(graph)
    finally:
        for writer in writers:
            writer.close()

    print(f"{count} instancias leídas de {args.ser}", file=sys.stderr)
    if from_folder:
        for name, n in per_file.items():
            print(f"  {name}: {n}", file=sys.stderr)
    for writer in writers:
        if isinstance(writer, TextWriter):
            print(f"  texto -> {writer.path}", file=sys.stderr)
        elif writer.outputs:
            target = writer.outputs[0] if len(writer.outputs) == 1 else f"{len(writer.outputs)} archivos"
            print(f"  proyecto B-UML con {len(writer.diagrams)} diagramas de objetos -> {target}", file=sys.stderr)

    if checker is not None:
        buml_writer = next(w for w in writers if isinstance(w, BumlProjectWriter))
        if not buml_writer.diagrams:
            raise SystemExit("--conformance: no hay diagramas de objetos para evaluar")
        report = os.path.splitext(buml_writer.output_path)[0] + "_conformance.txt"
        items = [(i, buml_writer.graphs[i], d) for i, d in buml_writer.diagrams]
        print(f"  evaluando los invariantes OCL en {len(items)} instancias...", file=sys.stderr)
        result = checker.check(buml_writer.class_diagram, items, report, args.buml, args.conformance_groups)
        print(f"  conformidad -> {report}", file=sys.stderr)
        for line in result["summary"]:
            print(f"    {line}", file=sys.stderr)


if __name__ == "__main__":
    main()
