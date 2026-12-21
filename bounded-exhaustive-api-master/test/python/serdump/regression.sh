#!/usr/bin/env bash
#
# regression.sh: corre ser_dump.py con varias combinaciones de opciones y deja las salidas en OUTDIR.
# Sirve como "golden master": correrlo antes y después de un cambio y comparar con compare_outputs.py.
#
# Uso (desde la raíz del repo):
#   test/python/serdump/regression.sh OUTDIR
#   python3 test/python/serdump/compare_outputs.py OUTDIR_ANTES OUTDIR_DESPUES
#
# Entorno:
#   JAVA8_HOME     JDK 8   (/Library/Java/JavaVirtualMachines/temurin-8.jdk/Contents/Home)
#   BESSER_HOME    repositorio BESSER (~/Documents/investigacion/BESSER); si no hay venv, se omite --conformance
#   NB_BIN         clases compiladas de caseStudies/nuevo_booking/src; si no está, se compilan en OUTDIR/nb_bin

set -uo pipefail

OUT="${1:?uso: $0 OUTDIR}"
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/../../.." && pwd)"
JAVA8_HOME="${JAVA8_HOME:-/Library/Java/JavaVirtualMachines/temurin-8.jdk/Contents/Home}"
export BESSER_HOME="${BESSER_HOME:-$HOME/Documents/investigacion/BESSER}"
BESSER_PYTHON="$BESSER_HOME/venv/bin/python"
mkdir -p "$OUT"
OUT="$(cd "$OUT" && pwd)"
cd "$ROOT"

GEN=caseStudies/genealogy
NB=caseStudies/nuevo_booking
if [ -z "${NB_BIN:-}" ]; then
  NB_BIN="$OUT/nb_bin"
  mkdir -p "$NB_BIN"
  "$JAVA8_HOME/bin/javac" -encoding UTF-8 -nowarn -d "$NB_BIN" "$NB"/src/*.java
fi

# run NOMBRE PYTHON ARGS...: salidas en OUT/NOMBRE/, stderr en OUT/NOMBRE/stderr.txt, código en OUT/NOMBRE/exit.txt
run() {
  local name="$1" python="$2"
  shift 2
  mkdir -p "$OUT/$name"
  PYTHONPATH="$ROOT/src/python" "$python" -m serdump "$@" 2> "$OUT/$name/stderr.txt"
  echo $? > "$OUT/$name/exit.txt"
  echo "  $name: exit $(cat "$OUT/$name/exit.txt")"
}

# 1. carpeta + B-UML + conformidad (lo que hace run-case.sh)
if [ -x "$BESSER_PYTHON" ]; then
  run gen_conformance "$BESSER_PYTHON" "$GEN/serializedObjects" -a "$GEN/genealogy.abstraction.json" -cp "$GEN/bin" \
      --java-home "$JAVA8_HOME" --buml "$GEN/genealogy.json" --conformance \
      -o "$OUT/gen_conformance/out.txt" --buml-output "$OUT/gen_conformance/out_buml.json"
else
  echo "  gen_conformance: omitido (no existe $BESSER_PYTHON)"
fi

# 2. archivo suelto, abstracción .json, selección de instancias
run nb_buml python3 "$NB/booking_obj.ser" -a "$NB/nuevo_booking.abstraction.json" -cp "$NB_BIN" \
    --java-home "$JAVA8_HOME" --buml "$NB/nuevo_booking.json" --buml-instances 1-40 \
    -o "$OUT/nb_buml/out.txt" --buml-output "$OUT/nb_buml/out_buml.json"

# 3. abstracción .txt, --max
run nb_max python3 "$NB/booking_obj.ser" -a "$NB/nuevo_booking.abstraction.json" -cp "$NB_BIN" \
    --java-home "$JAVA8_HOME" --max 7 -o "$OUT/nb_max/out.txt"

# 4. carpeta, --max que corta a mitad de un archivo, --buml-split, --no-txt
run gen_split python3 "$GEN/serializedObjects" -a "$GEN/genealogy.abstraction.json" -cp "$GEN/bin" \
    --java-home "$JAVA8_HOME" --buml "$GEN/genealogy.json" --buml-split --buml-instances 72-75 --max 80 --no-txt \
    --buml-output "$OUT/gen_split/out_buml.json"

# 5. errores de uso: deben terminar con código != 0
run err_conformance python3 "$NB/booking_obj.ser" -a "$NB/nuevo_booking.abstraction.json" -cp "$NB_BIN" --conformance
run err_selection python3 "$NB/booking_obj.ser" -a "$NB/nuevo_booking.abstraction.json" -cp "$NB_BIN" \
    --buml "$NB/nuevo_booking.json" --buml-instances 1,x -o "$OUT/err_selection/out.txt"
run err_classpath python3 "$NB/booking_obj.ser" -a "$NB/nuevo_booking.abstraction.json" -cp "$OUT/no_existe" \
    --java-home "$JAVA8_HOME" -o "$OUT/err_classpath/out.txt"
