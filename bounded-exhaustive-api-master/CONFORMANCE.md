# Conformidad entre un modelo B-UML y su implementación Java

Este documento explica cómo verificar si una implementación Java respeta un modelo B-UML
(diagrama de clases con invariantes OCL) exportado de BESSER, y cómo agregar un caso de estudio
nuevo. El ejemplo completo es `caseStudies/genealogy`.

## Idea general
BEAPI genera, de forma exhaustiva y acotada, todos los objetos distintos que se pueden construir
con los métodos de la implementación Java. Esos objetos se traducen a sus representaciones de diagramas de objetos BUML, y luego B-OCL evalúa si cumplen o no con los invariantes OCL. Un invariante violado muestra un estado que la
implementación permite y el modelo prohíbe.

```
  src/*.java ──javac──> bin/*.class ──BEAPI──> serializedObjects/<Clase>.ser
                                                      │
  <modelo>.json ──python -m abstraction──> <modelo>.abstraction.json
                                                      │
                                                 ser_dump.py
                                                      │
           ┌──────────────────────────────┬───────────┴──────────────────────────┐
  serializedObjects.txt      serializedObjects_buml.json      serializedObjects_buml_conformance.txt
  (objetos legibles)         (diagramas de objetos B-UML)     (resultado de cada invariante, B-OCL)
```

Todo el proceso lo ejecuta `run-case.sh`.

## Evaluar un proyecto JSON existente

Si el proyecto exportado por el editor ya contiene diagramas de clases y de objetos, se pueden
evaluar sus invariantes sin volver a leer los archivos `.ser`:

```sh
PYTHONPATH=src/python $BESSER_HOME/venv/bin/python -m serdump.run_bocl proyecto_con_objetos.json > informe.txt
```

El script usa BESSER y B-OCL, evalúa cada diagrama de objetos respecto del diagrama de clases al que
hace referencia y muestra el resultado de cada invariante. Informa errores de conversión, de análisis
OCL y de evaluación, con el tipo y el mensaje de la excepción. También advierte sobre operaciones
con soporte limitado o desconocido: esos resultados no son fiables y la detección no es exhaustiva.
Los diagramas v3 y v4 deben usar la misma versión para cada par de clases y objetos.

El código de salida es `0` si todos los invariantes evaluados se cumplen sin avisos, `1` si hay
violaciones sin errores ni avisos, y `2` si hay errores, invariantes no evaluados o avisos, aunque
también existan violaciones. Un contexto sin objetos se considera cumplido por vacuidad. El JSON se
carga completo en memoria; para proyectos muy grandes conviene generar proyectos más pequeños con
`ser_dump.py --buml-instances` o `--buml-split`.

## Requisitos

Se necesitan dos entornos: **Java 8** para BEAPI y **BESSER** (con su Python) para leer el modelo
y evaluar los invariantes OCL.

### Java 8, para BEAPI

BEAPI está construido sobre Randoop 3.0.6 y funciona con Java 8; en versiones más nuevas puede
fallar (`DEVELOPER.md`). Por eso el script usa Java 8 en las tres etapas que tocan código Java:

- **Generación del jar de BEAPI** (`./gradlew singleJar`), si falta o con `-j`.
- **Compilación del caso** (`src/` → `bin/`). Las clases tienen que compilarse con Java 8: una
  clase compilada con un `javac` más nuevo no se puede cargar en la JVM de Java 8 que ejecuta BEAPI
  (`UnsupportedClassVersionError`).
- **Ejecución de BEAPI** y lectura de los `.ser` en `ser_dump.py`.

El script no usa el `java` del `PATH`, que puede ser otra versión (en esta máquina es Java 27). Toma
el JDK 8 de `JAVA8_HOME` y lo pone en `JAVA_HOME` y al principio del `PATH`.

