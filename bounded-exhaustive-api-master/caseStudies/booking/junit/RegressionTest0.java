
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest0 {

  public static boolean debug = false;

  @Test
  public void test001() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test001"); }


    BookingStatus bookingStatus0 = BookingStatus.pending_payment;
    org.junit.Assert.assertTrue("'" + bookingStatus0 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus0.equals(BookingStatus.pending_payment));

  }

  @Test
  public void test002() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test002"); }


    BookingStatus bookingStatus0 = BookingStatus.confirmed;
    org.junit.Assert.assertTrue("'" + bookingStatus0 + "' != '" + BookingStatus.confirmed + "'", bookingStatus0.equals(BookingStatus.confirmed));

  }

  @Test
  public void test003() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test003"); }


    Employee employee5 = new Employee(1, "Messi", "Messi", "Messi", "Messi");

  }

  @Test
  public void test004() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test004"); }


    Guest guest5 = new Guest(1, "Messi", "Messi", "Messi", "Messi");

  }

  @Test
  public void test005() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test005"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);

  }

  @Test
  public void test006() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test006"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);

  }

  @Test
  public void test007() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test007"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");

  }

  @Test
  public void test008() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test008"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);

  }

  @Test
  public void test009() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test009"); }


    StayStatus stayStatus0 = StayStatus.not_arrived;
    org.junit.Assert.assertTrue("'" + stayStatus0 + "' != '" + StayStatus.not_arrived + "'", stayStatus0.equals(StayStatus.not_arrived));

  }

  @Test
  public void test010() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test010"); }


    StayStatus stayStatus0 = StayStatus.checked_in;
    org.junit.Assert.assertTrue("'" + stayStatus0 + "' != '" + StayStatus.checked_in + "'", stayStatus0.equals(StayStatus.checked_in));

  }

  @Test
  public void test011() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test011"); }


    java.time.LocalDate localDate3 = java.time.LocalDate.of(1, 1, 1);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate3);

  }

  @Test
  public void test012() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test012"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test013() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test013"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test014() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test014"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test015() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test015"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test016() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test016"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test017() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test017"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test018() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test018"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test019() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test019"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test020() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test020"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test021() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test021"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test022() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test022"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test023() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test023"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test024() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test024"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test025() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test025"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test026() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test026"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test027() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test027"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test028() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test028"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test029() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test029"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test030() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test030"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test031() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test031"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test032() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test032"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test033() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test033"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test034() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test034"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test035() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test035"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test036() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test036"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test037() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test037"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test038() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test038"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test039() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test039"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test040() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test040"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test041() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test041"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test042() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test042"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test043() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test043"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test044() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test044"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));

  }

  @Test
  public void test045() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test045"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));

  }

  @Test
  public void test046() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test046"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));

  }

  @Test
  public void test047() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test047"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));

  }

  @Test
  public void test048() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test048"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test049() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test049"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test050() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test050"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test051() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test051"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test052() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test052"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test053() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test053"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test054() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test054"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test055() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test055"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test056() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test056"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room23);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test057() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test057"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room23);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test058() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test058"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room23);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test059() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test059"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room23);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test060() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test060"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice17);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room23);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test061() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test061"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice17);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room23);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test062() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test062"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice17);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room23);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test063() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test063"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice17);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room23);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test064() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test064"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    boolean b20 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test065() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test065"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    boolean b20 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test066() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test066"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    boolean b20 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test067() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test067"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    boolean b20 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test068() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test068"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test069() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test069"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test070() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test070"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test071() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test071"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test072() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test072"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice17);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test073() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test073"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice17);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test074() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test074"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice17);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test075() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test075"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice17);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test076() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test076"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test077() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test077"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test078() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test078"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test079() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test079"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test080() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test080"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test081() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test081"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test082() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test082"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test083() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test083"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test084() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test084"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test085() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test085"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test086() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test086"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test087() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test087"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test088() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test088"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test089() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test089"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test090() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test090"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test091() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test091"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test092() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test092"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test093() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test093"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test094() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test094"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test095() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test095"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test096() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test096"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test097() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test097"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test098() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test098"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test099() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test099"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test100() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test100"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test101() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test101"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test102() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test102"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test103() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test103"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test104() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test104"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test105() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test105"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test106() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test106"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test107() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test107"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test108() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test108"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test109() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test109"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test110() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test110"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test111() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test111"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test112() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test112"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test113() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test113"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test114() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test114"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test115() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test115"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test116() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test116"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test117() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test117"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test118() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test118"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test119() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test119"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test120() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test120"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test121() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test121"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test122() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test122"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test123() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test123"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice22);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test124() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test124"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test125() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test125"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test126() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test126"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test127() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test127"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test128() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test128"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking18.setInvoice(invoice23);
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));

  }

  @Test
  public void test129() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test129"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking18.setInvoice(invoice23);
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));

  }

  @Test
  public void test130() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test130"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking18.setInvoice(invoice23);
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));

  }

  @Test
  public void test131() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test131"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking18.setInvoice(invoice23);
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));

  }

  @Test
  public void test132() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test132"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    Invoice invoice23 = new Invoice(1, 1, (float)1, false);
    booking18.setInvoice(invoice23);
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));

  }

  @Test
  public void test133() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test133"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    Invoice invoice23 = new Invoice(1, 1, (float)1, false);
    booking18.setInvoice(invoice23);
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));

  }

  @Test
  public void test134() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test134"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    Invoice invoice23 = new Invoice(1, 1, (float)1, false);
    booking18.setInvoice(invoice23);
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));

  }

  @Test
  public void test135() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test135"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    Invoice invoice23 = new Invoice(1, 1, (float)1, false);
    booking18.setInvoice(invoice23);
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));

  }

  @Test
  public void test136() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test136"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test137() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test137"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test138() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test138"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test139() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test139"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test140() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test140"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice22);
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test141() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test141"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice22);
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test142() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test142"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice22);
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test143() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test143"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice22);
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test144() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test144"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice22);
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test145() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test145"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice22);
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));

  }

  @Test
  public void test146() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test146"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice22);
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test147() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test147"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Invoice invoice22 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice22);
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));

  }

  @Test
  public void test148() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test148"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test149() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test149"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test150() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test150"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test151() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test151"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test152() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test152"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test153() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test153"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test154() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test154"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test155() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test155"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test156() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test156"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice18);
    Person person25 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test157() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test157"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice18);
    Person person25 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test158() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test158"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice18);
    Person person25 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test159() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test159"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice18);
    Person person25 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test160() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test160"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice18);
    Person person25 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test161() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test161"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice18);
    Person person25 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test162() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test162"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice18);
    Person person25 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test163() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test163"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice18 = new Invoice(1, 1, (float)1, false);
    booking12.setInvoice(invoice18);
    Person person25 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test164() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test164"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test165() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test165"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test166() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test166"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test167() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test167"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test168() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test168"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test169() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test169"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test170() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test170"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test171() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test171"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test172() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test172"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
    boolean b25 = booking17.generate_invoice();
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b25 == true);

  }

  @Test
  public void test173() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test173"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
    boolean b25 = booking17.generate_invoice();
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b25 == true);

  }

  @Test
  public void test174() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test174"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
    boolean b25 = booking17.generate_invoice();
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b25 == true);

  }

  @Test
  public void test175() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test175"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
    boolean b25 = booking17.generate_invoice();
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b25 == true);

  }

  @Test
  public void test176() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test176"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
    boolean b25 = booking17.generate_invoice();
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b25 == true);

  }

  @Test
  public void test177() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test177"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
    boolean b25 = booking17.generate_invoice();
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b25 == true);

  }

  @Test
  public void test178() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test178"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
    boolean b25 = booking17.generate_invoice();
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b25 == true);

  }

  @Test
  public void test179() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test179"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
    boolean b25 = booking17.generate_invoice();
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b25 == true);

  }

  @Test
  public void test180() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test180"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test181() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test181"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test182() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test182"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test183() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test183"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test184() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test184"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test185() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test185"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test186() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test186"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test187() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test187"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test188() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test188"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test189() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test189"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test190() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test190"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test191() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test191"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test192() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test192"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test193() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test193"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test194() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test194"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test195() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test195"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, false);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice23);
    invoice4.setBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test196() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test196"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice24 = new Invoice(1, 1, (float)1, true);
    booking18.setInvoice(invoice24);
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test197() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test197"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice24 = new Invoice(1, 1, (float)1, true);
    booking18.setInvoice(invoice24);
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test198() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test198"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice24 = new Invoice(1, 1, (float)1, true);
    booking18.setInvoice(invoice24);
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test199() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test199"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice24 = new Invoice(1, 1, (float)1, true);
    booking18.setInvoice(invoice24);
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test200() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test200"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice24 = new Invoice(1, 1, (float)1, false);
    booking18.setInvoice(invoice24);
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test201() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test201"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice24 = new Invoice(1, 1, (float)1, false);
    booking18.setInvoice(invoice24);
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test202() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test202"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice24 = new Invoice(1, 1, (float)1, false);
    booking18.setInvoice(invoice24);
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test203() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test203"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    java.time.LocalDate localDate10 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate14 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, localDate10, localDate14, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice24 = new Invoice(1, 1, (float)1, false);
    booking18.setInvoice(invoice24);
    person5.addBooking(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate14);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test204() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test204"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice23);
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test205() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test205"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice23);
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test206() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test206"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice23);
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test207() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test207"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking17.setInvoice(invoice23);
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test208() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test208"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice23);
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test209() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test209"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice23);
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test210() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test210"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice23);
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test211() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test211"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    java.time.LocalDate localDate9 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate13 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, localDate9, localDate13, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice23 = new Invoice(1, 1, (float)1, false);
    booking17.setInvoice(invoice23);
    room4.addBooking(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate13);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

}
