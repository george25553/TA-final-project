package org.example.api;

import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

@Epic("API Testing")
@Feature("Products API")
public class ProductsApiTests extends BaseApiTest {


    @Test
    @Story("Get All Products")
    @Description("API 1: Verify GET All Products List returns 200")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetAllProductsList() {
        Response response = given()
                .spec(requestSpec)
                .when()
                .get("/productsList")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 200);
    }


    @Test
    @Story("POST Products - Not Supported")
    @Description("API 2: Verify POST to products list returns 405")
    @Severity(SeverityLevel.NORMAL)
    public void testPostToAllProductsList() {
        Response response = given()
                .spec(requestSpec)
                .when()
                .post("/productsList")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 405);
        Assert.assertTrue(response.jsonPath().getString("message").contains("not supported"));
    }


    @Test
    @Story("Search Product")
    @Description("API 5: Verify POST to search product")
    @Severity(SeverityLevel.NORMAL)
    public void testSearchProduct() {
        Response response = given()
                .spec(requestSpec)
                .formParam("search_product", "top")
                .when()
                .post("/searchProduct")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 200);
    }


    @Test
    @Story("Search Product - Bad Request")
    @Description("API 6: Verify search without parameter returns 400")
    @Severity(SeverityLevel.NORMAL)
    public void testSearchProductWithoutParameter() {
        Response response = given()
                .spec(requestSpec)
                .when()
                .post("/searchProduct")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 400);
    }
}