| Qué | Por defecto | Cómo cambiarlo |
|---|---|---|
| JDK 8 | `/Library/Java/JavaVirtualMachines/temurin-8.jdk/Contents/Home` | variable `JAVA8_HOME` |
| Jar de BEAPI | `build/libs/randoop-all-3.0.6.jar` | si falta, el script lo genera; `-j` lo regenera |

Hay que regenerar el jar (`-j`) después de modificar el código de BEAPI en `src/main/java`.

### Repositorio BESSER y `BESSER_HOME`

El modelo es un proyecto exportado del editor web de BESSER, y los invariantes están escritos en
OCL. Para interpretarlos se usa el propio código de BESSER, en dos pasos:

- **Función de abstracción** (`src/python/abstraction`): usa el convertidor de BESSER
  (`process_class_diagram`) para convertir el `.json` a un `DomainModel` de B-UML y recorrer sus
  clases, atributos, asociaciones y herencia.
- **Conformidad** (`ser_dump.py --conformance`): arma con BESSER los diagramas de objetos
  (`process_object_diagram`, `Link`, `LinkEnd`), parsea cada invariante con el parser OCL de BESSER
  (`BOCLParser`) y lo evalúa con B-OCL (`bocl.evaluator.Evaluator`).

Los convertidores del editor web (`besser.utilities.web_modeling_editor`) y el parser OCL forman
parte del **repositorio** de BESSER (`~/Documents/investigacion/BESSER`). Ese repositorio está
instalado en modo editable (`pip install -e`) en su entorno virtual, así que los scripts usan ese
código y no otra versión de `besser`.

`BESSER_HOME` les indica a los scripts dónde está ese repositorio. No todos la usan igual:

- **`ser_dump.py --conformance` y `serdump.run_bocl`**: si está definida, usan ese BESSER aunque haya otro
  instalado; si la ruta no contiene `besser/BUML`, terminan con error. Si no está definida, usan el
  `besser` instalado o lo buscan en las carpetas superiores a la del script.
- **`src/python/abstraction`**: usa primero el `besser` instalado. Solo si no lo puede importar
  lo busca en `BESSER_HOME` y en las carpetas superiores.

Con el Python del entorno virtual de BESSER, `besser` ya está instalado y la variable es opcional.
`run-case.sh` la define siempre, con el valor por defecto de la tabla. `ser_dump.py` muestra qué
BESSER usó en la línea `BESSER: ...` de su salida.

BESSER necesita Python ≥ 3.11 y sus dependencias (antlr4, bocl, ...), instaladas en un entorno
virtual dentro del repositorio. Los dos pasos anteriores se ejecutan con ese Python
(`BESSER_PYTHON`), no con el `python3` del sistema (3.9 en esta máquina).

| Qué | Por defecto | Cómo cambiarlo |
|---|---|---|
| Repositorio BESSER | `~/Documents/investigacion/BESSER` | variable `BESSER_HOME` |
| Python de BESSER (≥ 3.11, con B-OCL) | `$BESSER_HOME/venv/bin/python` | variable `BESSER_PYTHON` |
| `python3` del sistema | en el `PATH` | — (solo agrega `Serializable` a las clases) |

## Función de abstracción

BEAPI genera objetos **Java**, pero los invariantes hablan de objetos del **modelo**. La función
de abstracción une los dos: para cada clase del modelo dice con qué getter Java se lee cada
atributo y cada extremo de asociación. Así, un objeto Java se puede convertir en un objeto del
modelo.

### Cómo se obtiene

`src/python/abstraction` la genera a partir del modelo (`<modelo>.json`) y la escribe en
`<modelo>.abstraction.json`. No lee el código Java: el nombre del getter sale del nombre del
atributo o del rol en el modelo (`parents` → `getParents`). El script la regenera si falta, si el
modelo es más nuevo o con `-a`.

Fragmento de `caseStudies/genealogy/genealogy.abstraction.json` (formato
documentado en `src/python/abstraction/function.py`):

