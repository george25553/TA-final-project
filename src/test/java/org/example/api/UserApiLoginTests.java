package org.example.api;

import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

@Epic("API Testing")
@Feature("User API")
public class UserApiLoginTests extends BaseApiTest {


    @Test
    @Story("Verify Login")
    @Description("API 7: Verify login with valid credentials")
    @Severity(SeverityLevel.CRITICAL)
    public void testVerifyLoginWithValidDetails() {
        Response response = given()
                .spec(requestSpec)
                .formParam("email", "validuser@test.com")
                .formParam("password", "Test@123")
                .when()
                .post("/verifyLogin")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 200);
    }


    @Test
    @Story("Verify Login - Bad Request")
    @Description("API 8: Verify login without email returns 400")
    @Severity(SeverityLevel.NORMAL)
    public void testVerifyLoginWithoutEmail() {
        Response response = given()
                .spec(requestSpec)
                .formParam("password", "Test@123")
                .when()
                .post("/verifyLogin")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 400);
    }


    @Test
    @Story("Delete Login - Not Supported")
    @Description("API 9: Verify DELETE to login returns 405")
    @Severity(SeverityLevel.NORMAL)
    public void testDeleteVerifyLogin() {
        Response response = given()
                .spec(requestSpec)
                .when()
                .delete("/verifyLogin")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 405);
    }


    @Test
    @Story("Verify Login - Invalid Credentials")
    @Description("API 10: Verify login with invalid credentials returns 404")
    @Severity(SeverityLevel.NORMAL)
    public void testVerifyLoginWithInvalidDetails() {
        Response response = given()
                .spec(requestSpec)
                .formParam("email", "invalid@email.com")
                .formParam("password", "wrongpassword")
                .when()
                .post("/verifyLogin")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 404);
    }
}
