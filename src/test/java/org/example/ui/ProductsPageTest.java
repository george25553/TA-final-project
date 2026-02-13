package org.example.ui;

import io.qameta.allure.*;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePageActions;

import java.time.Duration;

@Epic("Products")
@Feature("Products Page")
public class ProductsPageTest extends BaseUITest {


    @Test
    @Story("View Products")
    @Description("Test Case 8: Verify all products and product detail page")
    @Severity(SeverityLevel.NORMAL)
    public void testVerifyAllProductsAndDetail() {
        HomePageActions homePage = new HomePageActions(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        Assert.assertTrue(homePage.isHomePageVisible(), "Home page should be visible");

        homePage.clickProducts();


        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[text()='All Products']"))).isDisplayed());


        Assert.assertTrue(driver.findElements(By.cssSelector(".features_items .col-sm-4")).size() > 0);


        driver.findElement(By.cssSelector("a[href='/product_details/1']")).click();


        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".product-information"))).isDisplayed());


        Assert.assertTrue(driver.findElement(By.cssSelector(".product-information h2")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector(".product-information p:nth-child(3)")).isDisplayed()); // Category
        Assert.assertTrue(driver.findElement(By.cssSelector(".product-information span span")).isDisplayed()); // Price
    }


    @Test
    @Story("Search Products")
    @Description("Test Case 9: Verify product search functionality")
    @Severity(SeverityLevel.NORMAL)
    public void testSearchProduct() {
        HomePageActions homePage = new HomePageActions(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        homePage.clickProducts();

        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[text()='All Products']"))).isDisplayed());


        driver.findElement(By.id("search_product")).sendKeys("Top");
        driver.findElement(By.id("submit_search")).click();


        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[text()='Searched Products']"))).isDisplayed());

        Assert.assertTrue(driver.findElements(By.cssSelector(".features_items .col-sm-4")).size() > 0);
    }
}
