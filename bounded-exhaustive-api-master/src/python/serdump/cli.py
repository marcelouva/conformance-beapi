"""Línea de comandos de python -m serdump (la ayuda completa está en el docstring de serdump/__main__.py).

    main(argv)
     ├─ parse_options(argv) -> Options      argumentos, validaciones y valores por defecto
     └─ run(options)
         ├─ load_abstraction                 función de abstracción
         ├─ ConformanceChecker               (--conformance) importa BESSER: si falta, falla antes de leer
         ├─ build_writers                    .txt y/o proyecto B-UML
         ├─ dump                             lee los .ser una vez y entrega cada instancia a cada writer
         ├─ print_summary                    resumen por stderr
         └─ run_conformance                  (--conformance) evalúa los invariantes y escribe el informe
"""
import argparse
import os
import re
import sys
from contextlib import closing
from dataclasses import dataclass, replace
from typing import Iterable, List, Optional

from .abstraction import Abstraction, load_abstraction
from .buml_output import BumlProjectWriter
from .errors import SerDumpError
from .graph import ObjectGraph
from .java_reader import JavaSerReader
from .text_output import TextFormatter, TextWriter
from .writer import ObjectGraphWriter

DESCRIPTION = "Lee los objetos serializados por BEAPI (.ser) y los escribe en forma legible."


@dataclass(frozen=True)
class Options:
    """Qué hacer, ya validado y con los valores por defecto resueltos."""
    ser: str                                # argumento tal como se dio (archivo .ser o carpeta)
    ser_files: List[str]                    # los .ser a leer, en orden
    from_folder: bool
    abstraction: str
    classpath: str
    java_home: Optional[str]
    max_instances: Optional[int]
    text_output: Optional[str]              # None = --no-txt
    buml_project: Optional[str]             # None = sin salida B-UML
    buml_output: str
    buml_instances: Optional[List[int]]     # None = todas
    buml_split: bool
    conformance: bool
    conformance_groups: int


def main(argv: Optional[List[str]] = None) -> int:
    try:
        run(parse_options(argv))
        return 0
    except SerDumpError as e:
        print(f"error: {e}", file=sys.stderr)
        return 1


def run(options: Options):
    abstraction = load_abstraction(options.abstraction)
    if options.from_folder:
        options = replace(options, ser_files=model_class_files(options.ser_files, abstraction))
    checker = None
    if options.conformance:
        from .conformance import ConformanceChecker      # sólo con --conformance se necesita BESSER
        checker = ConformanceChecker(TextFormatter(abstraction))
    text, buml = build_writers(options)
    writers = [w for w in (text, buml) if w is not None]
    with JavaSerReader(abstraction, options.classpath, options.java_home) as reader, \
            closing(reader.read_all(options.ser_files, options.max_instances, options.from_folder)) as graphs:
        count = dump(graphs, writers, abstraction, describe_source(options))
    print_summary(options, count, reader.counts, writers)
    if checker is not None:
        run_conformance(checker, buml, options)


# =============================================================================== opciones
def parse_options(argv: Optional[List[str]] = None) -> Options:
    args = _parser().parse_args(argv)
    if args.conformance and not args.buml:
        raise SerDumpError("--conformance necesita --buml PROYECTO.json (los invariantes están en su diagrama de clases)")
    from_folder = os.path.isdir(args.ser)
    files = ser_files(args.ser)
    # .ser suelto: bin/ en su carpeta; carpeta de .ser: bin/ junto a ella (ambos casos: el padre de args.ser)
    classpath = args.classpath or os.path.join(os.path.dirname(os.path.abspath(args.ser.rstrip(os.sep))), "bin")
    if not args.classpath and not os.path.isdir(classpath):
        raise SerDumpError(f"no existe {classpath}: indique con -cp dónde están los .class del modelo")
    if (args.buml_output or args.buml_instances or args.buml_split) and not args.buml:
        raise SerDumpError("--buml-output, --buml-instances y --buml-split necesitan --buml PROYECTO.json")
    if args.no_txt and not args.buml:
        raise SerDumpError("--no-txt solo tiene sentido con --buml")
    base = args.ser.rstrip(os.sep) if from_folder else os.path.splitext(args.ser)[0]
    return Options(
        ser=args.ser, ser_files=files, from_folder=from_folder,
        abstraction=args.abstraction, classpath=classpath, java_home=args.java_home, max_instances=args.max,
        text_output=None if args.no_txt else (args.output or base + ".txt"),
        buml_project=args.buml, buml_output=args.buml_output or base + "_buml.json",
        buml_instances=parse_selection(args.buml_instances), buml_split=args.buml_split,
        conformance=args.conformance, conformance_groups=args.conformance_groups)


