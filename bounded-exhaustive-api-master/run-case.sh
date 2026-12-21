#!/usr/bin/env bash
#
# run-case.sh: proceso completo de un caso de estudio, de las clases Java al informe de conformidad.
#
# Uso (desde cualquier carpeta):
#   ./run-case.sh CASO [opciones]
#
#   CASO   nombre de una carpeta de caseStudies/ (p. ej. genealogy) o la ruta a la carpeta del caso.
#
# El caso debe tener:
#   CASO/<modelo>.json            proyecto B-UML exportado de BESSER (diagrama de clases + invariantes OCL)
#   CASO/src/*.java               clases Java que implementan el modelo (paquete por defecto)
#   CASO/config/builders.txt      métodos builder de BEAPI (uno por línea; '#' comenta)
#   CASO/config/literals.txt      literales de BEAPI
#   CASO/config/scope3.properties scope del canonicalizador
#   CASO/config/testclasses.txt   (opcional) clases de prueba de BEAPI, una por línea ('#' comenta).
#                                 Si no está, se usan todas las clases de src/.
# Los archivos de config/ se escriben a mano para cada caso: el script solo los lee.
#
# Pasos:
#   1. Agrega "implements java.io.Serializable" a las clases de src/ que lo necesitan.
#   2. Compila src/ con Java 8 en CASO/bin (y genera el jar de BEAPI si no existe).
#   3. Genera la función de abstracción CASO/<modelo>.abstraction.json a partir del modelo B-UML,
#      salvo que ya exista y sea más nueva que el modelo (-a fuerza regenerarla). Si el código Java
#      no tiene el getter de algún atributo o rol del modelo, ser_dump lo marca como !error(...).
#   4. Ejecuta BEAPI: deja un <Clase>.ser por clase en CASO/serializedObjects/.
#   5. Ejecuta ser_dump.py: CASO/serializedObjects.txt (objetos),
#      CASO/serializedObjects_buml.json (diagramas de objetos) y
#      CASO/serializedObjects_buml_conformance.txt (conformidad OCL).
#
# Opciones:
#   -m ARCHIVO  modelo B-UML (.json). Por defecto, el único .json del caso que no sea una salida
#               (*_buml.json, *.abstraction.json).
#   -c CLASE    clase de prueba adicional (se repite), p. ej. -c java.time.LocalDate
#   -i N        --max-BE-iterations (defecto 9)
#   -s N        --BEmaxsize (defecto 27)
#   -t SEG      --timelimit en segundos (defecto 3600)
#   -x MEM      heap de la JVM de BEAPI (defecto 4g)
#   -n LISTA    instancias que pasan a B-UML y a la conformidad, p. ej. 1-50 (defecto: todas)
#   -a          regenerar la función de abstracción aunque esté al día
#   -k          no ejecutar BEAPI: reusar el CASO/serializedObjects/ existente (pasos 1-3 y 5)
#   -j          regenerar el jar de BEAPI aunque exista (./gradlew singleJar --offline)
#   -h          esta ayuda
#
# Entorno (valores por defecto entre paréntesis):
#   JAVA8_HOME     JDK 8   (/Library/Java/JavaVirtualMachines/temurin-8.jdk/Contents/Home)
#   BESSER_HOME    repositorio BESSER   (~/Documents/investigacion/BESSER)
#   BESSER_PYTHON  python del venv de BESSER, >= 3.11   ($BESSER_HOME/venv/bin/python)
#
# Ejemplos:
#   ./run-case.sh genealogy
#   ./run-case.sh nuevo_booking -c java.time.LocalDate -t 600 -n 1-50
#   ./run-case.sh genealogy -k          # rehacer objetos y conformidad sin volver a correr BEAPI

set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
BEAPI_JAR="build/libs/randoop-all-3.0.6.jar"

