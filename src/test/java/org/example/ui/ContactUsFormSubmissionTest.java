package org.example.ui;

import io.qameta.allure.*;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePageActions;

import java.time.Duration;

@Epic("Contact")
@Feature("Contact Us Form")
public class ContactUsFormSubmissionTest extends BaseUITest {

    @Test
    @Story("Submit Contact Form")
    @Description("Test Case 6: Verify contact us form submission")
    @Severity(SeverityLevel.NORMAL)
    public void testContactUsForm() {
        HomePageActions homePage = new HomePageActions(driver);

        Assert.assertTrue(homePage.isHomePageVisible(), "Home page should be visible");

        homePage.clickContactUs();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[text()='Get In Touch']"))).isDisplayed());

        driver.findElement(By.name("name")).sendKeys("Test User");
        driver.findElement(By.name("email")).sendKeys("test@test.com");
        driver.findElement(By.name("subject")).sendKeys("Test Subject");
        driver.findElement(By.name("message")).sendKeys("This is a test message");

        driver.findElement(By.name("submit")).click();
        driver.switchTo().alert().accept();
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".status.alert.alert-success"))).isDisplayed());
    }
}
