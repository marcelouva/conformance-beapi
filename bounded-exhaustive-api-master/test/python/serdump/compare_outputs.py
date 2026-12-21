#!/usr/bin/env python3
"""Compara dos carpetas de salidas de regression.sh (antes y después de un cambio).

    python3 test/python/serdump/compare_outputs.py ANTES DESPUES

Compara todos los archivos de ANTES con los del mismo nombre en DESPUES, después de normalizar lo que
cambia en cada corrida aunque el programa sea el mismo:
  - UUIDs y ids de proyecto del editor (se renumeran en orden de aparición),
  - fechas ISO (createdAt, lastUpdate),
  - la carpeta de salida (ANTES/DESPUES),
  - el prefijo 'error: ' de los mensajes de error (agregado en el refactor),
  - las clases compiladas en nb_bin/ (no se comparan).
Termina con código 1 si alguna diferencia queda."""
import difflib
import os
import re
import sys

UUID = re.compile(r"[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}")
PROJECT_ID = re.compile(r"project_\d+_[0-9a-z]+")
TIMESTAMP = re.compile(r"\d{4}-\d\d-\d\dT\d\d:\d\d:\d\d\.\d{3}Z")


def normalize(text: str, folder: str) -> str:
    ids = {}

    def renumber(m):
        return ids.setdefault(m.group(0), f"<id{len(ids) + 1}>")

    text = UUID.sub(renumber, text)
    text = PROJECT_ID.sub("<project>", text)
    text = TIMESTAMP.sub("<time>", text)
    text = text.replace(folder, "<out>")
    return re.sub(r"(?m)^error: ", "", text)


def files(root: str):
    for folder, dirs, names in os.walk(root):
        dirs[:] = [d for d in dirs if d != "nb_bin"]
        for name in names:
            yield os.path.relpath(os.path.join(folder, name), root)


def main():
    before, after = (os.path.abspath(p) for p in sys.argv[1:3])
    failed = 0
    for rel in sorted(files(before)):
        other = os.path.join(after, rel)
        if not os.path.exists(other):
            print(f"FALTA   {rel}")
            failed += 1
            continue
        with open(os.path.join(before, rel), encoding="utf-8") as f:
            a = normalize(f.read(), before).splitlines()
        with open(other, encoding="utf-8") as f:
            b = normalize(f.read(), after).splitlines()
        if a == b:
            print(f"igual   {rel}")
            continue
        failed += 1
        print(f"DISTINTO {rel}")
        for line in list(difflib.unified_diff(a, b, "antes", "después", lineterm="", n=1))[:20]:
            print("    " + line)
    extra = sorted(set(files(after)) - set(files(before)))
    for rel in extra:
        print(f"NUEVO   {rel}")
    failed += len(extra)
    print("OK" if not failed else f"{failed} diferencias")
    sys.exit(1 if failed else 0)


if __name__ == "__main__":
    main()
