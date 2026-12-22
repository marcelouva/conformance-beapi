"""serdump: lectura de los objetos serializados por BEAPI (.ser) y sus salidas.

Módulos, de lo más básico a lo más general:

    errors          SerDumpError: el único error que se informa al usuario
    abstraction     la función de abstracción (qué getter leer para cada atributo y rol)
    graph           ObjectGraph: una instancia leída, sin nada de Java ni de formatos de salida
    java_reader     JavaSerReader: lee los .ser con el ayudante SerDump.java  -> ObjectGraph
    writer          ObjectGraphWriter: interfaz de las salidas (open / write / close / summary)
    text_output     TextWriter: el .txt
    buml_editor     funciones sobre el JSON del editor web de BESSER (diagramas de objetos)
    buml_output     BumlProjectWriter: el proyecto B-UML con un diagrama de objetos por instancia
    besser_path     make_besser_importable: dónde está BESSER (serdump --conformance y python -m abstraction)
    bocl            adaptador de BESSER/B-OCL (sólo se importa con --conformance)
    conformance     ConformanceChecker (evalúa los invariantes) y ConformanceReport (escribe el informe)
    cli             la línea de comandos: Options, parse_options, run, main

El punto de entrada es __main__.py: PYTHONPATH=src/python python3 -m serdump.
"""
