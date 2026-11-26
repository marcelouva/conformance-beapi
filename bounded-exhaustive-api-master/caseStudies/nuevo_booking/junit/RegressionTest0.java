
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


    BookingStatus bookingStatus0 = BookingStatus.canceled;
    org.junit.Assert.assertTrue("'" + bookingStatus0 + "' != '" + BookingStatus.canceled + "'", bookingStatus0.equals(BookingStatus.canceled));

  }

  @Test
  public void test004() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test004"); }


    Employee employee5 = new Employee(1, "Messi", "Messi", "Messi", "Messi");

  }

  @Test
  public void test005() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test005"); }


    Guest guest5 = new Guest(1, "Messi", "Messi", "Messi", "Messi");

  }

  @Test
  public void test006() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test006"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);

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


    StayStatus stayStatus0 = StayStatus.checked_out;
    org.junit.Assert.assertTrue("'" + stayStatus0 + "' != '" + StayStatus.checked_out + "'", stayStatus0.equals(StayStatus.checked_out));

  }

  @Test
  public void test012() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test012"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));

  }

  @Test
  public void test013() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test013"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));

  }

  @Test
  public void test014() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test014"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));

  }

  @Test
  public void test015() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test015"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));

  }

  @Test
  public void test016() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test016"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));

  }

  @Test
  public void test017() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test017"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));

  }

  @Test
  public void test018() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test018"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));

  }

  @Test
  public void test019() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test019"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));

  }

  @Test
  public void test020() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test020"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));

  }

  @Test
  public void test021() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test021"); }


    Employee employee5 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    java.util.List<Booking> list_booking6 = employee5.getBookings();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking6);

  }

  @Test
  public void test022() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test022"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    java.time.LocalDate localDate5 = invoice4.getIssued_date();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate5);

  }

  @Test
  public void test023() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test023"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Room room11 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room11);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));

  }

  @Test
  public void test024() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test024"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Room room11 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room11);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));

  }

  @Test
  public void test025() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test025"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Room room11 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room11);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));

  }

  @Test
  public void test026() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test026"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Room room11 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room11);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));

  }

  @Test
  public void test027() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test027"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Room room11 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room11);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));

  }

  @Test
  public void test028() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test028"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Room room11 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room11);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));

  }

  @Test
  public void test029() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test029"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Room room11 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room11);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));

  }

  @Test
  public void test030() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test030"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Room room11 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room11);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));

  }

  @Test
  public void test031() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test031"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Room room11 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room11);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));

  }

  @Test
  public void test032() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test032"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    float f7 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f7 == 0.0f);

  }

  @Test
  public void test033() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test033"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    float f7 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f7 == 0.0f);

  }

  @Test
  public void test034() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test034"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    float f7 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f7 == 0.0f);

  }

  @Test
  public void test035() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test035"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    float f7 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f7 == 0.0f);

  }

  @Test
  public void test036() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test036"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    float f7 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f7 == 0.0f);

  }

  @Test
  public void test037() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test037"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    float f7 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f7 == 0.0f);

  }

  @Test
  public void test038() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test038"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    float f7 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f7 == 0.0f);

  }

  @Test
  public void test039() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test039"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    float f7 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f7 == 0.0f);

  }

  @Test
  public void test040() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test040"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    float f7 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f7 == 0.0f);

  }

  @Test
  public void test041() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test041"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test042() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test042"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test043() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test043"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test044() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test044"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test045() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test045"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test046() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test046"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test047() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test047"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test048() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test048"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test049() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test049"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test050() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test050"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));

  }

  @Test
  public void test051() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test051"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));

  }

  @Test
  public void test052() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test052"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));

  }

  @Test
  public void test053() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test053"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));

  }

  @Test
  public void test054() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test054"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));

  }

  @Test
  public void test055() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test055"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));

  }

  @Test
  public void test056() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test056"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));

  }

  @Test
  public void test057() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test057"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));

  }

  @Test
  public void test058() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test058"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));

  }

  @Test
  public void test059() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test059"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));

  }

  @Test
  public void test060() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test060"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));

  }

  @Test
  public void test061() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test061"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));

  }

  @Test
  public void test062() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test062"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));

  }

  @Test
  public void test063() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test063"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));

  }

  @Test
  public void test064() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test064"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));

  }

  @Test
  public void test065() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test065"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));

  }

  @Test
  public void test066() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test066"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));

  }

  @Test
  public void test067() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test067"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));

  }

  @Test
  public void test068() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test068"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test069() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test069"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test070() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test070"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test071() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test071"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test072() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test072"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test073() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test073"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test074() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test074"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test075() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test075"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test076() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test076"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test077() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test077"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test078() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test078"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test079() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test079"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test080() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test080"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test081() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test081"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test082() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test082"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test083() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test083"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));

  }

  @Test
  public void test084() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test084"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));

  }

  @Test
  public void test085() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test085"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));

  }

  @Test
  public void test086() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test086"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test087() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test087"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test088() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test088"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test089() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test089"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test090() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test090"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test091() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test091"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test092() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test092"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test093() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test093"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test094() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test094"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test095() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test095"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    float f7 = booking6.calculate_price();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f7 == 0.0f);

  }

  @Test
  public void test096() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test096"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    float f7 = booking6.calculate_price();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f7 == 0.0f);

  }

  @Test
  public void test097() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test097"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    float f7 = booking6.calculate_price();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f7 == 0.0f);

  }

  @Test
  public void test098() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test098"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    float f7 = booking6.calculate_price();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f7 == 0.0f);

  }

  @Test
  public void test099() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test099"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    float f7 = booking6.calculate_price();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f7 == 0.0f);

  }

  @Test
  public void test100() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test100"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    float f7 = booking6.calculate_price();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f7 == 0.0f);

  }

  @Test
  public void test101() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test101"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    float f7 = booking6.calculate_price();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f7 == 0.0f);

  }

  @Test
  public void test102() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test102"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    float f7 = booking6.calculate_price();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f7 == 0.0f);

  }

  @Test
  public void test103() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test103"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    float f7 = booking6.calculate_price();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f7 == 0.0f);

  }

  @Test
  public void test104() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test104"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test105() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test105"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test106() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test106"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test107() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test107"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test108() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test108"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test109() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test109"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test110() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test110"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test111() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test111"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test112() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test112"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test113() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test113"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room17);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));

  }

  @Test
  public void test114() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test114"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room17);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));

  }

  @Test
  public void test115() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test115"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room17);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));

  }

  @Test
  public void test116() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test116"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room17);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));

  }

  @Test
  public void test117() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test117"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room17);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));

  }

  @Test
  public void test118() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test118"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room17);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));

  }

  @Test
  public void test119() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test119"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room17);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));

  }

  @Test
  public void test120() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test120"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room17);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));

  }

  @Test
  public void test121() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test121"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room17);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));

  }

  @Test
  public void test122() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test122"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    float f14 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f14 == 0.0f);

  }

  @Test
  public void test123() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test123"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    float f14 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f14 == 0.0f);

  }

  @Test
  public void test124() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test124"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    float f14 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f14 == 0.0f);

  }

  @Test
  public void test125() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test125"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    float f14 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f14 == 0.0f);

  }

  @Test
  public void test126() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test126"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    float f14 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f14 == 0.0f);

  }

  @Test
  public void test127() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test127"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    float f14 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f14 == 0.0f);

  }

  @Test
  public void test128() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test128"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    float f14 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f14 == 0.0f);

  }

  @Test
  public void test129() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test129"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    float f14 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f14 == 0.0f);

  }

  @Test
  public void test130() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test130"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    float f14 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f14 == 0.0f);

  }

  @Test
  public void test131() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test131"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    float f13 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test132() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test132"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    float f13 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test133() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test133"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    float f13 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test134() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test134"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    float f13 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test135() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test135"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    float f13 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test136() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test136"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    float f13 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test137() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test137"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    float f13 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test138() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test138"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    float f13 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test139() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test139"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    float f13 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test140() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test140"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);

  }

  @Test
  public void test141() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test141"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);

  }

  @Test
  public void test142() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test142"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);

  }

  @Test
  public void test143() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test143"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);

  }

  @Test
  public void test144() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test144"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);

  }

  @Test
  public void test145() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test145"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);

  }

  @Test
  public void test146() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test146"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);

  }

  @Test
  public void test147() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test147"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);

  }

  @Test
  public void test148() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test148"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);

  }

  @Test
  public void test149() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test149"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test150() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test150"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test151() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test151"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test152() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test152"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test153() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test153"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test154() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test154"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test155() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test155"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test156() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test156"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test157() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test157"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test158() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test158"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Room room11 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room11);
    java.util.List<Room> list_room13 = booking6.getRooms();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_room13);

  }

  @Test
  public void test159() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test159"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));

  }

  @Test
  public void test160() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test160"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));

  }

  @Test
  public void test161() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test161"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));

  }

  @Test
  public void test162() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test162"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));

  }

  @Test
  public void test163() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test163"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));

  }

  @Test
  public void test164() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test164"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));

  }

  @Test
  public void test165() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test165"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));

  }

  @Test
  public void test166() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test166"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));

  }

  @Test
  public void test167() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test167"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));

  }

  @Test
  public void test168() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test168"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test169() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test169"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test170() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test170"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test171() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test171"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test172() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test172"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test173() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test173"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test174() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test174"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test175() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test175"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test176() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test176"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test177() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test177"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking14 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking14);

  }

  @Test
  public void test178() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test178"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking14 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking14);

  }

  @Test
  public void test179() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test179"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking14 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking14);

  }

  @Test
  public void test180() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test180"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking14 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking14);

  }

  @Test
  public void test181() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test181"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking14 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking14);

  }

  @Test
  public void test182() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test182"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking14 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking14);

  }

  @Test
  public void test183() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test183"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking14 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking14);

  }

  @Test
  public void test184() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test184"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking14 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking14);

  }

  @Test
  public void test185() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test185"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking14 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking14);

  }

  @Test
  public void test186() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test186"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Room room16 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room16);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test187() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test187"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Room room16 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room16);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test188() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test188"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Room room16 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room16);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test189() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test189"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Room room16 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room16);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test190() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test190"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Room room16 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room16);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test191() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test191"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Room room16 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room16);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test192() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test192"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Room room16 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room16);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test193() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test193"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Room room16 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room16);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test194() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test194"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Room room16 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room16);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test195() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test195"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test196() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test196"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test197() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test197"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test198() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test198"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test199() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test199"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test200() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test200"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test201() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test201"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test202() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test202"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test203() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test203"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test204() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test204"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test205() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test205"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test206() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test206"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test207() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test207"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test208() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test208"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test209() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test209"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test210() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test210"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test211() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test211"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test212() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test212"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test213() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test213"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Person person17 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test214() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test214"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Person person17 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test215() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test215"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Person person17 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test216() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test216"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Person person17 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test217() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test217"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Person person17 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test218() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test218"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Person person17 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test219() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test219"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Person person17 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test220() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test220"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Person person17 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test221() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test221"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Person person17 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test222() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test222"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test223() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test223"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test224() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test224"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test225() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test225"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test226() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test226"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test227() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test227"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test228() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test228"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test229() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test229"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test230() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test230"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test231() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test231"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    float f13 = booking12.calculate_price();
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test232() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test232"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    float f13 = booking12.calculate_price();
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test233() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test233"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    float f13 = booking12.calculate_price();
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test234() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test234"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    float f13 = booking12.calculate_price();
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test235() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test235"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    float f13 = booking12.calculate_price();
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test236() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test236"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    float f13 = booking12.calculate_price();
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test237() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test237"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    float f13 = booking12.calculate_price();
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test238() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test238"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    float f13 = booking12.calculate_price();
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test239() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test239"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    float f13 = booking12.calculate_price();
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test240() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test240"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test241() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test241"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test242() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test242"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test243() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test243"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test244() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test244"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test245() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test245"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test246() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test246"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test247() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test247"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test248() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test248"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test249() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test249"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test250() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test250"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test251() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test251"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test252() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test252"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test253() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test253"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test254() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test254"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test255() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test255"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));

  }

  @Test
  public void test256() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test256"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));

  }

  @Test
  public void test257() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test257"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    person5.addBooking(booking12);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));

  }

  @Test
  public void test258() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test258"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test259() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test259"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test260() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test260"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test261() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test261"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test262() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test262"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test263() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test263"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test264() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test264"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test265() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test265"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test266() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test266"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test267() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test267"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test268() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test268"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test269() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test269"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test270() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test270"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test271() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test271"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test272() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test272"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test273() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test273"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test274() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test274"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test275() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test275"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test276() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test276"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test277() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test277"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test278() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test278"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test279() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test279"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test280() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test280"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test281() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test281"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test282() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test282"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test283() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test283"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test284() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test284"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    room4.addBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test285() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test285"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    float f13 = booking6.calculate_price();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test286() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test286"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    float f13 = booking6.calculate_price();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test287() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test287"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    float f13 = booking6.calculate_price();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test288() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test288"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    float f13 = booking6.calculate_price();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test289() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test289"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    float f13 = booking6.calculate_price();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test290() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test290"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    float f13 = booking6.calculate_price();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test291() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test291"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    float f13 = booking6.calculate_price();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test292() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test292"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    float f13 = booking6.calculate_price();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test293() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test293"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    float f13 = booking6.calculate_price();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);

  }

  @Test
  public void test294() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test294"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test295() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test295"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test296() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test296"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test297() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test297"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test298() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test298"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test299() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test299"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test300() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test300"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test301() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test301"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test302() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test302"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test303() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test303"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person18);
    float f20 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f20 == 0.0f);

  }

  @Test
  public void test304() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test304"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person18);
    float f20 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f20 == 0.0f);

  }

  @Test
  public void test305() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test305"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person18);
    float f20 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f20 == 0.0f);

  }

  @Test
  public void test306() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test306"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person18);
    float f20 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f20 == 0.0f);

  }

  @Test
  public void test307() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test307"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person18);
    float f20 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f20 == 0.0f);

  }

  @Test
  public void test308() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test308"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person18);
    float f20 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f20 == 0.0f);

  }

  @Test
  public void test309() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test309"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person18);
    float f20 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f20 == 0.0f);

  }

  @Test
  public void test310() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test310"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person18);
    float f20 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f20 == 0.0f);

  }

  @Test
  public void test311() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test311"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Invoice invoice11 = new Invoice(1, 1, (float)1, true);
    booking6.setInvoice(invoice11);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person18);
    float f20 = booking6.calculate_price();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f20 == 0.0f);

  }

  @Test
  public void test312() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test312"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test313() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test313"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test314() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test314"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test315() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test315"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test316() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test316"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test317() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test317"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test318() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test318"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test319() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test319"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test320() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test320"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test321() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test321"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test322() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test322"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test323() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test323"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test324() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test324"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test325() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test325"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test326() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test326"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test327() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test327"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test328() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test328"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test329() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test329"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test330() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test330"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test331() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test331"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test332() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test332"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test333() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test333"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test334() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test334"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test335() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test335"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test336() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test336"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test337() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test337"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test338() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test338"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test339() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test339"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test340() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test340"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test341() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test341"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test342() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test342"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test343() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test343"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test344() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test344"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test345() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test345"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test346() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test346"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test347() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test347"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);

  }

  @Test
  public void test348() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test348"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    float f13 = booking12.calculate_price();
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking15 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking15);

  }

  @Test
  public void test349() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test349"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    float f13 = booking12.calculate_price();
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking15 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking15);

  }

  @Test
  public void test350() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test350"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    float f13 = booking12.calculate_price();
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking15 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking15);

  }

  @Test
  public void test351() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test351"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    float f13 = booking12.calculate_price();
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking15 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking15);

  }

  @Test
  public void test352() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test352"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    float f13 = booking12.calculate_price();
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking15 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking15);

  }

  @Test
  public void test353() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test353"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    float f13 = booking12.calculate_price();
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking15 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking15);

  }

  @Test
  public void test354() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test354"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    float f13 = booking12.calculate_price();
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking15 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking15);

  }

  @Test
  public void test355() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test355"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    float f13 = booking12.calculate_price();
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking15 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking15);

  }

  @Test
  public void test356() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test356"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    float f13 = booking12.calculate_price();
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking15 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f13 == 0.0f);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking15);

  }

  @Test
  public void test357() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test357"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking15 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking15);

  }

  @Test
  public void test358() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test358"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking15 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking15);

  }

  @Test
  public void test359() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test359"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking15 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking15);

  }

  @Test
  public void test360() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test360"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking15 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking15);

  }

  @Test
  public void test361() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test361"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking15 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking15);

  }

  @Test
  public void test362() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test362"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking15 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking15);

  }

  @Test
  public void test363() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test363"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking15 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking15);

  }

  @Test
  public void test364() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test364"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking15 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking15);

  }

  @Test
  public void test365() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test365"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking15 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking15);

  }

  @Test
  public void test366() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test366"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking20 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking20);

  }

  @Test
  public void test367() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test367"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking20 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking20);

  }

  @Test
  public void test368() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test368"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking20 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking20);

  }

  @Test
  public void test369() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test369"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking20 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking20);

  }

  @Test
  public void test370() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test370"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking20 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking20);

  }

  @Test
  public void test371() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test371"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking20 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking20);

  }

  @Test
  public void test372() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test372"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking20 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking20);

  }

  @Test
  public void test373() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test373"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking20 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking20);

  }

  @Test
  public void test374() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test374"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    Invoice invoice17 = new Invoice(1, 1, (float)1, true);
    booking12.setInvoice(invoice17);
    person5.addBooking(booking12);
    java.util.List<Booking> list_booking20 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking20);

  }

  @Test
  public void test375() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test375"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    java.time.LocalDate localDate9 = invoice8.getIssued_date();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate9);

  }

  @Test
  public void test376() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test376"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);

  }

  @Test
  public void test377() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test377"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);

  }

  @Test
  public void test378() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test378"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);

  }

  @Test
  public void test379() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test379"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test380() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test380"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test381() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test381"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test382() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test382"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test383() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test383"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test384() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test384"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test385() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test385"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test386() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test386"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test387() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test387"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test388() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test388"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));

  }

  @Test
  public void test389() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test389"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));

  }

  @Test
  public void test390() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test390"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));

  }

  @Test
  public void test391() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test391"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));

  }

  @Test
  public void test392() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test392"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));

  }

  @Test
  public void test393() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test393"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));

  }

  @Test
  public void test394() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test394"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));

  }

  @Test
  public void test395() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test395"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));

  }

  @Test
  public void test396() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test396"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));

  }

  @Test
  public void test397() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test397"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room20);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));

  }

  @Test
  public void test398() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test398"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room20);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));

  }

  @Test
  public void test399() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test399"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room20);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));

  }

  @Test
  public void test400() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test400"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room20);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));

  }

  @Test
  public void test401() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test401"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room20);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));

  }

  @Test
  public void test402() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test402"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room20);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));

  }

  @Test
  public void test403() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test403"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room20);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));

  }

  @Test
  public void test404() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test404"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room20);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));

  }

  @Test
  public void test405() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test405"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room20);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));

  }

  @Test
  public void test406() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test406"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    float f16 = booking15.calculate_price();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f16 == 0.0f);

  }

  @Test
  public void test407() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test407"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    float f16 = booking15.calculate_price();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f16 == 0.0f);

  }

  @Test
  public void test408() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test408"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    float f16 = booking15.calculate_price();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f16 == 0.0f);

  }

  @Test
  public void test409() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test409"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    float f16 = booking15.calculate_price();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f16 == 0.0f);

  }

  @Test
  public void test410() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test410"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    float f16 = booking15.calculate_price();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f16 == 0.0f);

  }

  @Test
  public void test411() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test411"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    float f16 = booking15.calculate_price();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f16 == 0.0f);

  }

  @Test
  public void test412() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test412"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    float f16 = booking15.calculate_price();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f16 == 0.0f);

  }

  @Test
  public void test413() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test413"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    float f16 = booking15.calculate_price();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f16 == 0.0f);

  }

  @Test
  public void test414() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test414"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    float f16 = booking15.calculate_price();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f16 == 0.0f);

  }

  @Test
  public void test415() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test415"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);

  }

  @Test
  public void test416() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test416"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);

  }

  @Test
  public void test417() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test417"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);

  }

  @Test
  public void test418() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test418"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);

  }

  @Test
  public void test419() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test419"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);

  }

  @Test
  public void test420() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test420"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);

  }

  @Test
  public void test421() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test421"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);

  }

  @Test
  public void test422() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test422"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);

  }

  @Test
  public void test423() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test423"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);

  }

  @Test
  public void test424() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test424"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));

  }

  @Test
  public void test425() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test425"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));

  }

  @Test
  public void test426() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test426"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));

  }

  @Test
  public void test427() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test427"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));

  }

  @Test
  public void test428() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test428"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));

  }

  @Test
  public void test429() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test429"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));

  }

  @Test
  public void test430() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test430"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));

  }

  @Test
  public void test431() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test431"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));

  }

  @Test
  public void test432() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test432"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));

  }

  @Test
  public void test433() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test433"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Invoice invoice20 = new Invoice(1, 1, (float)1, true);
    booking15.setInvoice(invoice20);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));

  }

  @Test
  public void test434() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test434"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Invoice invoice20 = new Invoice(1, 1, (float)1, true);
    booking15.setInvoice(invoice20);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));

  }

  @Test
  public void test435() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test435"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Invoice invoice20 = new Invoice(1, 1, (float)1, true);
    booking15.setInvoice(invoice20);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));

  }

  @Test
  public void test436() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test436"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Invoice invoice20 = new Invoice(1, 1, (float)1, true);
    booking15.setInvoice(invoice20);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));

  }

  @Test
  public void test437() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test437"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Invoice invoice20 = new Invoice(1, 1, (float)1, true);
    booking15.setInvoice(invoice20);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));

  }

  @Test
  public void test438() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test438"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Invoice invoice20 = new Invoice(1, 1, (float)1, true);
    booking15.setInvoice(invoice20);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));

  }

  @Test
  public void test439() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test439"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Invoice invoice20 = new Invoice(1, 1, (float)1, true);
    booking15.setInvoice(invoice20);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));

  }

  @Test
  public void test440() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test440"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Invoice invoice20 = new Invoice(1, 1, (float)1, true);
    booking15.setInvoice(invoice20);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));

  }

  @Test
  public void test441() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test441"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Invoice invoice20 = new Invoice(1, 1, (float)1, true);
    booking15.setInvoice(invoice20);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));

  }

  @Test
  public void test442() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test442"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test443() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test443"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    float f16 = booking15.calculate_price();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f16 == 0.0f);

  }

  @Test
  public void test444() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test444"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test445() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test445"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    float f16 = booking15.calculate_price();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f16 == 0.0f);

  }

  @Test
  public void test446() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test446"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test447() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test447"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    float f16 = booking15.calculate_price();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f16 == 0.0f);

  }

  @Test
  public void test448() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test448"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test449() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test449"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    float f16 = booking15.calculate_price();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f16 == 0.0f);

  }

  @Test
  public void test450() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test450"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test451() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test451"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    float f16 = booking15.calculate_price();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f16 == 0.0f);

  }

  @Test
  public void test452() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test452"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test453() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test453"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    float f16 = booking15.calculate_price();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f16 == 0.0f);

  }

  @Test
  public void test454() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test454"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test455() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test455"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    float f16 = booking15.calculate_price();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f16 == 0.0f);

  }

  @Test
  public void test456() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test456"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test457() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test457"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    float f16 = booking15.calculate_price();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f16 == 0.0f);

  }

  @Test
  public void test458() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test458"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    float f12 = booking11.calculate_price();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f12 == 0.0f);

  }

  @Test
  public void test459() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test459"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    float f16 = booking15.calculate_price();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f16 == 0.0f);

  }

  @Test
  public void test460() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test460"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test461() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test461"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);

  }

  @Test
  public void test462() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test462"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test463() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test463"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);

  }

  @Test
  public void test464() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test464"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test465() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test465"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);

  }

  @Test
  public void test466() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test466"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test467() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test467"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);

  }

  @Test
  public void test468() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test468"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test469() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test469"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);

  }

  @Test
  public void test470() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test470"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test471() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test471"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);

  }

  @Test
  public void test472() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test472"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test473() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test473"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);

  }

  @Test
  public void test474() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test474"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test475() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test475"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);

  }

  @Test
  public void test476() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test476"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room17);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);

  }

  @Test
  public void test477() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test477"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room21);
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);

  }

  @Test
  public void test478() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test478"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room22);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test479() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test479"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room22);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test480() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test480"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room22);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));

  }

  @Test
  public void test481() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test481"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room22);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test482() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test482"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room22);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test483() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test483"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room22);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));

  }

  @Test
  public void test484() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test484"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room22);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test485() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test485"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room22);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test486() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test486"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Invoice invoice16 = new Invoice(1, 1, (float)1, true);
    booking11.setInvoice(invoice16);
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room22);
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));

  }

  @Test
  public void test487() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test487"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Person person17 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person17);
    float f19 = booking11.calculate_price();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f19 == 0.0f);

  }

  @Test
  public void test488() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test488"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
    float f23 = booking15.calculate_price();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f23 == 0.0f);

  }

  @Test
  public void test489() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test489"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Person person17 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person17);
    float f19 = booking11.calculate_price();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f19 == 0.0f);

  }

  @Test
  public void test490() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test490"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
    float f23 = booking15.calculate_price();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f23 == 0.0f);

  }

  @Test
  public void test491() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test491"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Person person17 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person17);
    float f19 = booking11.calculate_price();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f19 == 0.0f);

  }

  @Test
  public void test492() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test492"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
    float f23 = booking15.calculate_price();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f23 == 0.0f);

  }

  @Test
  public void test493() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test493"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Person person17 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person17);
    float f19 = booking11.calculate_price();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f19 == 0.0f);

  }

  @Test
  public void test494() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test494"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
    float f23 = booking15.calculate_price();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f23 == 0.0f);

  }

  @Test
  public void test495() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test495"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Person person17 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person17);
    float f19 = booking11.calculate_price();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f19 == 0.0f);

  }

  @Test
  public void test496() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test496"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
    float f23 = booking15.calculate_price();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f23 == 0.0f);

  }

  @Test
  public void test497() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test497"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Person person17 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person17);
    float f19 = booking11.calculate_price();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f19 == 0.0f);

  }

  @Test
  public void test498() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test498"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
    float f23 = booking15.calculate_price();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f23 == 0.0f);

  }

  @Test
  public void test499() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test499"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    Person person17 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person17);
    float f19 = booking11.calculate_price();
    invoice4.setBooking(booking11);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f19 == 0.0f);

  }

  @Test
  public void test500() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test500"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
    float f23 = booking15.calculate_price();
    invoice8.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f23 == 0.0f);

  }

}
