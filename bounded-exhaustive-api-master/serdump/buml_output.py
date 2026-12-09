"""Salida B-UML: una copia del proyecto del editor web con un diagrama de objetos por instancia."""
import datetime
import json
import os
import sys
import time
import uuid
from collections import Counter
from typing import List, Optional

from .abstraction import Abstraction
from .buml_editor import (InstanceDiagram, class_diagram_index, class_diagram_json, graph_to_structure,
                          object_diagram)
from .errors import SerDumpError
from .graph import ObjectGraph
from .writer import ObjectGraphWriter


class BumlProjectWriter(ObjectGraphWriter):
    """Escribe una copia del proyecto B-UML del editor web (el modelo de clases) con un diagrama de
    objetos (ObjectDiagram) por instancia. El archivo se abre en el editor (Import project).

    Los diagramas referencian el diagrama de clases activo del proyecto, resuelto por nombre de clase,
    atributo y rol. El proyecto original no se modifica.

    Después de close(), instances() da los diagramas construidos (los usa --conformance) y
    class_diagram el diagrama de clases."""

    def __init__(self, project_path: str, output_path: str, selection: Optional[List[int]] = None,
                 split: bool = False):
        self.project_path = project_path
        self.output_path = output_path
        self.selection = set(selection) if selection else None   # índices de instancia (desde 1); None = todas
        self.split = split                                        # un proyecto por instancia
        self.data = None                                          # el proyecto leído
        self.class_diagram = None
        self._instances: List[InstanceDiagram] = []
        self.skipped = Counter()                                  # clases de objetos que no se pudieron dibujar
        self.outputs: List[str] = []                              # archivos escritos

    def open(self, abstraction: Abstraction, source: str = ""):
        self.abstraction = abstraction
        with open(self.project_path, encoding="utf-8") as f:
            self.data = json.load(f)
        if not isinstance(self.data.get("project"), dict) or "diagrams" not in self.data["project"]:
            raise SerDumpError(f"{self.project_path} no es un proyecto del editor web de BESSER "
                               "(falta project.diagrams)")
        self.class_diagram = class_diagram_json(self.data)
        self.index = class_diagram_index(self.class_diagram["model"])
        self.now = datetime.datetime.now(datetime.timezone.utc).strftime("%Y-%m-%dT%H:%M:%S.%f")[:-3] + "Z"

    def write(self, graph: ObjectGraph):
        if self.selection is not None and graph.index not in self.selection:
            return
        structure, skipped = graph_to_structure(graph, self.abstraction, self.index)
        self.skipped.update(skipped)
        diagram = object_diagram(structure, graph.index, self.class_diagram, self.index, self.now)
        self._instances.append(InstanceDiagram(graph.index, graph, diagram))

    def instances(self) -> List[InstanceDiagram]:
        return list(self._instances)

    def close(self):
        if self.data is None:
            return
        if not self._instances:
            print("aviso: ninguna instancia seleccionada; no se escribe el proyecto B-UML", file=sys.stderr)
            return
        if self.skipped:
            print("aviso: objetos que no están en el diagrama de clases y no se dibujaron: "
                  + ", ".join(f"{c}={n}" for c, n in sorted(self.skipped.items())), file=sys.stderr)
        base, ext = os.path.splitext(self.output_path)
        if self.split:
            groups = [(f"{base}_{i.index}{ext}", f"_{i.index}", [i.diagram]) for i in self._instances]
        else:
            groups = [(self.output_path, "", [i.diagram for i in self._instances])]
        for path, suffix, diagrams in groups:
            with open(path, "w", encoding="utf-8") as f:
                json.dump(self._project_with(diagrams, suffix), f, indent=2, ensure_ascii=False)
                f.write("\n")
            self.outputs.append(path)

    def _project_with(self, diagrams: List[dict], suffix: str) -> dict:
        """Copia del proyecto con id y nombre nuevos y los diagramas agregados a los que ya tenía; queda
        activo el primero de los nuevos."""
        project = self.data["project"]
        existing = project["diagrams"].get("ObjectDiagram", [])
        new_project = dict(project,
                           id="project_%d_%s" % (time.time() * 1000, uuid.uuid4().hex[:9]),
                           name=f"{project.get('name', 'modelo')}_beapi{suffix}",
                           createdAt=self.now,
                           diagrams=dict(project["diagrams"], ObjectDiagram=existing + diagrams),
                           currentDiagramIndices=dict(project.get("currentDiagramIndices") or {},
                                                      ObjectDiagram=len(existing)))
        return dict(self.data, project=new_project)

    def summary(self) -> List[str]:
        if not self.outputs:
            return []
        target = self.outputs[0] if len(self.outputs) == 1 else f"{len(self.outputs)} archivos"
        return [f"proyecto B-UML con {len(self._instances)} diagramas de objetos -> {target}"]
