"""Tests del adaptador B-OCL (serdump/bocl.py): qué expresiones OCL de un modelo B-UML puede
interpretar B-OCL, y cuáles acepta la gramática pero evalúa mal.

El modelo B-UML se construye directamente con BESSER (no hace falta un JSON del editor): una
biblioteca con libros y autores, un objeto por clase y los links entre ellos. Sobre ese modelo se
prueban las operaciones de `Bocl`: `parse`, `evaluate`, `evaluate_object`, `is_syntax_error` y
`domain_model`.

Necesita BESSER importable (BESSER_HOME o el python del entorno virtual de BESSER). Si no está, los
tests se omiten.

    /path/BESSER/venv/bin/python -m unittest test_bocl -v
    /path/BESSER/venv/bin/python -m unittest discover -s test/python/serdump -v
"""
import json
import os
import sys
import unittest

ROOT = os.path.dirname(os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__)))))
PYTHON_SRC = os.path.join(ROOT, "src", "python")
sys.path.insert(0, PYTHON_SRC)

from serdump.besser_path import make_besser_importable  # noqa: E402
from serdump.bocl import Bocl  # noqa: E402
from serdump.buml_editor import class_diagram_json  # noqa: E402

try:
    make_besser_importable()
    from besser.BUML.metamodel.structural import (
        BinaryAssociation, Class, Constraint, DomainModel, IntegerType, Multiplicity, Property,
        StringType)
    from besser.BUML.metamodel.object import (
        AttributeLink, DataValue, Link, LinkEnd, Object, ObjectModel)
    HAS_BESSER = True
except Exception:  # ImportError o SerDumpError: sin BESSER no se puede construir el modelo
    HAS_BESSER = False

requires_besser = unittest.skipUnless(HAS_BESSER, "B-OCL/BESSER no está instalado")


def library_models():
    """Modelo de dominio (Library, Book, Author con sus asociaciones) y un modelo de objetos con una
    biblioteca, dos libros y un autor, enlazados. Reproduce el ejemplo de BESSER."""
    lib_name = Property(name="name", type=StringType)
    lib_address = Property(name="address", type=StringType)
    Library = Class(name="Library", attributes={lib_name, lib_address})

    book_title = Property(name="title", type=StringType)
    book_pages = Property(name="pages", type=IntegerType)
    Book = Class(name="Book", attributes={book_title, book_pages})

    author_name = Property(name="name", type=StringType)
    author_email = Property(name="email", type=StringType)
    Author = Class(name="Author", attributes={author_name, author_email})

    located_in = Property(name="locatedIn", type=Library, multiplicity=Multiplicity(1, 1))
    has = Property(name="has", type=Book, multiplicity=Multiplicity(0, "*"))
    lib_book = BinaryAssociation(name="lib_book_assoc", ends={located_in, has})

    written_by = Property(name="writtenBy", type=Author, multiplicity=Multiplicity(1, "*"))
    publishes = Property(name="publishes", type=Book, multiplicity=Multiplicity(0, "*"))
    book_author = BinaryAssociation(name="book_author_assoc", ends={written_by, publishes})

    domain = DomainModel(name="Library_model", types={Library, Book, Author},
                         associations={lib_book, book_author})

    def data(classifier, value):
        return DataValue(classifier=classifier, value=value)

    library_obj = Object(name="Library_1", classifier=Library, slots=[
        AttributeLink(attribute=lib_name, value=data(StringType, "Main")),
        AttributeLink(attribute=lib_address, value=data(StringType, "Street 1"))])
    book_1 = Object(name="Book_1", classifier=Book, slots=[
        AttributeLink(attribute=book_title, value=data(StringType, "Alpha")),
        AttributeLink(attribute=book_pages, value=data(IntegerType, 100))])
    book_2 = Object(name="Book_2", classifier=Book, slots=[
        AttributeLink(attribute=book_title, value=data(StringType, "Beta")),
        AttributeLink(attribute=book_pages, value=data(IntegerType, 400))])
    author_obj = Object(name="Author_1", classifier=Author, slots=[
        AttributeLink(attribute=author_name, value=data(StringType, "John Doe")),
        AttributeLink(attribute=author_email, value=data(StringType, "john@doe.com"))])

    Link(name="library_book_1", association=lib_book, connections=[
        LinkEnd(name="has_end_1", association_end=has, object=book_1),
        LinkEnd(name="located_end_1", association_end=located_in, object=library_obj)])
    Link(name="library_book_2", association=lib_book, connections=[
        LinkEnd(name="has_end_2", association_end=has, object=book_2),
        LinkEnd(name="located_end_2", association_end=located_in, object=library_obj)])
    Link(name="book_author", association=book_author, connections=[
        LinkEnd(name="written_end", association_end=written_by, object=author_obj),
        LinkEnd(name="publishes_end", association_end=publishes, object=book_1)])

    om = ObjectModel(name="Object_model", objects={library_obj, book_1, book_2, author_obj})
    return domain, {"Library": Library, "Book": Book, "Author": Author}, om, \
        {"Library": library_obj, "Book_1": book_1, "Book_2": book_2, "Author": author_obj}


