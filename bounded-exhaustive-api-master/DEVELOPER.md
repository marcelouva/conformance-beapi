# Developer Manual

**BEAPI** is implemented on top of the random test generator [**Randoop**](https://github.com/randoop/randoop). Here we discuss the most important modifications we've made to **Randoop** to implement **BEAPI**. For an in-depth explanation of the **Randoop** implementation see it's [developer manual](https://randoop.github.io/randoop/manual/dev.html).

***
## Download **BEAPI** source code

Clone the repository:

```
git clone https://github.com/mpolitano/bounded-exhaustive-api
cd bounded-exhaustive-api
```

***
## Building **BEAPI** 


### Requirements

- Java 1.8 (`BEAPI` might not work on newer versions)

### Compile **BEAPI**

Run the following gradle command to complile the source code and generate **BEAPI**'s .jar:

```./gradlew singleJar```

Compiled jar is located in: `./libs/randoop-all-3.0.6.jar`


***
## Internals

This section describes **BEAPI**'s most relevant classes and algorithms (some of these inherited from **Randoop**).


***
### Defining the scopes

In **BEAPI**'s `run-beapi.sh` script, the scopes for the generation are provided via two files. We describe below the contents of the files and how they are used by the **BEAPI** tool.

#### Literals

A file containing the literals that will be used to instantiate primitive-typed parameters of API methods. The format of the file is inherited from **Randoop**. For example, to use integer literals 0, 1, and 2 (i.e., to define a scope of 3) set your literals file (using the -l parameter) as follows:

``` 
START CLASSLITERALS
CLASSNAME
java.lang.Integer
LITERALS
int:0
int:1
int:2
END CLASSLITERALS
```

When an API method takes an integer **BEAPI** will invoke the method once with each primitive value above. You can also specify literals for other primitive types like int, floats, doubles and strings. We provide additional examples in folder `literals`.

The literals file is then passed to **BEAPI** using the command line option `--literals-file=<filename>`. This flag is inherited from **Randoop**, which uses the provided literals as seeds for random test generation. **BEAPI** employs this file as part of the scope instead.


#### Scope

A file defining the scopes for the non-primitive typed values (objects). For example, to generate objects with a maximum size of 3, with a maximum array size of 3 set the -b parameter to a file with the following format:

```
max.objects=3
max.array.objects=3
omit.fields=modCount
```

For instance, for the `NodeCachingLinkedList` [example](README.md#running-a-simple-example) the scopes above will limit the generation to lists with up to 3 nodes (larger objects will be discarded, together with the tests that created them). The `omit.fields` option defines a Java regular expression that allows one to control the **BEAPI**'s state matching procedure, by discarding fields with names that match the expression in object canonicalization. See [[0]](README.md#references) for details.

This file must be provided to **BEAPI** via command line option `--canonicalizer-cfg=<filename>`.


***

### Builder methods

**BEAPI** recieves a file containing the signatures of the API methods that will be used for test sequence generation (otherwise it will use the whole API). For instance, the contents of the file for the `NodeCachingLinkedList` [example](README.md#running-a-simple-example) is:
     
```
ncl.NodeCachingLinkedList.<init>\(\)
ncl.NodeCachingLinkedList.addLast\(int\)
ncl.NodeCachingLinkedList.removeIndex\(int\)
```

This file is parsed by the `run-beapi.sh` script, which generates a Java regular expresion (`java.util.regex.Pattern`) and passes it to the tool via command line option `--builder-methods=<regex>`. For details about the implementation of builders usage see Section [Using builder methods](#using-builder-methods).


***
### Unit tests

**BEAPI** does not modify the implementation of test sequences provided by **Randoop**. Instead, **BEAPI** uses **Randoop**'s [`Sequence`](https://randoop.github.io/randoop/api/randoop/sequence/Sequence.html)s to implement a new bounded exhaustive test generation approach.

Below, is an example of a `Sequence` created by **BEAPI** for the `NodeCachingLinkedList` class: 


```java 
    NodeCachingLinkedList ncl = new NodeCachingLinkedList();
    int i1 = 1;
    boolean b1 = ncl.add(i1);
    int i2 = 2;
    boolean b2 = ncl.add(i2);
```

Each line of a sequence might contain:
- A call to a method from the API of the class under test or the creation of a primitive value
- A primitive value or object returned by the call (if the call does not return void)
- Parameters to the call drawn from values produced in previous statements

The primitive values provided in the scopes are used to create the primitive typed sequences that will be used to instantiate parameters of the corresponding types. For example, `int i1 = 2;` in the sequence above.

**BEAPI** will iteratively create new sequences by using previously created sequences as parameters of methods from the API of the class under test (see Section [Test generator class](#test-generator-class)). For example, the previous sequence can be then used to generate a new sequence for the `remove` method as follows:


```java 
    NodeCachingLinkedList ncl = new NodeCachingLinkedList();
    int i1 = 1;
    boolean b1 = ncl.add(i1);
    int i2 = 2;
    boolean b2 = ncl.add(i2);
    int i3 = ncl.remove(i2);
```

***
### Executable sequences

**BEAPI** also uses **Randoop**'s [`ExecutableSequence`](https://randoop.github.io/randoop/api/randoop/sequence/ExecutableSequence.html) to wrap `Sequence`s objects, which allows for execution of the tests and inspection of the results. For example, test sequences throwing exceptions can be considered either bugs or sequences violating a precondition of a method by **BEAPI**, and are not used for further extension. See **BEAPI**'s paper for a discussion on this topic [[0]](README.md#references).


***
### Writing sequences as JUnit tests

As **BEAPI** employs the same **Randoop** classes to represent test cases, it can also use **Randoop**' implementation to write `ExecutableSequences` as JUnit test cases (e.g. class `randoop.JunitFileWriter`). For more information on this topic, refer to the [**Randoop** documentation](https://randoop.github.io/randoop/manual/dev.html).


***

### Test generator class

**Randoop**'s random test generation algorithm is implemented in class `ForwardGenerator`. We implemented a new bounded exhaustive test generator in class `ForwardGeneratorBEAllSeq`. This is the main algorithm of **BEAPI**, and is implemented in method `gen`. `gen`'s main loop (line 160) iteratively creates new test sequences by extending sequences created in previous iterations. For each method `m` used for generation, and all feasible test sequences `s1;s2;..;sk` created in previous iterations that can be used to instantiate the parameters of `m`, a new test sequences is created by concatenating `s1;s2;..;sk` and `m` (see [[0]](README.md#references)). This is performed by the `BEIteration` call in line 170. Notice that, the primitive values provided as scopes are used to create test sequences that return the corresponding values before starting the generation. If no new objects are generated by the current iteration (when state matching is [enabled](#state-matching), or the bound in the maximum sequence length is exceeded otherwise), **BEAPI** terminates (line 173). 


***

### Main entry point

Method `handle` of class `randoop.main.GenTests` is **Randoop**'s main entry point. We modified **Randoop** source code to create an instance of our test generator `ForwardGeneratorBEAllSeq` in line 387 of `GenTests`. (instead of **Randoop**'s `ForwardGenerator`). Test generation starts when method `explore` (of `ForwardGeneratorBEAllSeq`'s base class `AbstractGeneratorBE`) is executed in line 477 of `GenTests`. Method `explore` invokes `gen` from the concrete test generator `ForwardGeneratorBEAllSeq`. As explained above, `gen` is **BEAPI**'s main algorithm.

***

### **BEAPI**'s optimizations

#### State matching

The state matching optimization [[0]](README.md#references), i.e., to discard test sequences that produce objects already generated by previous sequences, is enabled by default (flag is set to `--filtering=BEALL`[^1]). This initializes the `redundancyStrat` instance variable of `ForwardGeneratorBEAllSeq` (line 173 of `ForwardGeneratorBE`) to a `CanonicalStringsRedudancy` object. This object implements state matching. It stores a canonical representation of previously generated objects. When a new test sequence is constructed and executed, line 550 of `ForwardGeneratorBEAllSeq` checks whether a new object has been generated by the last line of the sequence by calling `redundancyStrat.checkGenNewObjects`. If no new objects are produced, the sequence is discarded by **BEAPI**, and generation continues by exploring the next candidadte sequence. 

[^1]: Set `--filtering=NO` to disable state matching.

#### Using builder methods

Instance variable `GenInputsAbstract.builder_methods` can be set to a regular expression via command line option `--builder-methods=<regex>`. This expression instructs **BEAPI** to employ only the methods that match the expression as object builders for bounded exhaustive generation [[0]](README.md#references). The selection of the matching methods is implemented in routine `getMatchingOperations` of `ForwardGeneratorBEAllSeq`. This is invoked at the beggining of bounded exhaustive generation, in line 137 of `gen`, to select the matching methods as the object builders to be employed during generation.

***
