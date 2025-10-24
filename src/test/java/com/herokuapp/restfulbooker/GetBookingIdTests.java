package com.herokuapp.restfulbooker;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class GetBookingIdTests extends BasePage {
    @Test
    public void getBookingIdByName() {
        //set parameter
        spec.pathParam("bookingId", "553");
        Response response = RestAssured.given().spec(spec).get("/booking/{bookingId}");
        response.prettyPrint();
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(response.statusCode(), 200);

        String firstName = response.jsonPath().getString("firstname");
        softAssert.assertEquals(firstName, "John","First Name is incorrect "+ firstName);

        String lastName = response.jsonPath().getString("lastname");
        softAssert.assertEquals(lastName, "Smith","Last Name is incorrect "+ lastName);

        int totalPrice = response.jsonPath().getInt("totalprice");
        softAssert.assertEquals(totalPrice, 111, "Total price is incorrect "+ totalPrice);

        Boolean depositPaid = response.jsonPath().getBoolean("depositpaid");
        //softAssert.assertEquals(depositPaid,Boolean.TRUE, "Deposit paid is incorrect "+ depositPaid);
        softAssert.assertTrue(depositPaid,"Deposit paid is incorrect "+ depositPaid);

        String checkInDate = response.jsonPath().getString("bookingdates.checkin");
        softAssert.assertEquals(checkInDate,"2018-01-01" , "Check in Date is incorrect "+ checkInDate);

        String checkOutDate = response.jsonPath().getString("bookingdates.checkout");
        softAssert.assertEquals(checkOutDate,"2019-01-01","Check Out Date is incorrect "+ checkOutDate);

        String additionalInfo = response.jsonPath().getString("additionalneeds");
        softAssert.assertEquals(additionalInfo,"Breakfast" , "Additional needs is incorrect "+ additionalInfo);
        softAssert.assertAll();
    }
}
