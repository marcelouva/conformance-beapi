"""Tests unitarios del paquete serdump (sin JVM ni BESSER; sólo biblioteca estándar).

    python3 -m unittest discover -s test/python/serdump -v        (desde la raíz del repo)
"""
import copy
import datetime
import os
import sys
import tempfile
import unittest

ROOT = os.path.dirname(os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__)))))
PYTHON_SRC = os.path.join(ROOT, "src", "python")
sys.path.insert(0, PYTHON_SRC)

from serdump.abstraction import AttributeSpec, abstraction_from_json, load_abstraction  # noqa: E402
from serdump.buml_editor import graph_to_structure, link_geometry  # noqa: E402
from serdump.cli import parse_options, parse_selection  # noqa: E402
from serdump.conformance import compact_ranges, error_lines, unsupported_calls  # noqa: E402
from serdump.errors import SerDumpError  # noqa: E402
from serdump.graph import EnumValue, ObjectGraph, ObjectInstance, OpaqueValue, ReadError  # noqa: E402
from serdump.java_reader import JavaSerReader, decode_value, graph_from_json, spec_lines  # noqa: E402
from serdump.text_output import TextFormatter  # noqa: E402

GENEALOGY = os.path.join(ROOT, "caseStudies", "genealogy")
BOOKING = os.path.join(ROOT, "caseStudies", "nuevo_booking")

def role(type_, multiplicity, getter, opposite, association, inherited_from=None):
    return {"type": type_, "multiplicity": multiplicity, "getter": getter, "opposite": opposite,
            "association": association, "inherited_from": inherited_from}


ABSTRACTION = {
    "enumerations": {"Status": {"implemented_by": "Status.java", "literals": ["closed", "open"]}},
    "classes": {
        "Man": {
            "abstract": False,
            "extends": ["Person"],
            "attributes": {"name": {"type": "str", "getter": "getName"}},
            "associations": {
                "parents": role("Person", "0..*", "getParents", "children", "is_child_of", "Person"),
                "spouse": role("Person", "0..1", "getSpouse", None, "is_coupled_with", "Person"),
            },
        },
        "Person": {
            "abstract": True,
            "extends": [],
            "attributes": {"name": {"type": "str", "getter": "getName"}},
            "associations": {
                "parents": role("Person", "0..*", "getParents", "children", "is_child_of"),
                "spouse": role("Person", "0..1", "getSpouse", "spouse_of", "is_coupled_with"),
            },
        },
    },
}


def person(oid, cls="Man", name="x", parents=(), spouse=()):
    return ObjectInstance(oid, cls, cls, {"name": name}, {"parents": list(parents), "spouse": list(spouse)})


class AbstractionTest(unittest.TestCase):
    def test_json_format(self):
        a = abstraction_from_json(ABSTRACTION, "test.json")
        self.assertEqual(a.enumerations, {"Status": ["closed", "open"]})
        self.assertTrue(a.classes["Person"].abstract)
        self.assertEqual(a.classes["Man"].extends, ["Person"])
        self.assertEqual(a.classes["Man"].attributes, [AttributeSpec("name", "str", "getName")])
        spouse = a.classes["Man"].association("spouse")
        self.assertEqual((spouse.getter, spouse.opposite, spouse.inherited_from), ("getSpouse", None, "Person"))
        self.assertIsNone(a.classes["Person"].association("spouse").inherited_from)
        self.assertTrue(a.classes["Man"].association("parents").many)
        self.assertFalse(spouse.many)

    def test_old_format_and_model_keys_are_ignored(self):
        """Los archivos anteriores, con las claves format y model, se leen igual."""
        old = dict(ABSTRACTION, format="besser-abstraction/2.0", model="Test")
        self.assertEqual(abstraction_from_json(old), abstraction_from_json(ABSTRACTION))

    def test_old_enumerations_are_read(self):
        """En los archivos anteriores, cada enumeración es directamente la lista de literales."""
        old = dict(ABSTRACTION, enumerations={"Status": ["closed", "open"]})
        self.assertEqual(abstraction_from_json(old), abstraction_from_json(ABSTRACTION))

    def test_other_json_is_rejected(self):
        for data, message in (([], "no es un objeto JSON"), ({}, "falta la clave 'classes'"),
                              ({"classes": {}}, "falta la clave 'enumerations'"),
                              ({"classes": {}, "enumerations": {"Status": {}}},
                               "falta la clave 'literals' en la enumeración Status")):
            with self.subTest(data=data):
                with self.assertRaises(SerDumpError) as e:
                    abstraction_from_json(data, "abs.json")
                self.assertIn(message, str(e.exception))

    def test_missing_key_reports_where(self):
        data = copy.deepcopy(ABSTRACTION)
        del data["classes"]["Man"]["associations"]["spouse"]["inherited_from"]
        with self.assertRaises(SerDumpError) as e:
            abstraction_from_json(data, "abs.json")
        self.assertIn("'inherited_from'", str(e.exception))
        self.assertIn("Man, rol spouse", str(e.exception))

    def test_case_studies_load(self):
        """Las funciones de abstracción de los casos de estudio tienen el formato que lee serdump."""
        for path in (os.path.join(BOOKING, "nuevo_booking.abstraction.json"),
                     os.path.join(GENEALOGY, "genealogy.abstraction.json")):
            with self.subTest(path=path):
                self.assertTrue(load_abstraction(path).classes)

    def test_missing_file(self):
        with self.assertRaises(SerDumpError):
            load_abstraction("/no/existe.json")


