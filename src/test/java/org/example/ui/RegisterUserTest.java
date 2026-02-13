package org.example.ui;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePageActions;
import pages.LoginPageActions;
import pages.SignupPageActions;

@Epic("User Management")
@Feature("User Registration")
public class RegisterUserTest extends BaseUITest {


    @Test
    @Story("Register User")
    @Description("Test Case 1: Verify user can register successfully")
    @Severity(SeverityLevel.CRITICAL)
    public void testRegisterUser() {
        HomePageActions homePage = new HomePageActions(driver);
        LoginPageActions loginPage = new LoginPageActions(driver);
        SignupPageActions signupPage = new SignupPageActions(driver);

        Assert.assertTrue(homePage.isHomePageVisible(), "Home page should be visible");

        homePage.clickSignupLogin();
        Assert.assertTrue(loginPage.isNewUserSignupVisible(), "New User Signup should be visible");

        String uniqueEmail = "testuser" + System.currentTimeMillis() + "@test.com";
        loginPage.enterSignupDetails("Test User", uniqueEmail);
        loginPage.clickSignup();

        Assert.assertTrue(signupPage.isAccountInfoVisible(), "Account Info page should be visible");

        signupPage.fillAccountDetails("Test@123", "15", "6", "1990");
        signupPage.selectNewsletterAndOffers();
        signupPage.fillAddressDetails("Test", "User", "Test Company",
                "123 Test St", "Apt 1", "United States",
                "California", "Los Angeles", "90001", "1234567890");
        signupPage.clickCreateAccount();

        Assert.assertTrue(signupPage.isAccountCreatedVisible(), "Account Created should be visible");
        signupPage.clickContinue();

        Assert.assertTrue(homePage.isLoggedInAs("Test User"), "User should be logged in");


        homePage.clickDeleteAccount();
    }


    @Test
    @Story("Register User with Existing Email")
    @Description("Test Case 5: Verify error when registering with existing email")
    @Severity(SeverityLevel.NORMAL)
    public void testRegisterUserWithExistingEmail() {
        HomePageActions homePage = new HomePageActions(driver);
        LoginPageActions loginPage = new LoginPageActions(driver);

        Assert.assertTrue(homePage.isHomePageVisible(), "Home page should be visible");

        homePage.clickSignupLogin();
        Assert.assertTrue(loginPage.isNewUserSignupVisible(), "New User Signup should be visible");


        loginPage.enterSignupDetails("Test User", "existing@test.com");
        loginPage.clickSignup();

        Assert.assertTrue(loginPage.isSignupErrorVisible(), "Email already exists error should be visible");
    }
}
