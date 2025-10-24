package com.herokuapp.restfulbooker;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class PartialUpdateBookingTests extends BasePage {
    @Test
    public void testPartialUpdateBooking() {
        Response responseCreate = createBooking();
        responseCreate.prettyPrint();

        JSONObject body = new JSONObject();
        body.put("firstname", "Mob");

        JSONObject bookingdates = new JSONObject();
        bookingdates.put("checkin", "2025-10-03");
        bookingdates.put("checkout", "2025-10-08");
        body.put("bookingdates", bookingdates);

        int bookingId = responseCreate.getBody().jsonPath().getInt("bookingid");

        Response responsePartialUpdate = RestAssured.given(spec).auth().preemptive().basic("admin","password123").contentType(ContentType.JSON)
                .body(body.toString()).patch("booking/"+ bookingId);
        responsePartialUpdate.prettyPrint();

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(responsePartialUpdate.getStatusCode(), 200);
        String actualFirstName = responsePartialUpdate.jsonPath().getString("firstname");
        softAssert.assertEquals(actualFirstName, "Mob","the first name did not get updated");
        String actualCheckinDate = responsePartialUpdate.jsonPath().getString("bookingdates.checkin");
        softAssert.assertEquals(actualCheckinDate, "2025-10-03","the checkin Date did not get updated");
        softAssert.assertAll();
    }
}
