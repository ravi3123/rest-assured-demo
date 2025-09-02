package com.example.tests;

import io.qameta.allure.*;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.filter.log.LogDetail;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;

@Epic("API Tests")
@Feature("Sample API Tests")
public class ApiTest {

    @BeforeClass
    public void setup() {
        // Enable detailed logging for all requests and responses
        RestAssured.filters(
            new RequestLoggingFilter(LogDetail.ALL, true, System.out),
            new ResponseLoggingFilter(LogDetail.ALL, true, System.out)
        );
        RestAssured.baseURI = "https://reqres.in";
    }

    @Test(description = "Verify that the API returns 200 OK status code")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test Description: Verify that the API endpoint is accessible")
    @Story("As a user, I want to verify the API is working")
    public void testApiStatus() {
        // Send request and get response
        Response response = given()
            .header("x-api-key", "reqres-free-v1")
            .log().all()  // Log all request details
        .when()
            .get("/api/users")
        .then()
            .log().all()  // Log all response details
            .extract().response();
        
        // Assert response code is 200 OK
        assertThat(response.getStatusCode(), is(equalTo(200)));

    }
    
}