@requires_besser
class BoclSupportedExpressionsTest(unittest.TestCase):
    """Expresiones OCL que B-OCL sí interpreta: se comprueba el valor booleano que devuelve."""

    @classmethod
    def setUpClass(cls):
        cls.bocl = Bocl()
        cls.domain, cls.classes, cls.om, cls.objects = library_models()

    def _constraint(self, context_name, expression):
        return Constraint(name="c", context=self.classes[context_name],
                          expression=f"context {context_name} inv c: {expression}", language="OCL")

    def assertEvaluates(self, context_name, expression, expected):
        """El invariante, evaluado sobre todos los objetos de la clase de contexto, da `expected`."""
        with self.subTest(context=context_name, expression=expression):
            ast, context = self.bocl.parse(self._constraint(context_name, expression), self.domain, self.om)
            self.assertIs(self.bocl.evaluate(ast, self.om, context), expected)

    def assertNotEvaluable(self, context_name, expression):
        """El invariante no se puede evaluar: falla el parser o la evaluación."""
        with self.subTest(context=context_name, expression=expression), self.assertRaises(Exception):
            ast, context = self.bocl.parse(self._constraint(context_name, expression), self.domain, self.om)
            self.bocl.evaluate(ast, self.om, context)

    # ------------------------------------------------------------------ operadores y literales
    def test_comparaciones_de_atributos(self):
        self.assertEvaluates("Book", "self.pages > 0", True)
        self.assertEvaluates("Book", "self.pages >= 100", True)
        self.assertEvaluates("Book", "self.pages < 500", True)
        self.assertEvaluates("Book", "self.pages > 1000", False)
        self.assertEvaluates("Book", "self.pages <> 0", True)

    def test_cadenas(self):
        self.assertEvaluates("Book", "self.title <> 'Nope'", True)

    def test_logica_booleana_e_implies(self):
        self.assertEvaluates("Book", "not (self.pages < 0)", True)
        self.assertEvaluates("Book", "self.pages > 0 and self.pages < 1000", True)
        self.assertEvaluates("Book", "self.pages > 1000 or self.pages > 0", True)
        self.assertEvaluates("Book", "self.pages > 1000 implies self.pages = 0", True)

    # ------------------------------------------------------------------ colecciones
    def test_size(self):
        self.assertEvaluates("Library", "self.has->size() = 2", True)
        self.assertEvaluates("Library", "self.has->size() > 0", True)

    def test_forall(self):
        self.assertEvaluates("Library", "self.has->forAll(b: Book | b.pages > 0)", True)
        self.assertEvaluates("Library", "self.has->forAll(b: Book | b.pages > 200)", False)

    def test_exists(self):
        self.assertEvaluates("Library", "self.has->exists(b: Book | b.pages > 300)", True)
        self.assertEvaluates("Library", "self.has->exists(b: Book | b.pages > 1000)", False)

    def test_select_y_reject_seguidos_de_size(self):
        self.assertEvaluates("Library", "self.has->select(b: Book | b.pages > 300)->size() = 1", True)
        self.assertEvaluates("Library", "self.has->reject(b: Book | b.pages > 300)->size() = 1", True)

    # ------------------------------------------------------------------ tipos y navegación
    def test_ocl_is_type_of_de_atributos(self):
        self.assertEvaluates("Book", "self.pages.oclIsTypeOf(Integer)", True)
        self.assertEvaluates("Book", "self.title.oclIsTypeOf(String)", True)
        self.assertEvaluates("Book", "self.pages.oclIsTypeOf(Real)", False)

    def test_navegacion_por_asociacion(self):
        self.assertEvaluates("Book", "self.locatedIn.name = 'Main'", True)

    def test_expresion_condicional(self):
        self.assertEvaluates("Book", "if self.pages > 0 then self.pages < 1000 else false endif", True)


