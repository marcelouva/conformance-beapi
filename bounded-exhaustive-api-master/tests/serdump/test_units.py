"""Tests unitarios del paquete serdump (sin JVM ni BESSER; sólo biblioteca estándar).

    python3 -m unittest discover -s tests/serdump -v        (desde la raíz del repo)
"""
import datetime
import os
import sys
import unittest

ROOT = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
sys.path.insert(0, ROOT)

from serdump.abstraction import abstraction_from_text, load_abstraction  # noqa: E402
from serdump.buml_editor import graph_to_structure, link_geometry  # noqa: E402
from serdump.cli import parse_options, parse_selection  # noqa: E402
from serdump.conformance import compact_ranges, unsupported_calls  # noqa: E402
from serdump.errors import SerDumpError  # noqa: E402
from serdump.graph import EnumValue, ObjectGraph, ObjectInstance, OpaqueValue, ReadError  # noqa: E402
from serdump.java_reader import decode_value, graph_from_json, spec_lines  # noqa: E402
from serdump.text_output import TextFormatter  # noqa: E402

GENEALOGY = os.path.join(ROOT, "caseStudies", "genealogy")
BOOKING = os.path.join(ROOT, "caseStudies", "nuevo_booking")

ABSTRACTION_TEXT = """\
# Función de abstracción del modelo Test  (besser-abstraction-simple/1.0)
Enumeration Status
    literals: open, closed

Abstract Class Person
    getters:
        name  str  getName
    associations:
        parents  Person[0..*]  getParents  opposite: children    (is_child_of)
        spouse   Person[0..1]  getSpouse   opposite: spouse_of   (is_coupled_with)

Class Man extends Person
    getters:
        name  str  getName   (de Person)
    associations:
        parents  Person[0..*]  getParents  opposite: children    (is_child_of)   (de Person)
        spouse   Person[0..1]  getSpouse   opposite: -           (is_coupled_with)   (de Person)
"""


def person(oid, cls="Man", name="x", parents=(), spouse=()):
    return ObjectInstance(oid, cls, cls, {"name": name}, {"parents": list(parents), "spouse": list(spouse)})


class AbstractionTest(unittest.TestCase):
    def test_text_format(self):
        a = abstraction_from_text(ABSTRACTION_TEXT, "test.txt")
        self.assertEqual(a.model, "Test")
        self.assertEqual(a.enumerations, {"Status": ["open", "closed"]})
        self.assertTrue(a.classes["Person"].abstract)
        self.assertEqual(a.classes["Man"].extends, ["Person"])
        spouse = a.classes["Man"].association("spouse")
        self.assertEqual((spouse.getter, spouse.opposite, spouse.inherited_from), ("getSpouse", None, "Person"))
        self.assertTrue(a.classes["Man"].association("parents").many)
        self.assertFalse(spouse.many)

    def test_unknown_line_reports_its_location(self):
        with self.assertRaises(SerDumpError) as e:
            abstraction_from_text("Class A\n    getters:\n    esto no\n", "abs.txt")
        self.assertIn("abs.txt:3:", str(e.exception))

    def test_json_and_text_of_a_case_agree(self):
        from_json = load_abstraction(os.path.join(BOOKING, "nuevo_booking.abstraction.json"))
        from_text = load_abstraction(os.path.join(BOOKING, "nuevo_booking.abstraction.txt"))
        self.assertEqual(from_json.classes, from_text.classes)
        self.assertEqual(from_json.enumerations, from_text.enumerations)

    def test_missing_file(self):
        with self.assertRaises(SerDumpError):
            load_abstraction("/no/existe.txt")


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
        lines = spec_lines(abstraction_from_text(ABSTRACTION_TEXT))
        self.assertIn("C\tMan", lines)
        self.assertIn("A\tMan\tname\tgetName", lines)
        self.assertIn("L\tMan\tspouse\tgetSpouse", lines)


class TextFormatterTest(unittest.TestCase):
    def setUp(self):
        self.formatter = TextFormatter(abstraction_from_text(ABSTRACTION_TEXT))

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
    def test_bidirectional_link_is_drawn_once(self):
        abstraction = abstraction_from_text(ABSTRACTION_TEXT)
        graph = ObjectGraph(1, "Man_1", {
            "Man_1": person("Man_1", spouse=["Man_2"]),
            "Man_2": person("Man_2", spouse=["Man_1"]),
            "X_1": ObjectInstance("X_1", "X", None, {}, {})})
        index = {"classes": {"Man": {}}}
        structure, skipped = graph_to_structure(graph, abstraction, index)
        self.assertEqual([o["id"] for o in structure["objects"]], ["Man_1", "Man_2"])
        self.assertEqual(len(structure["links"]), 1)
        self.assertEqual(skipped, ["X"])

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
        o = parse_options([folder + os.sep, "-a", "abs.txt", "--buml", "p.json"])
        self.assertTrue(o.from_folder)
        self.assertEqual(o.classpath, os.path.join(GENEALOGY, "bin"))
        self.assertEqual(o.text_output, folder + ".txt")
        self.assertEqual(o.buml_output, folder + "_buml.json")
        self.assertEqual([os.path.basename(f) for f in o.ser_files][:2], ["Adam.ser", "Eve.ser"])

    def test_invalid_combinations(self):
        ser = os.path.join(BOOKING, "booking_obj.ser")
        for argv in (["--conformance"], ["--no-txt"], ["--buml-split"], ["--buml-instances", "1"]):
            with self.subTest(argv=argv), self.assertRaises(SerDumpError):
                parse_options([ser, "-a", "abs.txt", "-cp", "."] + argv)


class ConformanceHelpersTest(unittest.TestCase):
    def test_compact_ranges(self):
        self.assertEqual(compact_ranges([9, 1, 2, 3, 7, 10]), "1-3, 7, 9-10")
        self.assertEqual(compact_ranges([]), "")

    def test_unsupported_calls(self):
        self.assertEqual(unsupported_calls("self.a->isEmpty() and self.b->size() > 0 and self.c.matches('x')"),
                         ["isEmpty", "matches"])


if __name__ == "__main__":
    unittest.main()