JAVA8_HOME="${JAVA8_HOME:-/Library/Java/JavaVirtualMachines/temurin-8.jdk/Contents/Home}"
BESSER_HOME="${BESSER_HOME:-$HOME/Documents/investigacion/BESSER}"
BESSER_PYTHON="${BESSER_PYTHON:-$BESSER_HOME/venv/bin/python}"

MODEL=""
EXTRA_CLASSES=()
ITERATIONS=9
MAX_SIZE=27
TIME_LIMIT=3600
MEMORY=4g
INSTANCES=""
RUN_BEAPI=1
REBUILD_JAR=0
REBUILD_ABSTRACTION=0

usage() { sed -n '2,/^$/p' "$0" | sed 's/^# \{0,1\}//'; }
die()   { echo "ERROR: $*" >&2; exit 1; }
step()  { echo; echo "==> $*"; }

# ------------------------------------------------------------------------------------- argumentos
[ $# -ge 1 ] || { usage; exit 1; }
case "$1" in -h|--help) usage; exit 0 ;; esac
CASE_ARG="$1"; shift

while getopts "m:c:i:s:t:x:n:akjh" opt; do
  case $opt in
    m) MODEL="$OPTARG" ;;
    c) EXTRA_CLASSES+=("$OPTARG") ;;
    i) ITERATIONS="$OPTARG" ;;
    s) MAX_SIZE="$OPTARG" ;;
    t) TIME_LIMIT="$OPTARG" ;;
    x) MEMORY="$OPTARG" ;;
    n) INSTANCES="$OPTARG" ;;
    a) REBUILD_ABSTRACTION=1 ;;
    k) RUN_BEAPI=0 ;;
    j) REBUILD_JAR=1 ;;
    h) usage; exit 0 ;;
    *) usage; exit 1 ;;
  esac
done

# Rutas del caso: absolutas, porque después se trabaja desde la raíz del repo.
if [ -d "$CASE_ARG" ]; then
  CASO="$(cd "$CASE_ARG" && pwd)"
elif [ -d "$ROOT/caseStudies/$CASE_ARG" ]; then
  CASO="$ROOT/caseStudies/$CASE_ARG"
else
  die "no existe el caso de estudio: $CASE_ARG"
fi
[ -z "$MODEL" ] || MODEL="$(cd "$(dirname "$MODEL")" && pwd)/$(basename "$MODEL")"
cd "$ROOT"

SRC="$CASO/src"
BIN="$CASO/bin"
CONFIG="$CASO/config"
SER_DIR="$CASO/serializedObjects"