class JavaOutputTest(unittest.TestCase):
    def test_decode_value(self):
        self.assertEqual(decode_value(3), 3)
        self.assertIsNone(decode_value(None))
        self.assertEqual(decode_value({"enum": "Status", "literal": "open"}), EnumValue("Status", "open"))
        self.assertEqual(decode_value({"error": "boom"}), ReadError("boom"))
        self.assertEqual(decode_value({"special": "-Infinity"}), float("-inf"))
        self.assertEqual(decode_value({"temporal": "LocalDate", "text": "2000-01-02"}), datetime.date(2000, 1, 2))
        self.assertEqual(decode_value({"temporal": "Instant", "text": "t"}), OpaqueValue("java.time.Instant", "t"))
        self.assertEqual(decode_value({"other": "java.math.BigDecimal", "text": "1.5"}),
                         OpaqueValue("java.math.BigDecimal", "1.5"))

    def test_graph_from_json(self):
        g = graph_from_json({"index": 2, "root": "Man_1", "objects": [
            {"id": "Man_1", "class": "Man", "spec": "Man", "attributes": {"name": "a"},
             "links": {"parents": ["X_1"], "spouse": {"error": "no existe"}}},
            {"id": "X_1", "class": "X", "spec": None, "attributes": {}, "links": {}}]})
        self.assertEqual((g.index, g.root, list(g.objects)), (2, "Man_1", ["Man_1", "X_1"]))
        self.assertEqual(g.objects["Man_1"].links["spouse"], ReadError("no existe"))
        self.assertFalse(g.objects["X_1"].known)

    def test_spec_lines(self):
        lines = spec_lines(abstraction_from_json(ABSTRACTION))
        self.assertIn("C\tMan", lines)
        self.assertIn("A\tMan\tname\tgetName", lines)
        self.assertIn("L\tMan\tspouse\tgetSpouse", lines)


class TextFormatterTest(unittest.TestCase):
    def setUp(self):
        self.formatter = TextFormatter(abstraction_from_json(ABSTRACTION))

    def test_object(self):
        obj = person("Man_1", name='a "b"', parents=["Man_2", "Man_3"], spouse=["Man_4"])
        self.assertEqual(self.formatter.format_object(obj),
                         'Man_1(name="a \\"b\\"", parents=[Man_2, Man_3], spouse=Man_4)')

    def test_empty_links_errors_and_unknown_class(self):
        obj = person("Man_1", name=None)
        obj.links["spouse"] = ReadError("boom")
        self.assertEqual(self.formatter.format_object(obj), "Man_1(name=null, parents=[], spouse=!error(boom))")
        self.assertEqual(self.formatter.format_object(ObjectInstance("X_1", "X", None, {}, {})), "X_1(?)")

    def test_single_role_with_several_objects_is_visible(self):
        obj = person("Man_1", spouse=["Man_2", "Man_3"])
        self.assertIn("spouse=Man_2 +1", self.formatter.format_object(obj))

    def test_subclass_described_by_ancestor(self):
        obj = ObjectInstance("Boy_1", "Boy", "Man", {"name": "b"}, {"parents": ["Man_1"], "spouse": []})
        self.assertEqual(self.formatter.format_object(obj), 'Boy_1(name="b", parents=[Man_1], spouse=null)')


class BumlEditorTest(unittest.TestCase):
    def test_same_role_in_both_directions_is_two_links(self):
        """spouse mutuo: A.spouse = B y B.spouse = A son dos links, no uno."""
        abstraction = abstraction_from_json(ABSTRACTION)
        graph = ObjectGraph(1, "Man_1", {
            "Man_1": person("Man_1", spouse=["Man_2"]),
            "Man_2": person("Man_2", spouse=["Man_1"]),
            "X_1": ObjectInstance("X_1", "X", None, {}, {})})
        structure, skipped = graph_to_structure(graph, abstraction, {"classes": {"Man": {}}})
        self.assertEqual([o["id"] for o in structure["objects"]], ["Man_1", "Man_2"])
        self.assertEqual([(k["source"], k["sourceEnd"], k["target"]) for k in structure["links"]],
                         [("Man_1", "spouse", "Man_2"), ("Man_2", "spouse", "Man_1")])
        self.assertEqual(skipped, ["X"])

    def test_bidirectional_link_is_drawn_once(self):
        """A.parents = B y B.children = A son los dos extremos del mismo link."""
        data = {"enumerations": {}, "classes": {"Man": {
            "abstract": False, "extends": [], "attributes": {},
            "associations": {"parents": role("Man", "0..*", "getParents", "children", "is_child_of"),
                             "children": role("Man", "0..*", "getChildren", "parents", "is_child_of")}}}}
        graph = ObjectGraph(1, "Man_1", {
            "Man_1": ObjectInstance("Man_1", "Man", "Man", {}, {"parents": ["Man_2"], "children": []}),
            "Man_2": ObjectInstance("Man_2", "Man", "Man", {}, {"parents": [], "children": ["Man_1"]})})
        structure, _ = graph_to_structure(graph, abstraction_from_json(data), {"classes": {"Man": {}}})
        self.assertEqual(len(structure["links"]), 1)

    def test_link_geometry(self):
        s = {"x": 0, "y": 0, "width": 240, "height": 40}
        t = {"x": 400, "y": 100, "width": 240, "height": 40}
        bounds, path, sdir, tdir = link_geometry(s, t)
        self.assertEqual((sdir, tdir), ("Right", "Left"))
        self.assertEqual(bounds, {"x": 240, "y": 20, "width": 160, "height": 100})
        self.assertEqual(len(path), 4)


