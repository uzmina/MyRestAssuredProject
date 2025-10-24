package com.herokuapp.restfulbooker;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class GetBookingXMLTests extends BasePage {
    @Test
    public void getBookingIdByName() {
        Header xmlHeader = new Header("Accept", "application/xml");
        spec.header(xmlHeader);
        //set parameter
        spec.pathParam("bookingId", "553");
        Response response = RestAssured.given().spec(spec).get("/booking/{bookingId}");
        response.prettyPrint();

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(response.statusCode(), 200);

        String firstName = response.xmlPath().getString("booking.firstname");
        softAssert.assertEquals(firstName, "Christopher","First Name is incorrect "+ firstName);

        String lastName = response.xmlPath().getString("booking.lastname");
        softAssert.assertEquals(lastName, "Smith","Last Name is incorrect "+ lastName);

        int totalPrice = response.xmlPath().getInt("booking.totalprice");
        softAssert.assertEquals(totalPrice, 167, "Total price is incorrect "+ totalPrice);

        Boolean depositPaid = response.xmlPath().getBoolean("booking.depositpaid");
        //softAssert.assertEquals(depositPaid,Boolean.TRUE, "Deposit paid is incorrect "+ depositPaid);
        softAssert.assertTrue(depositPaid,"Deposit paid is incorrect "+ depositPaid);

        String checkInDate = response.xmlPath().getString("booking.bookingdates.checkin");
        softAssert.assertEquals(checkInDate,"2026-02-25" , "Check in Date is incorrect "+ checkInDate);

        String checkOutDate = response.xmlPath().getString("booking.bookingdates.checkout");
        softAssert.assertEquals(checkOutDate,"2026-03-03","Check Out Date is incorrect "+ checkOutDate);

        String additionalInfo = response.xmlPath().getString("booking.additionalneeds");
        softAssert.assertEquals(additionalInfo,"breakfast" , "Additional needs is incorrect "+ additionalInfo);
        softAssert.assertAll();
    }
}
