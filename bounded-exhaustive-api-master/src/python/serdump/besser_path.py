"""Dónde está BESSER: la única búsqueda del paquete besser (la usan serdump --conformance y python -m abstraction).

No importa BESSER: sólo deja sys.path listo para que el import funcione."""
import os
import sys

from .errors import SerDumpError


def make_besser_importable():
    """BESSER_HOME, si está definido, elige qué BESSER usar aunque haya otro instalado (p.ej. para
    comparar versiones). Si no, se usa el instalado o se lo busca subiendo desde la carpeta de este
    archivo hasta un directorio que contenga besser/BUML. Si no lo encuentra, SerDumpError."""
    home = os.environ.get("BESSER_HOME")
    if home:
        if not os.path.isdir(os.path.join(home, "besser", "BUML")):
            raise SerDumpError(f"BESSER_HOME={home} no contiene besser/BUML")
        if home not in sys.path:
            sys.path.insert(0, home)
        return
    try:
        import besser  # noqa: F401
        return
    except ImportError:
        pass
    folder = os.path.dirname(os.path.abspath(__file__))
    while os.path.dirname(folder) != folder:
        if os.path.isdir(os.path.join(folder, "besser", "BUML")):
            sys.path.insert(0, folder)
            return
        folder = os.path.dirname(folder)
    raise SerDumpError("no se encuentra BESSER: instálelo (pip install -e <BESSER>) "
                       "o defina BESSER_HOME con la raíz del repositorio BESSER")
