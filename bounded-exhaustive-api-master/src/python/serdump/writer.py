"""Interfaz de las salidas. Para agregar una salida nueva basta con implementarla: la CLI la trata
igual que a las demás."""
from abc import ABC, abstractmethod
from typing import List

from .abstraction import Abstraction
from .graph import ObjectGraph


class ObjectGraphWriter(ABC):
    """Destino de los grafos leídos del .ser. Ciclo de vida:

        writer.open(abstraction, source)     antes del primer grafo
        writer.write(graph)                  una vez por instancia
        writer.close()                       después del último (siempre, aun si hubo un error)
        writer.summary()                     líneas para el resumen por stderr"""

    def open(self, abstraction: Abstraction, source: str = ""):
        """Antes del primer grafo. source describe de dónde se leen (para encabezados)."""

    @abstractmethod
    def write(self, graph: ObjectGraph):
        """Un objeto raíz del .ser con todo lo alcanzable desde él."""

    def close(self):
        """Después del último grafo."""

    def summary(self) -> List[str]:
        """Qué escribió, para el resumen final (p.ej. 'texto -> salida.txt')."""
        return []
