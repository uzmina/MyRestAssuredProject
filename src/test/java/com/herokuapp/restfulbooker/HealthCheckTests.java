package com.herokuapp.restfulbooker;

import io.restassured.RestAssured;
import io.restassured.http.Cookie;
import io.restassured.http.Cookies;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class HealthCheckTests extends BasePage {
    @Test
    public void healthCheckTest(){
        given().
                spec(spec).
                when().get("/ping").
                then().statusCode(201);
    }

    @Test
    public void headersTest(){
        Header someHeader = new Header("some_header","some_value");
        spec.header(someHeader);

        Cookie cookie = new Cookie.Builder("some_cookie","some_value").build();
        spec.cookie(cookie);

        Response response = RestAssured.given(spec).
                cookie("Test Cookie name", "Test Cookie value").
                header("Test Header name", "Test Header value").
                log().all().
                get("/ping");

        //get headers
        Headers headers = response.getHeaders();
        System.out.println("Headers: " +headers);

        Header serverHeader1 = headers.get("Server");
        if(serverHeader1 != null) {
            System.out.println(serverHeader1.getName() + " : " + serverHeader1.getValue());
        } else {
            System.out.println("Server header not found!");
        }


        String serverHeader1Value = response.getHeader("server");
        System.out.println("server: " + serverHeader1Value);

        Cookies cookies = response.getDetailedCookies();
        System.out.println("Cookies: " +cookies);



    }
}