```json
"Adam": {
  "implemented_by": "Adam.java",
  "abstract": false,
  "extends": ["Man"],
  "attributes": {},
  "associations": {
    "parents": {
      "type": "Person",
      "multiplicity": "0..*",
      "getter": "getParents",
      "opposite": "children",
      "association": "is_child_of",
      "inherited_from": "Person"
    },
    ...
```

`implemented_by` es el archivo Java que implementa la clase; se deduce de su nombre, sin comprobar que
exista. Las enumeraciones también lo tienen, junto con sus `literals`.

Cada atributo tiene solo `type` (tipo B-UML) y `getter`. Cada rol tiene siempre estas claves:

| Clave | Ejemplo | Significado |
|---|---|---|
| clave del rol | `parents` | extremo de la asociación que la clase puede navegar |
| `type`, `multiplicity` | `Person`, `0..*` | clase del otro extremo; con `*`, el getter devuelve una `List` |
| `getter` | `getParents` | método Java que se invoca |
| `opposite` | `children` | rol del otro extremo de la misma asociación (`null` si no tiene) |
| `association` | `is_child_of` | nombre de la asociación en el modelo |
| `inherited_from` | `Person` | superclase de la que se hereda el rol (`null` si es propio) |

Cada clase lista también lo que hereda. Para leer un objeto alcanza con la sección de su clase.

### Cómo se usa en el proceso

En `ser_dump.py`, para cada objeto raíz de cada `.ser`:

1. **Deserializa** el objeto en una JVM, con las clases de `bin/` en el classpath.
2. **Recorre el grafo** a partir de la raíz. Para cada objeto busca su clase en la función de
   abstracción e invoca por reflexión los getters de sus atributos y roles. Los objetos que
   devuelven los getters de roles se recorren igual. Cada objeto recibe un nombre `Clase_n`.
3. **Escribe el resultado** de tres maneras:
   - `serializedObjects.txt`, con los valores leídos: `Adam_1(parents=[], spouse=Eve_1)`.
   - un diagrama de objetos B-UML por instancia (`serializedObjects_buml.json`). Con `opposite`,
     si los dos extremos son navegables (`A_1.x → B_1` y `B_1.y → A_1`), se reconocen como el mismo
     link y se dibuja uno solo. Si los dos objetos se enlazan por el mismo rol (`Adam_1.spouse → Eve_1`
     y `Eve_1.spouse → Adam_1`), son dos links.
   - la entrada de B-OCL, que evalúa los invariantes sobre esos diagramas.

La función de abstracción también muestra dónde el código se aparta del modelo. Si el modelo tiene
un atributo o rol `y` y la clase Java no tiene `getY()`, el valor sale como
`!error(no existe el getter ...)`. Si un objeto es de una clase que no está en el modelo, sale `?`.

## Uso rápido

Desde la raíz del repositorio (`bounded-exhaustive-api-master/`):

```bash
./run-case.sh genealogy            # proceso completo
./run-case.sh genealogy -k         # sin volver a correr BEAPI (reusa serializedObjects/)
./run-case.sh -h                   # ayuda con todas las opciones
```

El primer argumento es el nombre de una carpeta de `caseStudies/` o la ruta a la carpeta del caso.

## Estructura de un caso de estudio

Ejemplo con genealogy. Los archivos marcados como **entrada** los escribe el usuario; el resto los genera
el script.

```
caseStudies/genealogy/
├── genealogy.json                  entrada: proyecto B-UML exportado de BESSER
├── src/                            entrada: implementación Java
│   ├── Person.java
│   ├── Man.java   Woman.java
│   └── Adam.java  Eve.java
├── config/                         entrada: configuración de BEAPI, escrita a mano
│   ├── builders.txt
│   ├── literals.txt
│   ├── scope3.properties
│   └── testclasses.txt             (opcional)
│
├── genealogy.abstraction.json      generado: qué getter Java lee cada atributo y rol del modelo
├── bin/                            generado: clases compiladas
├── beapi.log                       generado: salida de BEAPI
├── junit/                          generado: tests de regresión de BEAPI
├── serializedObjects/              generado: un <Clase>.ser por clase de prueba
├── serializedObjects.txt           generado: objetos en forma legible
├── serializedObjects_buml.json     generado: proyecto B-UML con un diagrama de objetos por instancia
└── serializedObjects_buml_conformance.txt   generado: informe de conformidad
```