def _parser() -> argparse.ArgumentParser:
    parser = argparse.ArgumentParser(description=DESCRIPTION, formatter_class=argparse.RawDescriptionHelpFormatter)
    parser.add_argument("ser", help="archivo .ser escrito por BEAPI, o la carpeta con los .ser "
                                    "(p.ej. serializedObjects/): se leen todos y se escribe un solo .txt")
    parser.add_argument("-a", "--abstraction", required=True,
                        help="función de abstracción (.json generado con python -m abstraction)")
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
    return parser


def ser_files(path: str) -> List[str]:
    """El .ser indicado o, si es una carpeta, todos sus .ser en orden alfabético (numeración reproducible)."""
    if not os.path.isdir(path):
        return [path]
    files = sorted(os.path.join(path, name) for name in os.listdir(path) if name.endswith(".ser"))
    if not files:
        raise SerDumpError(f"no hay archivos .ser en {path}")
    return files


def model_class_files(files: List[str], abstraction: Abstraction) -> List[str]:
    """De una carpeta de BEAPI, sólo los <Clase>.ser de clases de la función de abstracción.

    BEAPI escribe un .ser por cada clase de prueba, y algunas se agregan sólo para construir valores
    (enumeraciones como Genre, java.time.LocalDate): sus objetos raíz son valores, no instancias del
    modelo, y se omiten."""
    kept, skipped = [], []
    for path in files:
        name = os.path.splitext(os.path.basename(path))[0].rsplit(".", 1)[-1]
        (kept if name in abstraction.classes else skipped).append(os.path.basename(path))
    if skipped:
        print(f"se omiten {', '.join(skipped)}: no son clases de la función de abstracción", file=sys.stderr)
    if not kept:
        raise SerDumpError("ningún .ser corresponde a una clase de la función de abstracción")
    return [p for p in files if os.path.basename(p) not in skipped]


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
            raise SerDumpError(f"--buml-instances: '{part}' no es un número ni un rango (p.ej. 1,3,5-8)")
    return sorted(set(numbers))


# ================================================================================= ejecución
def build_writers(options: Options):
    """(TextWriter o None, BumlProjectWriter o None) según las opciones."""
    text = TextWriter(options.text_output) if options.text_output else None
    buml = None
    if options.buml_project:
        buml = BumlProjectWriter(options.buml_project, options.buml_output, options.buml_instances,
                                 options.buml_split)
    return text, buml


def describe_source(options: Options) -> str:
    """De dónde se leen los objetos, para el encabezado del .txt: 'x.ser' o 'carpeta/ (a.ser, b.ser)'."""
    source = os.path.basename(options.ser.rstrip(os.sep))
    if options.from_folder:
        source += "/ (" + ", ".join(os.path.basename(f) for f in options.ser_files) + ")"
    return source


def dump(graphs: Iterable[ObjectGraph], writers: List[ObjectGraphWriter], abstraction: Abstraction,
         source: str) -> int:
    """Entrega cada instancia a todos los writers (el .ser se lee una sola vez). Los writers se cierran
    siempre, aun si hay un error: el .txt queda con lo leído hasta ese momento. Devuelve cuántas instancias."""
    count = 0
    try:
        for writer in writers:
            writer.open(abstraction, source)
        for graph in graphs:
            count += 1
            for writer in writers:
                writer.write(graph)
    finally:
        for writer in writers:
            writer.close()
    return count


def print_summary(options: Options, count: int, per_file, writers: List[ObjectGraphWriter]):
    print(f"{count} instancias leídas de {options.ser}", file=sys.stderr)
    if options.from_folder:
        for name, n in per_file.items():
            print(f"  {name}: {n}", file=sys.stderr)
    for writer in writers:
        for line in writer.summary():
            print(f"  {line}", file=sys.stderr)


def run_conformance(checker, buml: BumlProjectWriter, options: Options):
    from .conformance import ConformanceReport
    instances = buml.instances()
    if not instances:
        raise SerDumpError("--conformance: no hay diagramas de objetos para evaluar")
    report_path = os.path.splitext(buml.output_path)[0] + "_conformance.txt"
    import besser                                         # ya importado por ConformanceChecker
    print(f"  BESSER: {os.path.dirname(os.path.dirname(os.path.abspath(besser.__file__)))}", file=sys.stderr)
    print(f"  evaluando los invariantes OCL en {len(instances)} instancias...", file=sys.stderr)
    result = checker.check(buml.class_diagram, instances)
    report = ConformanceReport(result, options.buml_project, options.conformance_groups)
    report.write(report_path)
    print(f"  conformidad -> {report_path}", file=sys.stderr)
    for line in report.summary_lines():
        print(f"    {line}", file=sys.stderr)
