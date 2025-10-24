package com.herokuapp.restfulbooker;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class GetBookingIdsTests extends BasePage {
    @Test
    public void getBookingIdsWithoutFilter() {
        //Get response with booking ids
        Response response = RestAssured.given(spec).get("/booking/" );
        response.prettyPrint();
        //verify respose is 200
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");

        //verify booking id
        List<Integer> bookingIds = response.getBody().jsonPath().getList("bookingIds");
        Assert.assertFalse(bookingIds.isEmpty(), "bookingIds should not be empty");
        System.out.println("bookingIds " + bookingIds);

    }

    @Test
    public void getBookingIdsWithFilter() {
        //first way of doing without parametrization
        // Response response = RestAssured.given(spec).get("/booking?firstname=Josh" );
        //with parameters
        spec.queryParam("firstname", "Josh");
        spec.queryParam("lastname", "Allen");
        Response response = RestAssured.given(spec).get("/booking" );
        response.prettyPrint();
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        List<Integer> bookingIds = response.getBody().jsonPath().getList("bookingIds");
        Assert.assertFalse(bookingIds.isEmpty(), "bookingIds should not be empty");
        System.out.println("bookingIds " + bookingIds);
    }
}