El script nunca modifica `config/`. Sí modifica `src/` en un solo punto, que se explica en el paso 3.

## Paso a paso: agregar un caso nuevo

En los ejemplos el caso nuevo se llama `micaso`.

### 1. Crear la carpeta

```bash
mkdir -p caseStudies/micaso/src caseStudies/micaso/config
```

### 2. Exportar el modelo desde BESSER

En el editor web de BESSER, exportar el proyecto como JSON y guardarlo como
`caseStudies/micaso/micaso.json`. Tiene que contener el diagrama de clases con los invariantes OCL.

El script toma como modelo el único `.json` del caso que no sea una salida (`*_buml.json`,
`*.abstraction.json`). Si hay otros `.json` en la carpeta, el script no puede elegir y hay que
indicar el modelo con `-m caseStudies/micaso/micaso.json`. Si el proyecto tiene varios diagramas de
clases, se usa el que estaba activo en el editor al exportarlo.

La navegabilidad de las asociaciones la define el modelo. Cada extremo navegable se lee del objeto
Java con un getter (ver el paso 3).

### 3. Escribir la implementación Java en `src/`

Requisitos para que el proceso funcione:

- **Paquete por defecto.** Sin declaración `package`, un tipo público por archivo y el archivo con
  el mismo nombre que la clase (`Person.java` → `Person`).
- **Getters con el nombre del modelo.** Para el atributo o rol `x`, la abstracción busca `getX()`
  (primera letra en mayúscula, el resto igual): el rol `parents` se lee con `getParents()`. Un
  extremo con multiplicidad `*` devuelve una `List`; uno con multiplicidad `0..1` o `1` devuelve el
  objeto o `null`.
- **Serializable.** No hace falta agregarlo a mano. El script agrega
  `implements java.io.Serializable` a cada clase que no extiende otra clase del caso; las subclases
  lo heredan. Los `enum` y las clases que ya lo declaran no se tocan. En genealogy, solo `Person`
  necesita el cambio.
- **Tipos de los campos.** Todos los objetos alcanzables tienen que ser serializables. `List`/
  `ArrayList`, `String`, `java.time.LocalDate` y los enums lo son. Si no, BEAPI informa
  `NotSerializableException` y el script se detiene.

La implementación puede diferir del modelo, porque justamente eso es lo que se verifica. Si falta
el getter de algún atributo o rol del modelo, el proceso igual termina y `serializedObjects.txt` lo
marca como `!error(no existe el getter ...)`.

Ejemplo (`caseStudies/genealogy/src/Man.java`):

```java
import java.util.List;

public class Man extends Person {
    public Man() { super(); }
    public Man(List<Person> parents) { super(parents); }
    ...
}
```

### 4. Configurar BEAPI en `config/`

Estos archivos se adaptan a mano para cada caso. Conviene partir de los de genealogy
(`cp caseStudies/genealogy/config/* caseStudies/micaso/config/`).

**`builders.txt`**: los métodos que BEAPI usa para construir objetos. Va una expresión regular por
línea; las líneas con `#` y las vacías se ignoran. Hay que escapar los paréntesis, y los tipos que
no son primitivos ni del caso van con su nombre completo.

```
# constructores
Person.<init>\(\)
Adam.<init>\(\)
Eve.<init>\(\)
Man.<init>\(\)
Woman.<init>\(\)
# links
Person.addToParents\(Person\)
Person.setSpouse\(Person\)
```

Otras formas, tomadas de `caseStudies/nuevo_booking/config/builders.txt`:

```
Employee.<init>\(int,java.lang.String,java.lang.String,java.lang.String,java.lang.String\)
java.time.LocalDate.of\(int,int,int\)
BookingStatus:confirmed                      # constante de un enum
```

