package org.example.ui;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePageActions;
import pages.LoginPageActions;

@Epic("User Management")
@Feature("User Login")
public class LoginTestCases extends BaseUITest {
    @Test
    @Story("Valid Login")
    @Description("Test Case 2: Verify user can login with valid credentials")
    @Severity(SeverityLevel.CRITICAL)
    public void testLoginWithValidCredentials() {
        HomePageActions homePage = new HomePageActions(driver);
        LoginPageActions loginPage = new LoginPageActions(driver);

        Assert.assertTrue(homePage.isHomePageVisible(), "Home page should be visible");

        homePage.clickSignupLogin();
        Assert.assertTrue(loginPage.isLoginFormVisible(), "Login form should be visible");

        // Note: You need to create a test account first or use existing credentials
        loginPage.enterLoginDetails("validuser@test.com", "Test@123");
        loginPage.clickLogin();

        Assert.assertTrue(homePage.isLoggedInAs("Test User"), "User should be logged in");
    }

    @Test
    @Story("Invalid Login")
    @Description("Test Case 3: Verify error message with invalid credentials")
    @Severity(SeverityLevel.NORMAL)
    public void testLoginWithInvalidCredentials() {
        HomePageActions homePage = new HomePageActions(driver);
        LoginPageActions loginPage = new LoginPageActions(driver);

        Assert.assertTrue(homePage.isHomePageVisible(), "Home page should be visible");

        homePage.clickSignupLogin();
        Assert.assertTrue(loginPage.isLoginFormVisible(), "Login form should be visible");

        loginPage.enterLoginDetails("invalid@email.com", "wrongpassword");
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.isLoginErrorVisible(), "Error message should be visible");
    }


    @Test
    @Story("Logout")
    @Description("Test Case 4: Verify user can logout successfully")
    @Severity(SeverityLevel.NORMAL)
    public void testLogoutUser() {
        HomePageActions homePage = new HomePageActions(driver);
        LoginPageActions loginPage = new LoginPageActions(driver);

        homePage.clickSignupLogin();
        loginPage.enterLoginDetails("validuser@test.com", "Test@123");
        loginPage.clickLogin();

        homePage.clickLogout();

        Assert.assertTrue(loginPage.isLoginFormVisible(), "Login page should be visible after logout");
    }
}