class CliTest(unittest.TestCase):
    def test_parse_selection(self):
        self.assertIsNone(parse_selection(None))
        self.assertEqual(parse_selection("5-7, 1,1"), [1, 5, 6, 7])
        with self.assertRaises(SerDumpError):
            parse_selection("1,x")

    def test_defaults_for_a_folder(self):
        folder = os.path.join(GENEALOGY, "serializedObjects")
        o = parse_options([folder + os.sep, "-a", "abs.json", "--buml", "p.json"])
        self.assertTrue(o.from_folder)
        self.assertEqual(o.classpath, os.path.join(GENEALOGY, "bin"))
        self.assertEqual(o.text_output, folder + ".txt")
        self.assertEqual(o.buml_output, folder + "_buml.json")
        self.assertEqual([os.path.basename(f) for f in o.ser_files][:2], ["Adam.ser", "Eve.ser"])

    def test_invalid_combinations(self):
        ser = os.path.join(BOOKING, "booking_obj.ser")
        for argv in (["--conformance"], ["--no-txt"], ["--buml-split"], ["--buml-instances", "1"]):
            with self.subTest(argv=argv), self.assertRaises(SerDumpError):
                parse_options([ser, "-a", "abs.json", "-cp", "."] + argv)


class ConformanceHelpersTest(unittest.TestCase):
    def test_invalid_python_expression_has_a_fixed_message(self):
        """Python da mensajes distintos según la hora que aparece en la expresión; el informe, uno solo."""
        reports = set()
        for expression in ("(2026-12-24 09:35)", "(2026-12-24 11:35)"):
            with self.assertRaises(SyntaxError) as e:
                compile(expression, "<string>", "eval")
            reports.add(error_lines("evaluating", e.exception))
        self.assertEqual(reports, {("Error while evaluating:",
                                    "SyntaxError: B-OCL generated an invalid Python expression")})

    def test_other_errors_keep_their_message(self):
        self.assertEqual(error_lines("evaluating", TypeError("bad\n  type")),
                         ("Error while evaluating:", "TypeError: bad type"))

    def test_compact_ranges(self):
        self.assertEqual(compact_ranges([9, 1, 2, 3, 7, 10]), "1-3, 7, 9-10")
        self.assertEqual(compact_ranges([]), "")

    def test_unsupported_calls(self):
        self.assertEqual(unsupported_calls("self.a->isEmpty() and self.b->size() > 0 and self.c.matches('x')"),
                         ["isEmpty", "matches"])


@unittest.skipIf(os.name != "posix", "usa un script de shell como JVM falsa")
class JavaSerReaderExitTest(unittest.TestCase):
    """read() con una 'JVM' falsa (script de shell) que escribe dos instancias y termina como se le pida."""
    GRAPH = '{"index": %d, "root": "A_1", "objects": []}'

    def reader(self, ending: str) -> JavaSerReader:
        tmp = tempfile.TemporaryDirectory()
        self.addCleanup(tmp.cleanup)
        java = os.path.join(tmp.name, "java")
        with open(java, "w") as f:
            f.write("#!/bin/sh\n" + "".join(f"echo '{self.GRAPH % i}'\n" for i in (1, 2)) + ending + "\n")
        os.chmod(java, 0o755)
        reader = JavaSerReader.__new__(JavaSerReader)        # sin buscar un JDK de verdad
        reader.java, reader.classpath, reader._tmp = java, tmp.name, None
        reader._prepare = lambda: tmp.name
        return reader

    def test_termina_bien(self):
        self.assertEqual([g.index for g in self.reader("exit 0").read("x.ser")], [1, 2])

    def test_matada_por_otro_proceso_es_un_error(self):
        # p.ej. el OOM killer: antes el -9 se tomaba como éxito y la salida quedaba truncada sin aviso
        with self.assertRaises(SerDumpError):
            list(self.reader("kill -9 $$").read("x.ser"))

    def test_cortada_por_el_limite_no_es_un_error(self):
        self.assertEqual([g.index for g in self.reader("sleep 5").read("x.ser", limit=1)], [1])


if __name__ == "__main__":
    unittest.main()