Incluir solo los métodos necesarios para construir los estados que interesan. Cada método extra
agranda el espacio de búsqueda.

**`literals.txt`**: los valores primitivos que BEAPI puede usar como argumentos. Un bloque por tipo:

```
START CLASSLITERALS
CLASSNAME
java.lang.Integer
LITERALS
int:1
END CLASSLITERALS
```

Para `String`, por ejemplo, el valor se escribe así: `String:"Messi"` (con `CLASSNAME java.lang.String`).

**`scope3.properties`**: las cotas de la generación exhaustiva.

```
max.objects=3            # máximo de objetos de cada clase en una estructura
max.array.objects=2      # máximo de elementos en arreglos y colecciones
save.array.null=false
omit.fields= id|nextId   # campos que no cuentan para decidir si dos objetos son distintos
```

En `omit.fields` van los contadores e identificadores (como `id` y `nextId` en genealogy). Si no se
omiten, dos estructuras iguales con distinto `id` cuentan como distintas y se generan objetos
repetidos.

**`testclasses.txt`** (opcional): las clases de prueba de BEAPI, una por línea (`#` comenta).

- Si no existe, se usan todas las clases de `src/`.
- Cada clase de la lista produce su propio `<Clase>.ser`. Un objeto se guarda en el archivo de su
  clase y en el de cada superclase de la lista. En genealogy, que usa todas las clases, las
  292 instancias de `Person.ser` repiten las de `Man.ser` y `Woman.ser` (730 en total), y las de
  `Adam.ser` y `Eve.ser` también están en estos dos. Los totales del informe cuentan esas
  repeticiones.
- Una clase que no es del caso, como `java.time.LocalDate`, se agrega a la lista o con
  `-c java.time.LocalDate`. Sirve para construir valores: `ser_dump.py` omite su `.ser`, porque no es
  una clase del modelo, y lo avisa (`se omiten ...: no son clases de la función de abstracción`).

### 5. Ejecutar

```bash
./run-case.sh micaso
```

Para las primeras pruebas conviene un límite de tiempo corto y pocas instancias:

```bash
./run-case.sh micaso -t 300 -n 1-50
```

`-n` solo limita los diagramas B-UML y la conformidad: `serializedObjects.txt` contiene siempre todas
las instancias.

El script muestra cada paso:

```
==> 1/5 Serializable en .../src           (lista los archivos que modificó)
==> 2/5 Compilación (Java 8)
==> 3/5 Función de abstracción
==> 4/5 BEAPI                              (clases usadas y ubicación del log)
==> 5/5 Objetos y conformidad (ser_dump.py)
```

Y termina con un resumen de la conformidad por invariante.

### 6. Revisar los resultados

1. **`beapi.log`**: que BEAPI haya terminado sin errores y generado objetos.
2. **`serializedObjects.txt`**: los objetos generados. Hay una sección por archivo `.ser` y las
   instancias están numeradas de corrido.

   ```
   ## Instancia 3  (Adam.ser #3, raíz Adam_1, 2 objetos)
   Adam_1(parents=[Eve_1], spouse=null)
   Eve_1(parents=[], spouse=null)
   ```

   Si aparece `!error(...)`, falta un getter o no coincide con el modelo. Si aparece `?`, la clase
   no está en la función de abstracción.
