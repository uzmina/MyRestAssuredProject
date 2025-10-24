package com.herokuapp.restfulbooker;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class DeleteBookingTests extends BasePage {
    @Test
    public void testDeleteBooking() {
        Response responseCreate = createBooking();
        responseCreate.prettyPrint();

        JSONObject body = new JSONObject();

        int bookingId = responseCreate.getBody().jsonPath().getInt("bookingid");

        Response responseDelete = RestAssured.given(spec).auth().preemptive().basic("admin","password123")
                .delete("/booking/"+ bookingId);
        responseDelete.prettyPrint();

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(responseDelete.getStatusCode(), 201);


        //additional verifications which can be done
        Response responseGet = RestAssured.get("https://restful-booker.herokuapp.com/booking/"+bookingId);
        responseGet.prettyPrint();
        softAssert.assertEquals(responseGet.getBody().asString(),"Not Found"," Booking id is found and not deleted");
        softAssert.assertAll();

    }
}
