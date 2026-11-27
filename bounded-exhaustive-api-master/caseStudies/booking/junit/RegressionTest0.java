
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest0 {

  public static boolean debug = false;

  @Test
  public void test01() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test01"); }


    BookingStatus bookingStatus0 = BookingStatus.pending_payment;
    org.junit.Assert.assertTrue("'" + bookingStatus0 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus0.equals(BookingStatus.pending_payment));

  }

  @Test
  public void test02() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test02"); }


    BookingStatus bookingStatus0 = BookingStatus.confirmed;
    org.junit.Assert.assertTrue("'" + bookingStatus0 + "' != '" + BookingStatus.confirmed + "'", bookingStatus0.equals(BookingStatus.confirmed));

  }

  @Test
  public void test03() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test03"); }


    Employee employee5 = new Employee(1, "Messi", "Messi", "Messi", "Messi");

  }

  @Test
  public void test04() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test04"); }


    Employee employee5 = new Employee((-4), "Messi", "Messi", "Messi", "Messi");

  }

  @Test
  public void test05() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test05"); }


    Guest guest5 = new Guest(1, "Messi", "Messi", "Messi", "Messi");

  }

  @Test
  public void test06() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test06"); }


    Guest guest5 = new Guest((-4), "Messi", "Messi", "Messi", "Messi");

  }

  @Test
  public void test07() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test07"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);

  }

  @Test
  public void test08() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test08"); }


    Invoice invoice4 = new Invoice((-4), 1, (float)1, true);

  }

  @Test
  public void test09() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test09"); }


    Invoice invoice4 = new Invoice(1, (-4), (float)1, true);

  }

  @Test
  public void test10() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test10"); }


    Invoice invoice4 = new Invoice((-4), (-4), (float)1, true);

  }

  @Test
  public void test11() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test11"); }


    Invoice invoice4 = new Invoice(1, 1, (float)(-4), true);

  }

  @Test
  public void test12() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test12"); }


    Invoice invoice4 = new Invoice((-4), 1, (float)(-4), true);

  }

  @Test
  public void test13() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test13"); }


    Invoice invoice4 = new Invoice(1, (-4), (float)(-4), true);

  }

  @Test
  public void test14() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test14"); }


    Invoice invoice4 = new Invoice((-4), (-4), (float)(-4), true);

  }

  @Test
  public void test15() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test15"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);

  }

  @Test
  public void test16() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test16"); }


    Invoice invoice4 = new Invoice((-4), 1, (float)1, false);

  }

  @Test
  public void test17() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test17"); }


    Invoice invoice4 = new Invoice(1, (-4), (float)1, false);

  }

  @Test
  public void test18() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test18"); }


    Invoice invoice4 = new Invoice((-4), (-4), (float)1, false);

  }

  @Test
  public void test19() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test19"); }


    Invoice invoice4 = new Invoice(1, 1, (float)(-4), false);

  }

  @Test
  public void test20() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test20"); }


    Invoice invoice4 = new Invoice((-4), 1, (float)(-4), false);

  }

  @Test
  public void test21() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test21"); }


    Invoice invoice4 = new Invoice(1, (-4), (float)(-4), false);

  }

  @Test
  public void test22() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test22"); }


    Invoice invoice4 = new Invoice((-4), (-4), (float)(-4), false);

  }

  @Test
  public void test23() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test23"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");

  }

  @Test
  public void test24() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test24"); }


    Person person5 = new Person((-4), "Messi", "Messi", "Messi", "Messi");

  }

  @Test
  public void test25() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test25"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);

  }

  @Test
  public void test26() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test26"); }


    Room room4 = new Room((-4), 1, "Messi", (float)1);

  }

  @Test
  public void test27() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test27"); }


    Room room4 = new Room(1, (-4), "Messi", (float)1);

  }

  @Test
  public void test28() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test28"); }


    Room room4 = new Room((-4), (-4), "Messi", (float)1);

  }

  @Test
  public void test29() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test29"); }


    Room room4 = new Room(1, 1, "Messi", (float)(-4));

  }

  @Test
  public void test30() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test30"); }


    Room room4 = new Room((-4), 1, "Messi", (float)(-4));

  }

  @Test
  public void test31() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test31"); }


    Room room4 = new Room(1, (-4), "Messi", (float)(-4));

  }

  @Test
  public void test32() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test32"); }


    Room room4 = new Room((-4), (-4), "Messi", (float)(-4));

  }

  @Test
  public void test33() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test33"); }


    StayStatus stayStatus0 = StayStatus.not_arrived;
    org.junit.Assert.assertTrue("'" + stayStatus0 + "' != '" + StayStatus.not_arrived + "'", stayStatus0.equals(StayStatus.not_arrived));

  }

  @Test
  public void test34() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test34"); }


    StayStatus stayStatus0 = StayStatus.checked_in;
    org.junit.Assert.assertTrue("'" + stayStatus0 + "' != '" + StayStatus.checked_in + "'", stayStatus0.equals(StayStatus.checked_in));

  }

  @Test
  public void test35() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test35"); }


    java.time.LocalDate localDate3 = java.time.LocalDate.of(1, 1, 1);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate3);

  }

  @Test
  public void test36() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test36"); }


    java.time.LocalDate localDate3 = java.time.LocalDate.of((-4), 1, 1);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate3);

  }

}