@requires_besser
class BoclUnsupportedExpressionsTest(unittest.TestCase):
    """Expresiones que B-OCL no puede evaluar. Fijan el límite del intérprete (ver
    BOCL_SUPPORTED_CALLS en serdump/conformance.py)."""

    @classmethod
    def setUpClass(cls):
        cls.bocl = Bocl()
        cls.domain, cls.classes, cls.om, cls.objects = library_models()

    def _constraint(self, context_name, expression):
        return Constraint(name="c", context=self.classes[context_name],
                          expression=f"context {context_name} inv c: {expression}", language="OCL")

    def assertNotEvaluable(self, context_name, expression):
        with self.subTest(context=context_name, expression=expression), self.assertRaises(Exception):
            ast, context = self.bocl.parse(self._constraint(context_name, expression), self.domain, self.om)
            self.bocl.evaluate(ast, self.om, context)

    def test_operaciones_que_no_estan_en_la_gramatica(self):
        # notEmpty y any las rechaza el parser (BOCLSyntaxError).
        self.assertNotEvaluable("Library", "self.has->notEmpty()")
        self.assertNotEvaluable("Library", "self.has->any(b: Book | b.pages = 100)")

    def test_operaciones_que_la_evaluacion_no_traduce(self):
        # isEmpty e intersection pasan el parser pero dejan una expresión Python incompleta (SyntaxError).
        self.assertNotEvaluable("Library", "self.has->isEmpty()")
        self.assertNotEvaluable("Library", "self.has->intersection(self.has)->size() = 2")

    def test_all_instances_no_se_evalua(self):
        # Aunque figura en BOCL_SUPPORTED_CALLS, la evaluación produce Python inválido.
        self.assertNotEvaluable("Library", "Book::allInstances()->size() = 2")

    def test_ocl_is_kind_of_y_tipos_que_no_son_primitivos(self):
        self.assertNotEvaluable("Book", "self.oclIsKindOf(Book)")
        self.assertNotEvaluable("Book", "self.oclIsTypeOf(Book)")

    def test_expresiones_aceptadas_que_evaluan_mal(self):
        # collect(...)->size() siempre cuenta 0, aunque haya dos libros.
        ast, context = self.bocl.parse(
            self._constraint("Library", "self.has->collect(b: Book | b.pages)->size() = 0"),
            self.domain, self.om)
        self.assertIs(self.bocl.evaluate(ast, self.om, context), True)

        # matches() se reduce a un string no vacío: siempre vale True, aunque el título no empiece con A.
        ast, context = self.bocl.parse(
            self._constraint("Book", "self.title.matches('A.*')"), self.domain, self.om)
        self.assertIs(self.bocl.evaluate(ast, self.om, context), True)


@requires_besser
class BoclErrorsAndDetailsTest(unittest.TestCase):
    """Clasificación de errores y detalle por objeto (evaluate_object)."""

    @classmethod
    def setUpClass(cls):
        cls.bocl = Bocl()
        cls.domain, cls.classes, cls.om, cls.objects = library_models()

    def _constraint(self, context_name, expression):
        return Constraint(name="c", context=self.classes[context_name],
                          expression=f"context {context_name} inv c: {expression}", language="OCL")

    def _error(self, context_name, expression):
        try:
            ast, context = self.bocl.parse(self._constraint(context_name, expression), self.domain, self.om)
            self.bocl.evaluate(ast, self.om, context)
        except Exception as e:  # noqa: BLE001 - el test inspecciona cualquier error de B-OCL
            return e
        self.fail(f"se esperaba un error para: {expression}")

    def test_is_syntax_error_distingue_gramatica_de_evaluacion(self):
        malformed = self._error("Book", "self.pages >>>")
        self.assertTrue(self.bocl.is_syntax_error(malformed))

        # isEmpty y notEmpty no son errores de gramática: el parser los acepta y fallan al evaluar
        # (versiones anteriores de BESSER rechazaban notEmpty en la gramática).
        for expression in ("self.has->isEmpty()", "self.has->notEmpty()"):
            evaluated = self._error("Library", expression)
            self.assertFalse(self.bocl.is_syntax_error(evaluated), expression)

    def test_evaluate_object_da_la_expresion_python_de_cada_objeto(self):
        ast, context = self.bocl.parse(
            self._constraint("Book", "self.pages > 200"), self.domain, self.om)

        # Sobre todos los objetos la conjunción falla (Book_2 cumple, Book_1 no).
        self.assertIs(self.bocl.evaluate(ast, self.om, context), False)

        ok_1, python_1 = self.bocl.evaluate_object(ast, self.om, context, self.objects["Book_1"])
        ok_2, python_2 = self.bocl.evaluate_object(ast, self.om, context, self.objects["Book_2"])
        self.assertEqual((ok_1, python_1), (False, "100 > 200"))
        self.assertEqual((ok_2, python_2), (True, "400 > 200"))


