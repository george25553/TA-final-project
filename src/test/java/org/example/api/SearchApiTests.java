package org.example.api;

import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

@Epic("API Testing")
@Feature("Brand API")
public class SearchApiTests extends BaseApiTest {


    @Test
    @Story("Get All Brands")
    @Description("API 3: Verify GET All Brands List returns 200")
    @Severity(SeverityLevel.NORMAL)
    public void testGetAllBrandsList() {
        Response response = given()
                .spec(requestSpec)
                .when()
                .get("/brandsList")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 200);
    }


    @Test
    @Story("PUT Brands - Not Supported")
    @Description("API 4: Verify PUT to brands list returns 405")
    @Severity(SeverityLevel.NORMAL)
    public void testPutToAllBrandsList() {
        Response response = given()
                .spec(requestSpec)
                .when()
                .put("/brandsList")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 405);
    }
}
