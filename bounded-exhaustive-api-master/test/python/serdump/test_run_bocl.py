"""Tests del evaluador independiente de proyectos BESSER."""
import contextlib
import sys
import io
import json
import tempfile
import unittest
from pathlib import Path
from types import SimpleNamespace

ROOT = Path(__file__).resolve().parents[3]
sys.path.insert(0, str(ROOT / "src" / "python"))

from serdump import run_bocl  # noqa: E402


class RunBoclTest(unittest.TestCase):
    def test_limitations_ignore_string_literals_and_flag_partial_calls(self):
        notes = run_bocl.warnings_for(
            "context A inv: self.name.matches('null ->sum()') and self.items->collect(x | x)->size()"
        )
        self.assertEqual(len(notes), 2)
        self.assertIn("matches()", notes[0])
        self.assertIn("collect()", notes[1])
        self.assertIn("Date::now()", run_bocl.warnings_for("context A inv: Date::now() = 0")[0])

    def test_errors_are_reported_by_stage_and_evaluation_continues(self):
        cls = SimpleNamespace(name="Thing")
        constraints = [
            SimpleNamespace(name="a_parse", expression="context Thing inv: self.x->any()"),
            SimpleNamespace(name="b_evaluate", expression="context Thing inv: self.x->size() = 0"),
            SimpleNamespace(name="c_false", expression="context Thing inv: self.x = 0"),
        ]

        class FakeBocl:
            def domain_model(self, diagram):
                return SimpleNamespace(constraints=constraints)

            def object_model(self, class_diagram, diagram, domain):
                return SimpleNamespace(objects=[SimpleNamespace(classifier=cls)])

            def parse(self, constraint, domain, om):
                if constraint.name == "a_parse":
                    raise ValueError("sintaxis no admitida")
                return constraint.name, "Thing"

            def evaluate(self, ast, om, context):
                if ast == "b_evaluate":
                    raise SyntaxError("expresión inválida")
                return False

        data = {"project": {"diagrams": {
            "ClassDiagram": [{"id": "c", "model": {"elements": {}}}],
            "ObjectDiagram": [{"title": "objetos", "model": {"elements": {}}}],
        }}}
        output = io.StringIO()
        with contextlib.redirect_stdout(output):
            status = run_bocl.evaluate_project(data, FakeBocl())
        self.assertEqual(status, 2)
        self.assertIn("NO EVALUADO (análisis OCL): ValueError: sintaxis no admitida", output.getvalue())
        self.assertIn("NO EVALUADO (evaluación B-OCL): SyntaxError: expresión inválida", output.getvalue())
        self.assertIn("VIOLATED", output.getvalue())

    def test_violation_returns_one_without_warnings(self):
        constraint = SimpleNamespace(name="c", expression="context Thing inv: self.x = 0")

        class FakeBocl:
            def domain_model(self, diagram):
                return SimpleNamespace(constraints=[constraint])

            def object_model(self, class_diagram, diagram, domain):
                return SimpleNamespace(objects=[SimpleNamespace(classifier=SimpleNamespace(name="Thing"))])

            def parse(self, constraint, domain, om):
                return constraint, "Thing"

            def evaluate(self, ast, om, context):
                return False

        data = {"project": {"diagrams": {
            "ClassDiagram": [{"model": {"elements": {}}}],
            "ObjectDiagram": [{"model": {"elements": {}}}],
        }}}
        with contextlib.redirect_stdout(io.StringIO()):
            self.assertEqual(run_bocl.evaluate_project(data, FakeBocl()), 1)

    def test_reference_must_not_silently_choose_the_wrong_class_diagram(self):
        with self.assertRaisesRegex(run_bocl.SerDumpError, "no encontrada o ambigua"):
            run_bocl.class_for({"references": {"ClassDiagram": "missing"}}, [{"id": "other"}])
        with self.assertRaisesRegex(run_bocl.SerDumpError, "no indica"):
            run_bocl.class_for({}, [{"id": "one"}, {"id": "two"}])

    def test_invalid_project_reports_error(self):
        output = io.StringIO()
        with tempfile.TemporaryDirectory() as folder:
            path = Path(folder) / "invalid.json"
            path.write_text('{"project": {}}', encoding="utf-8")
            with contextlib.redirect_stderr(output):
                result = run_bocl.main([str(path)])
        self.assertEqual(result, 2)
        self.assertIn("project.diagrams", output.getvalue())


class RunBoclIntegrationTest(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        try:
            cls.bocl = run_bocl.Bocl()
        except run_bocl.SerDumpError as exc:
            raise unittest.SkipTest(str(exc))
        with (ROOT / "caseStudies/nuevo_booking/booking_obj_buml.json").open(encoding="utf-8") as file:
            cls.data = json.load(file)

    def test_real_v3_and_v4_project_evaluation(self):
        from serdump.editor_v4 import to_v4

        diagrams = self.data["project"]["diagrams"]
        class_diagram = diagrams["ClassDiagram"][0]
        object_diagram = diagrams["ObjectDiagram"][9]
        results = []
        for convert in (lambda d: d, to_v4):
            data = {"project": {"diagrams": {
                "ClassDiagram": [convert(class_diagram)],
                "ObjectDiagram": [convert(object_diagram)],
            }}}
            output = io.StringIO()
            with contextlib.redirect_stdout(output):
                status = run_bocl.evaluate_project(data, self.bocl)
            self.assertEqual(status, 2)
            self.assertIn("AVISO: isEmpty()", output.getvalue())
            self.assertIn("NO EVALUADO (evaluación B-OCL): SyntaxError", output.getvalue())
            self.assertNotIn("ERROR al convertir el modelo", output.getvalue())
            results.append(output.getvalue())
        self.assertEqual(results[0], results[1])


if __name__ == "__main__":
    unittest.main()
