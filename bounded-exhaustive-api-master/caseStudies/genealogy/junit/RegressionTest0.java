
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest0 {

  public static boolean debug = false;

  @Test
  public void test01() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test01"); }


    Adam adam0 = new Adam();

  }

  @Test
  public void test02() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test02"); }


    Eve eve0 = new Eve();

  }

  @Test
  public void test03() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test03"); }


    Man man0 = new Man();

  }

  @Test
  public void test04() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test04"); }


    Woman woman0 = new Woman();

  }

  @Test
  public void test05() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test05"); }


    Adam adam0 = new Adam();
    Adam adam1 = new Adam();
    adam0.setSpouse((Person)adam1);

  }

  @Test
  public void test06() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test06"); }


    Eve eve0 = new Eve();
    Adam adam1 = new Adam();
    eve0.setSpouse((Person)adam1);

  }

  @Test
  public void test07() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test07"); }


    Man man0 = new Man();
    Adam adam1 = new Adam();
    man0.setSpouse((Person)adam1);

  }

  @Test
  public void test08() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test08"); }


    Woman woman0 = new Woman();
    Adam adam1 = new Adam();
    woman0.setSpouse((Person)adam1);

  }

  @Test
  public void test09() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test09"); }


    Eve eve0 = new Eve();
    Eve eve1 = new Eve();
    eve0.setSpouse((Person)eve1);

  }

  @Test
  public void test10() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test10"); }


    Man man0 = new Man();
    Eve eve1 = new Eve();
    man0.setSpouse((Person)eve1);

  }

  @Test
  public void test11() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test11"); }


    Woman woman0 = new Woman();
    Eve eve1 = new Eve();
    woman0.setSpouse((Person)eve1);

  }

  @Test
  public void test12() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test12"); }


    Man man0 = new Man();
    Man man1 = new Man();
    man0.setSpouse((Person)man1);

  }

  @Test
  public void test13() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test13"); }


    Woman woman0 = new Woman();
    Man man1 = new Man();
    woman0.setSpouse((Person)man1);

  }

  @Test
  public void test14() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test14"); }


    Woman woman0 = new Woman();
    Woman woman1 = new Woman();
    woman0.setSpouse((Person)woman1);

  }

}