@requires_besser
class BoclReflexiveAssociationTest(unittest.TestCase):
    """Asociaciones de una clase consigo misma: un objeto no se ve a sí mismo por estar en el extremo navegado."""

    def setUp(self):
        self.bocl = Bocl()
        self.ident = Property(name="id", type=IntegerType)
        self.Person = Class(name="Person", attributes={self.ident})
        self.ends = {
            "parents": Property(name="parents", type=self.Person, multiplicity=Multiplicity(0, "*")),
            "children": Property(name="children", type=self.Person, multiplicity=Multiplicity(0, "*")),
            "spouse": Property(name="spouse", type=self.Person, multiplicity=Multiplicity(0, 1)),
            "spouse_of": Property(name="spouse_of", type=self.Person, multiplicity=Multiplicity(0, 1))}
        self.child_of = BinaryAssociation(name="is_child_of", ends={self.ends["parents"], self.ends["children"]})
        self.coupled = BinaryAssociation(name="is_coupled_with", ends={self.ends["spouse"], self.ends["spouse_of"]})
        self.domain = DomainModel(name="Family", types={self.Person}, associations={self.child_of, self.coupled})
        self.adam, self.eve = self._person("Adam_1", 0), self._person("Eve_1", 1)
        self.om = ObjectModel(name="om", objects={self.adam, self.eve})

    def _person(self, name, ident):
        return Object(name=name, classifier=self.Person, slots=[
            AttributeLink(attribute=self.ident, value=DataValue(classifier=IntegerType, value=ident))])

    def _link(self, association, **objects):
        Link(name=association.name, association=association, connections=[
            LinkEnd(name=f"{role}_end", association_end=self.ends[role], object=obj)
            for role, obj in objects.items()])

    def _evaluate(self, expression, obj):
        constraint = Constraint(name="c", context=self.Person, language="OCL",
                                expression=f"context Person inv c: {expression}")
        ast, context = self.bocl.parse(constraint, self.domain, self.om)
        return self.bocl.evaluate_object(ast, self.om, context, obj)[0]

    def test_un_progenitor_no_es_progenitor_de_si_mismo(self):
        self._link(self.child_of, children=self.adam, parents=self.eve)
        self.assertTrue(self._evaluate("self.parents->size() = 1", self.adam))
        self.assertTrue(self._evaluate("self.parents->size() = 0", self.eve))
        self.assertTrue(self._evaluate("self.children->size() = 1", self.eve))

    def test_matrimonio_mutuo(self):
        self._link(self.coupled, spouse_of=self.adam, spouse=self.eve)
        self._link(self.coupled, spouse_of=self.eve, spouse=self.adam)
        rule = "self.spouse->forAll(p | p.id = %d) and self.spouse->size() = 1"
        self.assertTrue(self._evaluate(rule % 1, self.adam))
        self.assertTrue(self._evaluate(rule % 0, self.eve))

    def test_un_objeto_enlazado_consigo_mismo_si_se_ve(self):
        self._link(self.child_of, children=self.adam, parents=self.adam)
        self.assertTrue(self._evaluate("self.parents->size() = 1", self.adam))


@requires_besser
class BoclDomainModelTest(unittest.TestCase):
    """El adaptador también construye el DomainModel de B-UML desde el JSON del editor."""

    def test_domain_model_de_un_caso_real(self):
        with open(os.path.join(ROOT, "caseStudies", "genealogy", "genealogy.json"), encoding="utf-8") as f:
            class_diagram = class_diagram_json(json.load(f))
        domain = Bocl().domain_model(class_diagram)

        self.assertTrue({"Person", "Man", "Woman", "Adam", "Eve"} <= {t.name for t in domain.types})
        self.assertTrue(any("inv" in c.expression for c in domain.constraints))


if __name__ == "__main__":
    unittest.main()
