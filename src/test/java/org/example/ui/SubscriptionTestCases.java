package org.example.ui;

import io.qameta.allure.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePageActions;

import java.time.Duration;

@Epic("Subscription")
@Feature("Newsletter Subscription")
public class SubscriptionTestCases extends BaseUITest {


    @Test
    @Story("Home Page Subscription")
    @Description("Test Case 10: Verify subscription in home page")
    @Severity(SeverityLevel.NORMAL)
    public void testSubscriptionInHomePage() {
        HomePageActions homePage = new HomePageActions(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        Assert.assertTrue(homePage.isHomePageVisible(), "Home page should be visible");


        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");


        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[text()='Subscription']"))).isDisplayed());


        driver.findElement(By.id("susbscribe_email")).sendKeys("test" + System.currentTimeMillis() + "@test.com");
        driver.findElement(By.id("subscribe")).click();


        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".alert-success"))).isDisplayed());
    }


    @Test
    @Story("Cart Page Subscription")
    @Description("Test Case 11: Verify subscription in cart page")
    @Severity(SeverityLevel.NORMAL)
    public void testSubscriptionInCartPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.findElement(By.cssSelector("a[href='/view_cart']")).click();
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[text()='Subscription']"))).isDisplayed());
        driver.findElement(By.id("susbscribe_email")).sendKeys("test" + System.currentTimeMillis() + "@test.com");
        driver.findElement(By.id("subscribe")).click();
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".alert-success"))).isDisplayed());
    }
}
