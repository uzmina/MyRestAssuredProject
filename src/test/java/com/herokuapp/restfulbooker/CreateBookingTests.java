package com.herokuapp.restfulbooker;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import com.herokuapp.restfulbooker.Booking;
import com.herokuapp.restfulbooker.BookingDates;
import io.restassured.response.Response;

public class CreateBookingTests extends BasePage {

  @Test
  public void createBookingTest() {
    Response response = createBooking();
    response.prettyPrint();

    // Verifications
    // Verify response 200
    Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200, but it's not");

    // Verify All fields
    SoftAssert softAssert = new SoftAssert();
    String actualFirstName = response.jsonPath().getString("booking.firstname");
    softAssert.assertEquals(actualFirstName, "Uz", "firstname in response is not expected");

    String actualLastName = response.jsonPath().getString("booking.lastname");
    softAssert.assertEquals(actualLastName, "Anjum", "lastname in response is not expected");

    int price = response.jsonPath().getInt("booking.totalprice");
    softAssert.assertEquals(price, 150, "totalprice in response is not expected");

    boolean depositpaid = response.jsonPath().getBoolean("booking.depositpaid");
    softAssert.assertFalse(depositpaid, "depositpaid should be false, but it's not");

    String actualCheckin = response.jsonPath().getString("booking.bookingdates.checkin");
    softAssert.assertEquals(actualCheckin, "2025-03-25", "checkin in response is not expected");

    String actualCheckout = response.jsonPath().getString("booking.bookingdates.checkout");
    softAssert.assertEquals(actualCheckout, "2025-03-27", "checkout in response is not expected");

    String actualAdditionalneeds = response.jsonPath().getString("booking.additionalneeds");
    softAssert.assertEquals(actualAdditionalneeds, "Baby crib", "additionalneeds in response is not expected");

    softAssert.assertAll();
  }

  @Test
  public void createBookingTestByPOJOTest1() {
    BookingDates bookingDates = new BookingDates("2025-03-25", "2025-03-27");
    Booking booking = new Booking("Uz","An",100,false, bookingDates,"breakfast" );
    Response response = RestAssured.given(spec).contentType(ContentType.JSON).body(booking)
            .post("/booking");
    response.prettyPrint();

    // Verifications
    // Verify response 200
    Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200, but it's not");

    // Verify All fields
    SoftAssert softAssert = new SoftAssert();
    String actualFirstName = response.jsonPath().getString("booking.firstname");
    softAssert.assertEquals(actualFirstName, "Uz", "firstname in response is not expected");

    String actualLastName = response.jsonPath().getString("booking.lastname");
    softAssert.assertEquals(actualLastName, "An", "lastname in response is not expected");

    int price = response.jsonPath().getInt("booking.totalprice");
    softAssert.assertEquals(price, 100, "totalprice in response is not expected");

    boolean depositpaid = response.jsonPath().getBoolean("booking.depositpaid");
    softAssert.assertFalse(depositpaid, "depositpaid should be true, but it's not");

    String actualCheckin = response.jsonPath().getString("booking.bookingdates.checkin");
    softAssert.assertEquals(actualCheckin, "2025-03-25", "checkin in response is not expected");

    String actualCheckout = response.jsonPath().getString("booking.bookingdates.checkout");
    softAssert.assertEquals(actualCheckout, "2025-03-27", "checkout in response is not expected");

    String actualAdditionalneeds = response.jsonPath().getString("booking.additionalneeds");
    softAssert.assertEquals(actualAdditionalneeds, "breakfast", "additionalneeds in response is not expected");

    softAssert.assertAll();
  }

  @Test
  public void createBookingWithPOJOTest() {
    // Create body using POJOs
    BookingDates bookingdates = new BookingDates("2020-03-25", "2020-03-27");
    Booking booking = new Booking("Olga", "Shyshkin", 200, true, bookingdates, "Baby crib");

    // Get response
    Response response = RestAssured.given(spec).contentType(ContentType.JSON).body(booking)
            .post("/booking");
    response.print();

    // Verifications
    // Verify response 200
    Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200, but it's not");

    // Verify All fields
    SoftAssert softAssert = new SoftAssert();
    String actualFirstName = response.jsonPath().getString("booking.firstname");
    softAssert.assertEquals(actualFirstName, "Olga", "firstname in response is not expected");

    String actualLastName = response.jsonPath().getString("booking.lastname");
    softAssert.assertEquals(actualLastName, "Shyshkin", "lastname in response is not expected");

    int price = response.jsonPath().getInt("booking.totalprice");
    softAssert.assertEquals(price, 200, "totalprice in response is not expected");

    boolean depositpaid = response.jsonPath().getBoolean("booking.depositpaid");
    softAssert.assertFalse(depositpaid, "depositpaid should be false, but it's not");

    String actualCheckin = response.jsonPath().getString("booking.bookingdates.checkin");
    softAssert.assertEquals(actualCheckin, "2020-03-25", "checkin in response is not expected");

    String actualCheckout = response.jsonPath().getString("booking.bookingdates.checkout");
    softAssert.assertEquals(actualCheckout, "2020-03-27", "checkout in response is not expected");

    String actualAdditionalneeds = response.jsonPath().getString("booking.additionalneeds");
    softAssert.assertEquals(actualAdditionalneeds, "Baby crib", "additionalneeds in response is not expected");

    softAssert.assertAll();
  }
}