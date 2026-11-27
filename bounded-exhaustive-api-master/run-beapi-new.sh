#!/bin/bash
#
# run-beapi-new.sh: versión de run-beapi.sh con más opciones.
#
# Cambios respecto de run-beapi.sh:
#   -ipf=true|false  (--ignore-public-fields)  Por defecto: false.
#        Con true, BEAPI descarta TODA operación que no sea método o constructor: los get/set de
#        campos públicos y también las constantes de enum (BookingStatus:confirmed, ...). Sin esas
#        constantes no se pueden construir objetos cuyos constructores reciben enums.
#   -mem=4g  (--memory)  Heap máximo de la JVM (-Xmx). Si no se indica, la JVM usa su valor por
#        defecto (1/4 de la RAM física).
#   -jh=DIR  (--java-home)  JDK a usar (BEAPI necesita Java 8). Si no se indica, usa $JAVA_HOME o,
#        si no está definido, el "java" del PATH.
#   -m=ARCHIVO  ahora también descarta las líneas en blanco y los espacios del archivo de builders.
#        (en run-beapi.sh una línea en blanco agrega "||" a la regex, y una alternativa vacía
#        coincide con cualquier método: todos los métodos pasaban a ser builders).
#   Errores en argumentos obligatorios: ahora terminan el script (antes solo se informaban).
#
# Ejemplo (desde bounded-exhaustive-api-master/):
#   CASO=caseStudies/nuevo_booking
#   bash run-beapi-new.sh -jh=/usr/lib/jvm/java-8-openjdk-amd64 -mem=4g \
#     -cp=$CASO/bin -c=Booking -c=BookingStatus -c=StayStatus -c=Room ... \
#     -l=$CASO/config/literals.txt -b=$CASO/config/scope3.properties -m=$CASO/config/builders.txt \
#     -i=9 -tl=27 -t=3600 -s=$CASO/objects.ser -d=$CASO/junit > $CASO/beapi.log 2>&1
#
# Recordar: BEAPI serializa (-s) SOLO los objetos de la PRIMERA clase -c.

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
BEAPI_LIB="$SCRIPT_DIR/build/libs/randoop-all-3.0.6.jar"

CLASSPATH_ARG=""
JAVA_HOME_ARG=""
MEMORY=""
IGNORE_PUBLIC_FIELDS="false"
OPTS=()        # opciones de BEAPI (randoop gentests)
HAS_CLASS=0
HAS_LITERALS=0
HAS_BOUNDS=0

usage() {
  sed -n '2,27p' "$0" | sed 's/^# \{0,1\}//'
  cat <<'EOF'

Opciones:
  -cp=, --classpath=           classpath de las clases bajo prueba (obligatorio)
  -c=,  --class=               clase bajo prueba (se repite; obligatorio). La primera es la que se serializa
  -l=,  --literals=            archivo de literales (obligatorio)
  -b=,  --bounds=              configuración del canonicalizador / scope (obligatorio)
  -m=,  --methods=             archivo de builders (uno por línea; '#' comenta)
  -s=,  --serialize=           archivo .ser de salida
  -d=,  --output-dir=          directorio de los tests JUnit
  -p=,  --package=             paquete de los tests JUnit
  -a=,  --list-api=            true: listar los métodos y terminar
  -t=,  --time=                límite de tiempo (segundos)
  -io=, --instance-objects-int=
  -i=,  --iterations=          iteraciones BE (largo máximo de las secuencias)
  -tl=, --test-length=         tamaño máximo de los tests
  -sm=, --matching=            filtrado de redundancia: NO | FE | BE | BEALL (defecto) | BEABS
  -ipf=, --ignore-public-fields=  true | false (defecto: false)
  -mem=, --memory=             heap máximo de la JVM, p. ej. 4g
  -jh=, --java-home=           directorio del JDK 8
  -h,   --help                 esta ayuda
EOF
}

