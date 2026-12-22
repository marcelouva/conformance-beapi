"""Lectura de los .ser de BEAPI en la JVM.

Python no puede deserializar objetos Java: lo hace el ayudante SerDump.java (en esta carpeta), que
JavaSerReader compila una vez, ejecuta con el classpath del modelo y cuya salida (una línea JSON por
objeto raíz) convierte en ObjectGraph."""
import datetime
import json
import os
import shutil
import subprocess
import sys
import tempfile
from collections import Counter
from typing import Iterator, List, Optional

from .abstraction import Abstraction
from .errors import SerDumpError
from .graph import EnumValue, ObjectGraph, ObjectInstance, OpaqueValue, ReadError

HELPER_SOURCE = os.path.join(os.path.dirname(os.path.abspath(__file__)), "SerDump.java")


class JavaSerReader:
    """Lee archivos .ser llamando por reflection a los getters de la función de abstracción.

        with JavaSerReader(abstraction, classpath, java_home) as reader:
            for graph in reader.read_all(files, limit):
                ...
            reader.counts       # instancias leídas por archivo

    El ayudante Java se compila en el primer archivo y se reusa para los demás; close() borra el
    directorio temporal."""

    def __init__(self, abstraction: Abstraction, classpath: str, java_home: Optional[str] = None):
        self.abstraction = abstraction
        self.classpath = classpath
        self.java = find_jdk_tool("java", java_home)
        self.javac = find_jdk_tool("javac", java_home)
        self.counts = Counter()                 # nombre del .ser -> instancias leídas
        self._tmp = None                        # directorio con SerDump.class y spec.tsv

    def __enter__(self):
        return self

    def __exit__(self, *exc):
        self.close()

    def close(self):
        if self._tmp is not None:
            self._tmp.cleanup()
            self._tmp = None

    # ------------------------------------------------------------------------------ lectura
    def read_all(self, files: List[str], limit: Optional[int] = None,
                 tag_source: bool = False) -> Iterator[ObjectGraph]:
        """Lee los .ser uno tras otro como un solo flujo, numerando las instancias de corrido.

        limit: máximo de instancias en total (None = todas).
        tag_source: anotar en cada grafo de qué .ser salió y su posición en él (al leer una carpeta)."""
        self.counts = Counter()
        index = 0
        for path in files:
            remaining = None if limit is None else limit - index
            if remaining is not None and remaining <= 0:
                return
            name = os.path.basename(path)
            self.counts[name] += 0                       # que figuren también los .ser sin instancias
            for graph in self.read(path, remaining):
                index += 1
                self.counts[name] += 1
                if tag_source:
                    graph.source, graph.source_index, graph.index = name, graph.index, index
                yield graph

    def read(self, ser_path: str, limit: Optional[int] = None) -> Iterator[ObjectGraph]:
        """Las instancias de un .ser, en orden (index desde 1). Corta la JVM al llegar a limit."""
        workdir = self._prepare()
        with tempfile.TemporaryFile("w+", encoding="utf-8") as errors:
            process = subprocess.Popen(
                [self.java, "-cp", workdir + os.pathsep + self.classpath, "SerDump",
                 os.path.join(workdir, "spec.tsv"), ser_path],
                stdout=subprocess.PIPE, stderr=errors, text=True, encoding="utf-8")
            count = 0
            killed = False                               # la cortamos nosotros (límite o lector cerrado)
            try:
                for line in process.stdout:
                    yield graph_from_json(json.loads(line))
                    count += 1
                    if limit is not None and count >= limit:
                        break
            finally:
                if process.poll() is None:
                    process.kill()                       # la JVM sigue leyendo: no hace falta el resto
                    killed = True
                process.wait()
            errors.seek(0)
            messages = errors.read().strip()
        if process.returncode != 0 and not killed:
            # incluye una JVM que mató otro proceso (p.ej. el OOM killer): la lectura quedó incompleta
            raise SerDumpError(f"error al leer {ser_path} en la JVM (código {process.returncode}):\n{messages}")
        if messages and process.returncode == 0:
            print(messages, file=sys.stderr)             # avisos del ayudante (clases desconocidas)

    # ----------------------------------------------------------------------- preparación
    def _prepare(self) -> str:
        """Directorio con el ayudante compilado y spec.tsv; se crea la primera vez."""
        if self._tmp is None:
            self._tmp = tempfile.TemporaryDirectory(prefix="ser_dump_")
            compile_helper(self.javac, self._tmp.name)
            with open(os.path.join(self._tmp.name, "spec.tsv"), "w", encoding="utf-8") as f:
                f.write("\n".join(spec_lines(self.abstraction)) + "\n")
        return self._tmp.name


def find_jdk_tool(name: str, java_home: Optional[str]) -> str:
    """Ruta de java o javac: de java_home, de $JAVA_HOME o del PATH."""
    home = java_home or os.environ.get("JAVA_HOME")
    path = os.path.join(home, "bin", name) if home else shutil.which(name)
    if not path or not os.path.exists(path):
        raise SerDumpError(f"no se encuentra {name}: instale un JDK o indique --java-home")
    return path


def compile_helper(javac: str, workdir: str):
    """Compila SerDump.java en workdir. Con --release 8 corre también en una JVM 8; javac 8 no conoce
    esa opción, así que si falla se reintenta sin ella."""
    for extra in (["--release", "8"], []):
        result = subprocess.run([javac, *extra, "-encoding", "UTF-8", "-d", workdir, HELPER_SOURCE],
                                capture_output=True, text=True)
        if result.returncode == 0:
            return
    raise SerDumpError(f"no se pudo compilar el ayudante Java:\n{result.stderr}")


def spec_lines(abstraction: Abstraction) -> List[str]:
    """La función de abstracción reducida a lo que necesita SerDump.java (ver su comentario)."""
    lines = []
    for cls in abstraction.classes.values():
        lines.append(f"C\t{cls.name}")
        lines += [f"A\t{cls.name}\t{a.name}\t{a.getter}" for a in cls.attributes]
        lines += [f"L\t{cls.name}\t{e.role}\t{e.getter}" for e in cls.associations]
    return lines


# ------------------------------------------------------------------ JSON del ayudante -> grafo
def graph_from_json(data: dict) -> ObjectGraph:
    objects = {}
    for o in data["objects"]:
        objects[o["id"]] = ObjectInstance(
            o["id"], o["class"], o["spec"],
            {name: decode_value(v) for name, v in o["attributes"].items()},
            {role: (ReadError(v["error"]) if isinstance(v, dict) else list(v)) for role, v in o["links"].items()})
    return ObjectGraph(data["index"], data["root"], objects)


_TEMPORAL = {"LocalDate": datetime.date.fromisoformat, "LocalDateTime": datetime.datetime.fromisoformat,
             "LocalTime": datetime.time.fromisoformat}


def decode_value(v):
    """Valor de atributo tal como lo codifica SerDump.value() -> valor Python."""
    if not isinstance(v, dict):
        return v                                   # None, bool, int, float, str
    if "enum" in v:
        return EnumValue(v["enum"], v["literal"])
    if "error" in v:
        return ReadError(v["error"])
    if "special" in v:                             # NaN e infinitos: JSON no los admite
        return float(v["special"].replace("Infinity", "inf"))
    if "temporal" in v:
        parse = _TEMPORAL.get(v["temporal"])
        try:
            return parse(v["text"]) if parse else OpaqueValue("java.time." + v["temporal"], v["text"])
        except ValueError:
            return OpaqueValue("java.time." + v["temporal"], v["text"])
    return OpaqueValue(v.get("other", "?"), v.get("text", ""))