3. **`serializedObjects_buml_conformance.txt`**: empieza con una tabla de resultados por invariante
   y después, para cada invariante, el detalle: qué instancias lo violan y con qué objetos, y por
   qué B-OCL no pudo evaluarlo cuando corresponde.

   | Resultado | Significado |
   |---|---|
   | `PASS` | el invariante se cumple en la instancia |
   | `VIOLATED` | la instancia viola el invariante |
   | `NOT EVALUATED` | B-OCL no pudo evaluar la expresión (operación no soportada, error de traducción) |
   | `NO OBJECTS` | la instancia no tiene objetos de la clase de contexto ni de sus subclases: el invariante se cumple por vacuidad |

   Las instancias violadas por los mismos objetos se agrupan, y se muestran 10 grupos por invariante.
   Para verlos todos hay que ejecutar `ser_dump.py` con `--conformance-groups 0` (ver
   [Uso directo de `ser_dump.py`](#uso-directo-de-ser_dumppy)).

4. **`serializedObjects_buml.json`**: se puede abrir en el editor web de BESSER para ver los
   diagramas de objetos.

## Opciones de `run-case.sh`

| Opción | Qué hace | Por defecto |
|---|---|---|
| `-m ARCHIVO` | modelo B-UML `.json` | el único `.json` del caso que no sea una salida |
| `-c CLASE` | clase de prueba adicional (se repite) | — |
| `-i N` | `--max-BE-iterations` de BEAPI | 9 |
| `-s N` | `--BEmaxsize` de BEAPI | 27 |
| `-t SEG` | `--timelimit` de BEAPI, en segundos | 3600 |
| `-x MEM` | memoria máxima de la JVM de BEAPI | 4g |
| `-n LISTA` | instancias que pasan a B-UML y a la conformidad, p. ej. `1-50` o `1,3,5-8` | todas |
| `-a` | regenerar la función de abstracción aunque esté al día | — |
| `-k` | no correr BEAPI y reusar `serializedObjects/` | — |
| `-j` | regenerar el jar de BEAPI | — |
| `-h` | ayuda | — |

Cuándo se regenera cada cosa:

- **`bin/`**: se borra y se recompila en cada corrida.
- **`serializedObjects/`**: se vacía antes de correr BEAPI, para que no queden `.ser` de corridas
  anteriores (salvo con `-k`).
- **`<modelo>.abstraction.json`**: se genera si no existe o si el `.json` del modelo es más nuevo
  (por ejemplo, después de exportarlo de nuevo de BESSER). Con `-a` se genera siempre.

## Uso directo de `ser_dump.py`

`run-case.sh` ejecuta `ser_dump.py` en el paso 5. Conviene llamarlo directamente para usar opciones que
`run-case.sh` no ofrece, o para rehacer las salidas sin recompilar. El código está en el paquete
`serdump/`; la línea de comandos, en `serdump/cli.py`.

```bash
# el mismo análisis que el paso 5, con todos los grupos de violaciones
export JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-8.jdk/Contents/Home
export BESSER_HOME=~/Documents/investigacion/BESSER
PYTHONPATH=src/python $BESSER_HOME/venv/bin/python -m serdump caseStudies/genealogy/serializedObjects \
    -a caseStudies/genealogy/genealogy.abstraction.json \
    --buml caseStudies/genealogy/genealogy.json \
    --conformance --conformance-groups 0

# solo el texto: alcanza con python3 y un JDK, sin BESSER
PYTHONPATH=src/python python3 -m serdump caseStudies/genealogy/serializedObjects \
    -a caseStudies/genealogy/genealogy.abstraction.json
```

El primer argumento es un archivo `.ser` o una carpeta. De una carpeta se leen, en orden alfabético,
los `<Clase>.ser` de las clases de la función de abstracción.

| Opción | Qué hace | Por defecto |
|---|---|---|
| `-a`, `--abstraction` | función de abstracción (`.txt` o `.json`); obligatoria | — |
| `-cp`, `--classpath` | clases Java compiladas | `bin/` junto al `.ser` o a la carpeta |
| `-o`, `--output` | archivo de texto | `<ser>.txt` o `<carpeta>.txt` |
| `--max N` | leer solo las primeras N instancias (en total); limita todas las salidas | todas |
| `--java-home DIR` | JDK a usar | `JAVA_HOME` o el del `PATH` |
| `--buml PROYECTO.json` | proyecto con el modelo; escribe una copia con un diagrama de objetos por instancia | sin salida B-UML |
| `--buml-output ARCHIVO` | proyecto de salida | `<ser>_buml.json` o `<carpeta>_buml.json` |
| `--buml-instances LISTA` | instancias que pasan a B-UML y a la conformidad, p. ej. `1,3,5-8` | todas las leídas |
| `--buml-split` | un proyecto por instancia: `<salida>_<n>.json` | un solo proyecto |
| `--no-txt` | no escribir el texto | se escribe |
| `--conformance` | evaluar los invariantes y escribir `<salida B-UML>_conformance.txt` | no se evalúan |
| `--conformance-groups N` | grupos de violaciones que se muestran por invariante; `0` = todos | 10 |

- `--conformance`, `--buml-output`, `--buml-instances`, `--buml-split` y `--no-txt` necesitan `--buml`.
- `--conformance` necesita el Python de BESSER. Si falta, el script termina antes de leer los `.ser`.
- Con `--buml-split` se escribe un solo informe de conformidad, para todas las instancias.
- `--conformance` siempre escribe también el proyecto B-UML, que puede ser muy grande (3,8 GB para las
  58.290 instancias de genealogyId). Los diagramas se guardan en memoria: si son muchos, conviene
  limitarlos con `--buml-instances`.

**Código de salida:** `0` si terminó, `1` si hubo un error (`error: ...`) y `2` si los argumentos no son
válidos para la línea de comandos. A diferencia de `serdump.run_bocl`, las violaciones y los invariantes no
evaluados no lo cambian: hay que mirar el informe.

## Limitaciones conocidas de B-OCL

B-OCL (paquete `bocl` 1.0.1) no evalúa correctamente algunas construcciones de OCL. Las de la primera
tabla son las más delicadas, porque dan un resultado equivocado sin informar un error.

| Construcción | Resultado incorrecto | Alternativa |
|---|---|---|
| `closure(...)` | `->closure(r)->excludes(self)` da siempre `PASS` | — |
| `forAll(...)` sobre una colección vacía | da falso en lugar de verdadero: `VIOLATED` falsos | — |
| `exists(p, q \| ...)` con dos iteradores | `p` y `q` toman siempre el mismo objeto: `VIOLATED` falsos | un `exists` por cada condición, unidos con `and`, si no comparan `p` con `q` |
| `rol.oclIsTypeOf(...)` | compara el tipo declarado del extremo y no el del objeto: `VIOLATED` falsos | — |
| `matches(...)` | se toma siempre como verdadera | — |

Estas dan `NOT EVALUATED`:

| Construcción | Alternativa |
|---|---|
| `->isEmpty()` | `->size() = 0` |
| `->notEmpty()` | `->size() > 0` |
| `oclIsKindOf(...)` | — |
| `self.oclIsTypeOf(...)` | — |
| `->intersection(...)` | — |
| comparar objetos o `null` (`self.spouse.spouse = self`, `self.spouse <> null`) | — |
| `Clase::allInstances()->size()` | — |

El informe muestra en cada `NOT EVALUATED` el error original de BESSER o B-OCL, sin interpretarlo: un
`SyntaxError` o un `TypeError` suele indicar una de estas construcciones. Cuando un invariante usa
operaciones no soportadas y aun así da `PASS`, el informe lo marca con `*` y lo explica en el detalle.
Esa marca no cubre `forAll`, `exists` ni `oclIsTypeOf`, ni los `VIOLATED` falsos.

### Correcciones que hace `serdump`

`serdump/bocl.py` corrige dos errores de B-OCL sin modificar la librería instalada. Las usan
`ser_dump.py` y `serdump.run_bocl`:

- **Herencia.** B-OCL solo considera los objetos de la clase exacta del contexto. Con la corrección, un
  invariante de `Person` también se evalúa en los objetos `Man`, `Woman`, `Adam` y `Eve`.
- **Asociaciones reflexivas.** Al navegar un rol entre objetos de la misma clase, B-OCL puede devolver
  el propio objeto: si Eve es progenitora de Adam, `Eve.parents` daba `[Eve]`. Ahora da `[]`.