for i in "$@"; do
  case $i in
    -cp=*|--classpath=*)            CLASSPATH_ARG="${i#*=}" ;;
    -c=*|--class=*)                 OPTS+=("--testclass=${i#*=}"); HAS_CLASS=1 ;;
    -l=*|--literals=*)              OPTS+=("--literals-file=${i#*=}"); HAS_LITERALS=1 ;;
    -b=*|--bounds=*)                OPTS+=("--canonicalizer-cfg=${i#*=}"); HAS_BOUNDS=1 ;;
    -m=*|--methods=*)
      file_name="${i#*=}"
      if [ ! -f "$file_name" ]; then
        echo "ERROR: no existe el archivo de builders: $file_name" >&2; exit 1
      fi
      # sin comentarios, sin espacios ni \r (fin de línea de Windows) y sin líneas vacías
      strres=$(grep -v "#" "$file_name" | tr -d ' \t\r' | grep -v '^$' | paste -s -d "|" -)
      if [ -z "$strres" ]; then
        echo "ERROR: el archivo de builders no tiene ningún método: $file_name" >&2; exit 1
      fi
      OPTS+=("--builder-methods=${strres}")
      ;;
    -s=*|--serialize=*)             OPTS+=("--serialize-objects=${i#*=}") ;;
    -d=*|--output-dir=*)            OPTS+=("--junit-output-dir=${i#*=}") ;;
    -p=*|--package=*)               OPTS+=("--junit-package-name=${i#*=}") ;;
    -a=*|--list-api=*)              OPTS+=("--only-list-methods=${i#*=}") ;;
    -t=*|--time=*)                  OPTS+=("--timelimit=${i#*=}") ;;
    -io=*|--instance-objects-int=*) OPTS+=("--instance-object-integer=${i#*=}" "--instance-generics-integer=${i#*=}") ;;
    -i=*|--iterations=*)            OPTS+=("--max-BE-iterations=${i#*=}") ;;
    -tl=*|--test-length=*)          OPTS+=("--BEmaxsize=${i#*=}") ;;
    -sm=*|--matching=*)             OPTS+=("--filtering=${i#*=}") ;;
    -ipf=*|--ignore-public-fields=*)
      IGNORE_PUBLIC_FIELDS="${i#*=}"
      if [ "$IGNORE_PUBLIC_FIELDS" != "true" ] && [ "$IGNORE_PUBLIC_FIELDS" != "false" ]; then
        echo "ERROR: -ipf debe ser true o false (se recibió '$IGNORE_PUBLIC_FIELDS')" >&2; exit 1
      fi
      ;;
    -mem=*|--memory=*)              MEMORY="${i#*=}" ;;
    -jh=*|--java-home=*)            JAVA_HOME_ARG="${i#*=}" ;;
    -h|--help)                      usage; exit 0 ;;
    *)
      echo "Opción desconocida: $i" >&2
      echo "Use -h para ver la ayuda." >&2
      exit 1
      ;;
  esac
done

ERRORS=0
[ -z "$CLASSPATH_ARG" ] && { echo "ERROR: falta el argumento obligatorio -cp." >&2; ERRORS=1; }
[ $HAS_CLASS -eq 0 ]    && { echo "ERROR: falta el argumento obligatorio -c." >&2; ERRORS=1; }
[ $HAS_LITERALS -eq 0 ] && { echo "ERROR: falta el argumento obligatorio -l." >&2; ERRORS=1; }
[ $HAS_BOUNDS -eq 0 ]   && { echo "ERROR: falta el argumento obligatorio -b." >&2; ERRORS=1; }
[ ! -f "$BEAPI_LIB" ]   && { echo "ERROR: no se encuentra $BEAPI_LIB (compilar BEAPI primero)." >&2; ERRORS=1; }
[ $ERRORS -ne 0 ] && exit 1

# JDK: -jh > $JAVA_HOME > java del PATH
if [ -n "$JAVA_HOME_ARG" ]; then
  JAVA="$JAVA_HOME_ARG/bin/java"
elif [ -n "$JAVA_HOME" ]; then
  JAVA="$JAVA_HOME/bin/java"
else
  JAVA="java"
fi
if ! command -v "$JAVA" >/dev/null 2>&1; then
  echo "ERROR: no se encuentra el ejecutable de Java: $JAVA" >&2; exit 1
fi

JVM_OPTS=()
[ -n "$MEMORY" ] && JVM_OPTS+=("-Xmx$MEMORY")

OPTS+=("--ignore-public-fields=$IGNORE_PUBLIC_FIELDS")

CMD=("$JAVA" "${JVM_OPTS[@]}" -cp "$BEAPI_LIB:$CLASSPATH_ARG" randoop.main.Main gentests "${OPTS[@]}")

echo ""
echo "Running: ${CMD[*]}"
echo ""
"${CMD[@]}"
