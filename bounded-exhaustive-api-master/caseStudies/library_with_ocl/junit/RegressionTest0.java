
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest0 {

  public static boolean debug = false;

  @Test
  public void test001() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test001"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");

  }

  @Test
  public void test002() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test002"); }


    Genre genre0 = Genre.Poetry;
    org.junit.Assert.assertTrue("'" + genre0 + "' != '" + Genre.Poetry + "'", genre0.equals(Genre.Poetry));

  }

  @Test
  public void test003() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test003"); }


    Genre genre0 = Genre.Thriller;
    org.junit.Assert.assertTrue("'" + genre0 + "' != '" + Genre.Thriller + "'", genre0.equals(Genre.Thriller));

  }

  @Test
  public void test004() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test004"); }


    java.time.LocalDate localDate3 = java.time.LocalDate.of(1, 1, 1);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate3);

  }

  @Test
  public void test005() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test005"); }


    java.time.LocalDate localDate3 = java.time.LocalDate.of((-1), 1, 1);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate3);

  }

  @Test
  public void test006() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test006"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);

  }

  @Test
  public void test007() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test007"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);

  }

  @Test
  public void test008() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test008"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, 1, (float)1, localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test009() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test009"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), 1, (float)1, localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test010() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test010"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, (-1), (float)1, localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test011() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test011"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), (-1), (float)1, localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test012() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test012"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, 1, (float)(-1), localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test013() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test013"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), 1, (float)(-1), localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test014() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test014"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, (-1), (float)(-1), localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test015() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test015"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), (-1), (float)(-1), localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test016() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test016"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, 1, (float)1, localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test017() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test017"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), 1, (float)1, localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test018() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test018"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, (-1), (float)1, localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test019() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test019"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), (-1), (float)1, localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test020() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test020"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, 1, (float)(-1), localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test021() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test021"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), 1, (float)(-1), localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test022() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test022"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, (-1), (float)(-1), localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test023() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test023"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), (-1), (float)(-1), localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test024() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test024"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, 1, (float)1, localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test025() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test025"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), 1, (float)1, localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test026() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test026"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, (-1), (float)1, localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test027() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test027"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), (-1), (float)1, localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test028() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test028"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, 1, (float)(-1), localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test029() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test029"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), 1, (float)(-1), localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test030() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test030"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, (-1), (float)(-1), localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test031() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test031"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), (-1), (float)(-1), localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test032() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test032"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, 1, (float)1, localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test033() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test033"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), 1, (float)1, localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test034() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test034"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, (-1), (float)1, localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test035() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test035"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), (-1), (float)1, localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test036() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test036"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, 1, (float)(-1), localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test037() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test037"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), 1, (float)(-1), localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test038() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test038"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, (-1), (float)(-1), localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test039() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test039"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), (-1), (float)(-1), localDate7, genre8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test040() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test040"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", 1, 1, (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test041() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test041"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", 1, 1, (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test042() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test042"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", (-1), 1, (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test043() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test043"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", (-1), 1, (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test044() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test044"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", 1, (-1), (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test045() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test045"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", 1, (-1), (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test046() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test046"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", (-1), (-1), (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test047() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test047"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", (-1), (-1), (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test048() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test048"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", 1, 1, (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test049() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test049"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", 1, 1, (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test050() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test050"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", (-1), 1, (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test051() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test051"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", (-1), 1, (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test052() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test052"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", 1, (-1), (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test053() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test053"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", 1, (-1), (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test054() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test054"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", (-1), (-1), (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test055() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test055"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", (-1), (-1), (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test056() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test056"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", 1, 1, (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test057() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test057"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", 1, 1, (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test058() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test058"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", (-1), 1, (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test059() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test059"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", (-1), 1, (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test060() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test060"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", 1, (-1), (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test061() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test061"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", 1, (-1), (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test062() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test062"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", (-1), (-1), (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test063() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test063"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", (-1), (-1), (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test064() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test064"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", 1, 1, (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test065() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test065"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", 1, 1, (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test066() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test066"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", (-1), 1, (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test067() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test067"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", (-1), 1, (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test068() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test068"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", 1, (-1), (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test069() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test069"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", 1, (-1), (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test070() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test070"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", (-1), (-1), (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test071() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test071"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Poetry;
    Book book15 = new Book("Messi", (-1), (-1), (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Poetry + "'", genre14.equals(Genre.Poetry));

  }

  @Test
  public void test072() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test072"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", 1, 1, (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test073() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test073"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", 1, 1, (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test074() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test074"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", (-1), 1, (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test075() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test075"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", (-1), 1, (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test076() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test076"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", 1, (-1), (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test077() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test077"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", 1, (-1), (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test078() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test078"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", (-1), (-1), (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test079() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test079"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", (-1), (-1), (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test080() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test080"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", 1, 1, (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test081() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test081"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", 1, 1, (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test082() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test082"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", (-1), 1, (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test083() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test083"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", (-1), 1, (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test084() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test084"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", 1, (-1), (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test085() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test085"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", 1, (-1), (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test086() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test086"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", (-1), (-1), (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test087() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test087"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", (-1), (-1), (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test088() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test088"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", 1, 1, (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test089() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test089"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", 1, 1, (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test090() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test090"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", (-1), 1, (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test091() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test091"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", (-1), 1, (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test092() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test092"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", 1, (-1), (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test093() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test093"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", 1, (-1), (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test094() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test094"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", (-1), (-1), (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test095() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test095"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", (-1), (-1), (float)1, localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test096() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test096"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", 1, 1, (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test097() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test097"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", 1, 1, (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test098() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test098"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", (-1), 1, (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test099() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test099"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", (-1), 1, (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test100() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test100"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", 1, (-1), (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test101() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test101"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", 1, (-1), (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test102() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test102"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", (-1), (-1), (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test103() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test103"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of((-1), 1, 1);
    Author author5 = new Author("Messi", localDate4);
    java.time.LocalDate localDate13 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre14 = Genre.Thriller;
    Book book15 = new Book("Messi", (-1), (-1), (float)(-1), localDate13, genre14);
    author5.addBook(book15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + genre14 + "' != '" + Genre.Thriller + "'", genre14.equals(Genre.Thriller));

  }

  @Test
  public void test104() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test104"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, 1, (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test105() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test105"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), 1, (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test106() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test106"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, (-1), (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test107() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test107"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), (-1), (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test108() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test108"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, 1, (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test109() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test109"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), 1, (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test110() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test110"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, (-1), (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test111() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test111"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), (-1), (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test112() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test112"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, 1, (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test113() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test113"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), 1, (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test114() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test114"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, (-1), (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test115() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test115"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), (-1), (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test116() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test116"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, 1, (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test117() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test117"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), 1, (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test118() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test118"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, (-1), (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test119() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test119"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), (-1), (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test120() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test120"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, 1, (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test121() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test121"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), 1, (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test122() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test122"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, (-1), (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test123() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test123"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), (-1), (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test124() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test124"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, 1, (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test125() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test125"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), 1, (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test126() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test126"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, (-1), (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test127() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test127"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), (-1), (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test128() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test128"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, 1, (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test129() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test129"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), 1, (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test130() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test130"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, (-1), (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test131() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test131"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), (-1), (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test132() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test132"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, 1, (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test133() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test133"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), 1, (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test134() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test134"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, (-1), (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test135() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test135"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), (-1), (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test136() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test136"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, 1, (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test137() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test137"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), 1, (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test138() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test138"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, (-1), (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test139() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test139"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), (-1), (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test140() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test140"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, 1, (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test141() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test141"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), 1, (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test142() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test142"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, (-1), (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test143() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test143"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), (-1), (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test144() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test144"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, 1, (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test145() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test145"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), 1, (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test146() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test146"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, (-1), (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test147() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test147"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), (-1), (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test148() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test148"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, 1, (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test149() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test149"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), 1, (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test150() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test150"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, (-1), (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test151() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test151"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), (-1), (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test152() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test152"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, 1, (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test153() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test153"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), 1, (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test154() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test154"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, (-1), (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test155() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test155"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), (-1), (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test156() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test156"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, 1, (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test157() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test157"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), 1, (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test158() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test158"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, (-1), (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test159() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test159"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), (-1), (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test160() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test160"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, 1, (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test161() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test161"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), 1, (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test162() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test162"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, (-1), (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test163() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test163"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), (-1), (float)1, localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test164() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test164"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, 1, (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test165() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test165"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), 1, (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test166() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test166"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, (-1), (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test167() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test167"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), (-1), (float)(-1), localDate7, genre8);
    java.time.LocalDate localDate14 = java.time.LocalDate.of((-1), 1, 1);
    Author author15 = new Author("Messi", localDate14);
    book9.addAuthor(author15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);

  }

  @Test
  public void test168() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test168"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, 1, (float)1, localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test169() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test169"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), 1, (float)1, localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test170() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test170"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, (-1), (float)1, localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test171() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test171"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), (-1), (float)1, localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test172() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test172"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, 1, (float)(-1), localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test173() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test173"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), 1, (float)(-1), localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test174() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test174"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, (-1), (float)(-1), localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test175() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test175"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), (-1), (float)(-1), localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test176() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test176"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, 1, (float)1, localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test177() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test177"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), 1, (float)1, localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test178() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test178"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, (-1), (float)1, localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test179() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test179"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), (-1), (float)1, localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test180() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test180"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, 1, (float)(-1), localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test181() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test181"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), 1, (float)(-1), localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test182() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test182"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", 1, (-1), (float)(-1), localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test183() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test183"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Poetry;
    Book book9 = new Book("Messi", (-1), (-1), (float)(-1), localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Poetry + "'", genre8.equals(Genre.Poetry));

  }

  @Test
  public void test184() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test184"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, 1, (float)1, localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test185() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test185"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), 1, (float)1, localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test186() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test186"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, (-1), (float)1, localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test187() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test187"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), (-1), (float)1, localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test188() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test188"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, 1, (float)(-1), localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test189() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test189"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), 1, (float)(-1), localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test190() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test190"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, (-1), (float)(-1), localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test191() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test191"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of(1, 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), (-1), (float)(-1), localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test192() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test192"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, 1, (float)1, localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test193() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test193"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), 1, (float)1, localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test194() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test194"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, (-1), (float)1, localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test195() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test195"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), (-1), (float)1, localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test196() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test196"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, 1, (float)(-1), localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test197() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test197"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), 1, (float)(-1), localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test198() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test198"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", 1, (-1), (float)(-1), localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test199() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test199"); }


    java.time.LocalDate localDate7 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre8 = Genre.Thriller;
    Book book9 = new Book("Messi", (-1), (-1), (float)(-1), localDate7, genre8);
    Library library14 = new Library("Messi", "Messi", "Messi", "Messi");
    book9.addLibrary(library14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate7);
    org.junit.Assert.assertTrue("'" + genre8 + "' != '" + Genre.Thriller + "'", genre8.equals(Genre.Thriller));

  }

  @Test
  public void test200() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test200"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of(1, 1, 1);
    Genre genre13 = Genre.Poetry;
    Book book14 = new Book("Messi", 1, 1, (float)1, localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Poetry + "'", genre13.equals(Genre.Poetry));

  }

  @Test
  public void test201() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test201"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of(1, 1, 1);
    Genre genre13 = Genre.Poetry;
    Book book14 = new Book("Messi", (-1), 1, (float)1, localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Poetry + "'", genre13.equals(Genre.Poetry));

  }

  @Test
  public void test202() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test202"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of(1, 1, 1);
    Genre genre13 = Genre.Poetry;
    Book book14 = new Book("Messi", 1, (-1), (float)1, localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Poetry + "'", genre13.equals(Genre.Poetry));

  }

  @Test
  public void test203() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test203"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of(1, 1, 1);
    Genre genre13 = Genre.Poetry;
    Book book14 = new Book("Messi", (-1), (-1), (float)1, localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Poetry + "'", genre13.equals(Genre.Poetry));

  }

  @Test
  public void test204() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test204"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of(1, 1, 1);
    Genre genre13 = Genre.Poetry;
    Book book14 = new Book("Messi", 1, 1, (float)(-1), localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Poetry + "'", genre13.equals(Genre.Poetry));

  }

  @Test
  public void test205() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test205"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of(1, 1, 1);
    Genre genre13 = Genre.Poetry;
    Book book14 = new Book("Messi", (-1), 1, (float)(-1), localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Poetry + "'", genre13.equals(Genre.Poetry));

  }

  @Test
  public void test206() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test206"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of(1, 1, 1);
    Genre genre13 = Genre.Poetry;
    Book book14 = new Book("Messi", 1, (-1), (float)(-1), localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Poetry + "'", genre13.equals(Genre.Poetry));

  }

  @Test
  public void test207() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test207"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of(1, 1, 1);
    Genre genre13 = Genre.Poetry;
    Book book14 = new Book("Messi", (-1), (-1), (float)(-1), localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Poetry + "'", genre13.equals(Genre.Poetry));

  }

  @Test
  public void test208() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test208"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre13 = Genre.Poetry;
    Book book14 = new Book("Messi", 1, 1, (float)1, localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Poetry + "'", genre13.equals(Genre.Poetry));

  }

  @Test
  public void test209() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test209"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre13 = Genre.Poetry;
    Book book14 = new Book("Messi", (-1), 1, (float)1, localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Poetry + "'", genre13.equals(Genre.Poetry));

  }

  @Test
  public void test210() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test210"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre13 = Genre.Poetry;
    Book book14 = new Book("Messi", 1, (-1), (float)1, localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Poetry + "'", genre13.equals(Genre.Poetry));

  }

  @Test
  public void test211() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test211"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre13 = Genre.Poetry;
    Book book14 = new Book("Messi", (-1), (-1), (float)1, localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Poetry + "'", genre13.equals(Genre.Poetry));

  }

  @Test
  public void test212() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test212"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre13 = Genre.Poetry;
    Book book14 = new Book("Messi", 1, 1, (float)(-1), localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Poetry + "'", genre13.equals(Genre.Poetry));

  }

  @Test
  public void test213() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test213"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre13 = Genre.Poetry;
    Book book14 = new Book("Messi", (-1), 1, (float)(-1), localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Poetry + "'", genre13.equals(Genre.Poetry));

  }

  @Test
  public void test214() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test214"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre13 = Genre.Poetry;
    Book book14 = new Book("Messi", 1, (-1), (float)(-1), localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Poetry + "'", genre13.equals(Genre.Poetry));

  }

  @Test
  public void test215() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test215"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre13 = Genre.Poetry;
    Book book14 = new Book("Messi", (-1), (-1), (float)(-1), localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Poetry + "'", genre13.equals(Genre.Poetry));

  }

  @Test
  public void test216() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test216"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of(1, 1, 1);
    Genre genre13 = Genre.Thriller;
    Book book14 = new Book("Messi", 1, 1, (float)1, localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Thriller + "'", genre13.equals(Genre.Thriller));

  }

  @Test
  public void test217() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test217"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of(1, 1, 1);
    Genre genre13 = Genre.Thriller;
    Book book14 = new Book("Messi", (-1), 1, (float)1, localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Thriller + "'", genre13.equals(Genre.Thriller));

  }

  @Test
  public void test218() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test218"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of(1, 1, 1);
    Genre genre13 = Genre.Thriller;
    Book book14 = new Book("Messi", 1, (-1), (float)1, localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Thriller + "'", genre13.equals(Genre.Thriller));

  }

  @Test
  public void test219() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test219"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of(1, 1, 1);
    Genre genre13 = Genre.Thriller;
    Book book14 = new Book("Messi", (-1), (-1), (float)1, localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Thriller + "'", genre13.equals(Genre.Thriller));

  }

  @Test
  public void test220() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test220"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of(1, 1, 1);
    Genre genre13 = Genre.Thriller;
    Book book14 = new Book("Messi", 1, 1, (float)(-1), localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Thriller + "'", genre13.equals(Genre.Thriller));

  }

  @Test
  public void test221() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test221"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of(1, 1, 1);
    Genre genre13 = Genre.Thriller;
    Book book14 = new Book("Messi", (-1), 1, (float)(-1), localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Thriller + "'", genre13.equals(Genre.Thriller));

  }

  @Test
  public void test222() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test222"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of(1, 1, 1);
    Genre genre13 = Genre.Thriller;
    Book book14 = new Book("Messi", 1, (-1), (float)(-1), localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Thriller + "'", genre13.equals(Genre.Thriller));

  }

  @Test
  public void test223() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test223"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of(1, 1, 1);
    Genre genre13 = Genre.Thriller;
    Book book14 = new Book("Messi", (-1), (-1), (float)(-1), localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Thriller + "'", genre13.equals(Genre.Thriller));

  }

  @Test
  public void test224() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test224"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre13 = Genre.Thriller;
    Book book14 = new Book("Messi", 1, 1, (float)1, localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Thriller + "'", genre13.equals(Genre.Thriller));

  }

  @Test
  public void test225() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test225"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre13 = Genre.Thriller;
    Book book14 = new Book("Messi", (-1), 1, (float)1, localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Thriller + "'", genre13.equals(Genre.Thriller));

  }

  @Test
  public void test226() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test226"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre13 = Genre.Thriller;
    Book book14 = new Book("Messi", 1, (-1), (float)1, localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Thriller + "'", genre13.equals(Genre.Thriller));

  }

  @Test
  public void test227() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test227"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre13 = Genre.Thriller;
    Book book14 = new Book("Messi", (-1), (-1), (float)1, localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Thriller + "'", genre13.equals(Genre.Thriller));

  }

  @Test
  public void test228() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test228"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre13 = Genre.Thriller;
    Book book14 = new Book("Messi", 1, 1, (float)(-1), localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Thriller + "'", genre13.equals(Genre.Thriller));

  }

  @Test
  public void test229() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test229"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre13 = Genre.Thriller;
    Book book14 = new Book("Messi", (-1), 1, (float)(-1), localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Thriller + "'", genre13.equals(Genre.Thriller));

  }

  @Test
  public void test230() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test230"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre13 = Genre.Thriller;
    Book book14 = new Book("Messi", 1, (-1), (float)(-1), localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Thriller + "'", genre13.equals(Genre.Thriller));

  }

  @Test
  public void test231() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test231"); }


    Library library4 = new Library("Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate12 = java.time.LocalDate.of((-1), 1, 1);
    Genre genre13 = Genre.Thriller;
    Book book14 = new Book("Messi", (-1), (-1), (float)(-1), localDate12, genre13);
    library4.addBook(book14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate12);
    org.junit.Assert.assertTrue("'" + genre13 + "' != '" + Genre.Thriller + "'", genre13.equals(Genre.Thriller));

  }

}