# ------------------------------------------------------------------------------------- validación
find_model() {
  local candidates=()
  local f
  for f in "$CASO"/*.json; do
    [ -e "$f" ] || continue
    case "$f" in *_buml.json|*.abstraction.json) continue ;; esac
    candidates+=("$f")
  done
  [ ${#candidates[@]} -eq 1 ] || \
    die "no se pudo elegir el modelo B-UML en $CASO (candidatos: ${candidates[*]:-ninguno}); indíquelo con -m"
  echo "${candidates[0]}"
}

check_inputs() {
  [ -n "$MODEL" ] || MODEL="$(find_model)"
  [ -f "$MODEL" ] || die "no existe el modelo B-UML: $MODEL"
  ls "$SRC"/*.java >/dev/null 2>&1 || die "no hay clases Java en $SRC"
  local f
  for f in builders.txt literals.txt scope3.properties; do
    [ -f "$CONFIG/$f" ] || die "falta $CONFIG/$f"
  done
  [ -x "$JAVA8_HOME/bin/javac" ] || die "no hay un JDK 8 en $JAVA8_HOME (defina JAVA8_HOME)"
  [ -x "$BESSER_PYTHON" ] || die "no existe el python de BESSER: $BESSER_PYTHON (defina BESSER_HOME o BESSER_PYTHON)"
}

# ------------------------------------------------------------------------- paso 1: Serializable
# Agrega "implements java.io.Serializable" a cada clase de src/ que no extiende otra clase del caso
# (las subclases lo heredan) y que no lo declara ya. Los enum ya son serializables y las
# interfaces no se tocan. Imprime los archivos modificados.
make_serializable() {
  python3 - "$SRC" <<'PY'
import glob, os, re, sys

src = sys.argv[1]
files = sorted(glob.glob(os.path.join(src, "*.java")))
local_types = {os.path.splitext(os.path.basename(f))[0] for f in files}

def strip_generics(text):
    while True:
        new = re.sub(r"<[^<>]*>", "", text)
        if new == text:
            return text
        text = new

for path in files:
    name = os.path.splitext(os.path.basename(path))[0]
    with open(path, encoding="utf-8") as f:
        code = f.read()
    decl = re.search(r"\bclass\s+" + re.escape(name) + r"\b([^{]*)\{", code)
    if decl is None:                       # enum, interface, record...: no se toca
        continue
    header = strip_generics(decl.group(1))
    if re.search(r"\bSerializable\b", header):
        continue
    parent = re.search(r"\bextends\s+([\w.]+)", header)
    if parent and parent.group(1).split(".")[-1] in local_types:
        continue                           # lo hereda de su superclase del caso
    if re.search(r"\bimplements\b", header):
        new_header = re.sub(r"\bimplements\s+", "implements java.io.Serializable, ", decl.group(1), count=1)
    else:
        new_header = decl.group(1).rstrip() + " implements java.io.Serializable "
    code = code[:decl.start(1)] + new_header + code[decl.end(1):]
    with open(path, "w", encoding="utf-8") as f:
        f.write(code)
    print("  Serializable agregado: " + os.path.basename(path))
PY
}

# ---------------------------------------------------------------------------- paso 2: compilar
build_beapi_jar() {
  if [ "$REBUILD_JAR" -eq 1 ] || [ ! -f "$BEAPI_JAR" ]; then
    echo "  generando $BEAPI_JAR (./gradlew singleJar --offline)"
    ./gradlew singleJar --offline
  else
    echo "  usando $BEAPI_JAR existente (-j para regenerarlo)"
  fi
}

compile_case() {
  rm -rf "$BIN"
  mkdir -p "$BIN"
  javac -encoding UTF-8 -nowarn -d "$BIN" "$SRC"/*.java
  echo "  clases compiladas en $BIN"
}

# ------------------------------------------------------------- paso 3: función de abstracción
make_abstraction() {
  ABSTRACTION="${MODEL%.json}.abstraction.json"
  # -nt: el modelo es más nuevo (p. ej. se volvió a exportar de BESSER)
  if [ -f "$ABSTRACTION" ] && [ "$REBUILD_ABSTRACTION" -eq 0 ] && ! [ "$MODEL" -nt "$ABSTRACTION" ]; then
    echo "  usando $ABSTRACTION (al día con el modelo; -a para regenerarla)"
    return
  fi
  BESSER_HOME="$BESSER_HOME" PYTHONPATH="$PWD/src/python" "$BESSER_PYTHON" -m abstraction "$MODEL" -f "$ABSTRACTION"
}

# ------------------------------------------------------------------------------- paso 4: BEAPI
# Clases de prueba: las de config/testclasses.txt o, si no existe, el tipo público de cada
# src/*.java (mismo nombre que el archivo); en ambos casos, más las -c.
test_class_options() {
  local f
  if [ -f "$CONFIG/testclasses.txt" ]; then
    grep -v "#" "$CONFIG/testclasses.txt" | tr -d ' \t\r' | grep -v '^$' | sed 's/^/--testclass=/' || true
  else
    for f in "$SRC"/*.java; do
      echo "--testclass=$(basename "$f" .java)"
    done
  fi
  for f in ${EXTRA_CLASSES[@]+"${EXTRA_CLASSES[@]}"}; do
    echo "--testclass=$f"
  done
}

run_beapi() {
  local builders log
  # sin comentarios, espacios, \r ni líneas vacías: una alternativa vacía en la regex aceptaría cualquier método
  builders=$(grep -v "#" "$CONFIG/builders.txt" | tr -d ' \t\r' | grep -v '^$' | paste -s -d "|" -)
  [ -n "$builders" ] || die "$CONFIG/builders.txt no tiene ningún método"
  log="$CASO/beapi.log"

  # se vacía la carpeta: ser_dump lee todos sus .ser y no deben quedar los de corridas anteriores
  rm -rf "$SER_DIR"
  local classes=()
  while IFS= read -r line; do classes+=("$line"); done < <(test_class_options)
  [ ${#classes[@]} -gt 0 ] || die "no hay clases de prueba (revise $CONFIG/testclasses.txt)"
  if [ -f "$CONFIG/testclasses.txt" ]; then
    echo "  clases (de config/testclasses.txt): ${classes[*]#--testclass=}"
  else
    echo "  clases (todas las de src/): ${classes[*]#--testclass=}"
  fi
  echo "  log: $log  (límite: ${TIME_LIMIT}s)"

  if ! java "-Xmx$MEMORY" -cp "$BEAPI_JAR:$BIN" \
      randoop.main.Main gentests \
      "${classes[@]}" \
      --ignore-public-fields=false \
      "--builder-methods=$builders" \
      "--literals-file=$CONFIG/literals.txt" \
      "--canonicalizer-cfg=$CONFIG/scope3.properties" \
      "--max-BE-iterations=$ITERATIONS" \
      "--BEmaxsize=$MAX_SIZE" \
      "--timelimit=$TIME_LIMIT" \
      "--serialize-objects=$SER_DIR" \
      "--junit-output-dir=$CASO/junit" \
      > "$log" 2>&1; then
    tail -20 "$log" >&2
    die "BEAPI terminó con error (ver $log)"
  fi
  if grep -q "NotSerializableException" "$log"; then
    die "hay objetos no serializables (ver NotSerializableException en $log)"
  fi
  ls "$SER_DIR"/*.ser >/dev/null 2>&1 || die "BEAPI no generó archivos .ser en $SER_DIR (ver $log)"
}

# ---------------------------------------------------------------------- paso 5: objetos y conformidad
run_ser_dump() {
  [ -d "$SER_DIR" ] || die "no existe $SER_DIR: ejecute sin -k para correr BEAPI"
  local args=("$SER_DIR" -a "$ABSTRACTION" -cp "$BIN" --java-home "$JAVA_HOME" --buml "$MODEL" --conformance)
  [ -z "$INSTANCES" ] || args+=(--buml-instances "$INSTANCES")
  BESSER_HOME="$BESSER_HOME" PYTHONPATH="$PWD/src/python" "$BESSER_PYTHON" -m serdump "${args[@]}"
}

# ------------------------------------------------------------------------------------- principal
check_inputs
export JAVA_HOME="$JAVA8_HOME"
export PATH="$JAVA_HOME/bin:$PATH"

echo "Caso:   $CASO"
echo "Modelo: $MODEL"
echo "Java:   $JAVA_HOME"

step "1/5 Serializable en $SRC"
make_serializable

step "2/5 Compilación (Java 8)"
build_beapi_jar
compile_case

step "3/5 Función de abstracción"
make_abstraction

if [ "$RUN_BEAPI" -eq 1 ]; then
  step "4/5 BEAPI"
  run_beapi
else
  step "4/5 BEAPI: omitido (-k), se usa $SER_DIR"
fi

step "5/5 Objetos y conformidad (ser_dump.py)"
run_ser_dump

echo
echo "Listo. Salidas en $CASO:"
for f in serializedObjects.txt serializedObjects_buml.json serializedObjects_buml_conformance.txt; do
  [ -f "$CASO/$f" ] && echo "  $f"
done
