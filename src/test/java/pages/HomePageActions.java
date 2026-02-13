package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePageActions extends BasePage {

    private final By signupLoginLink = By.cssSelector("a[href='/login']");
    private final By loggedInAs = By.cssSelector("li:nth-child(10) a");
    private final By deleteAccountLink = By.cssSelector("a[href='/delete_account']");
    private final By logoutLink = By.cssSelector("a[href='/logout']");
    private final By contactUsLink = By.cssSelector("a[href='/contact_us']");
    private final By productsLink = By.cssSelector("a[href='/products']");
    private final By testCasesLink = By.cssSelector("a[href='/test_cases']");
    private final By subscriptionHeading = By.id("susbscribe_email");
    private final By subscriptionEmailInput = By.id("susbscribe_email");
    private final By subscriptionButton = By.id("subscribe");
    private final By subscriptionSuccessMessage = By.cssSelector(".alert-success.alert");
    private final By slider = By.cssSelector(".carousel-inner");


    public HomePageActions(WebDriver driver) {
        super(driver);
    }

    @Step("Verify home page is visible")
    public boolean isHomePageVisible() {
        return isElementVisible(slider);
    }

    @Step("Click on Signup/Login link")
    public void clickSignupLogin() {
        click(signupLoginLink);
    }

    @Step("Verify user is logged in as '{username}'")
    public boolean isLoggedInAs(String username) {
        String text = getText(loggedInAs);
        return text.contains(username);
    }

    @Step("Click on Delete Account link")
    public void clickDeleteAccount() {
        click(deleteAccountLink);
    }

    @Step("Click on Logout link")
    public void clickLogout() {
        click(logoutLink);
    }

    @Step("Click on Contact Us link")
    public void clickContactUs() {
        click(contactUsLink);
    }

    @Step("Click on Products link")
    public void clickProducts() {
        click(productsLink);
    }

    @Step("Click on Test Cases link")
    public void clickTestCases() {
        click(testCasesLink);
    }

    @Step("Scroll down to footer and subscribe with email '{email}'")
    public void subscribeWithEmail(String email) {
        type(subscriptionEmailInput, email);
        click(subscriptionButton);
    }

    @Step("Verify subscription success message is visible")
    public boolean isSubscriptionSuccessVisible() {
        return isElementVisible(subscriptionSuccessMessage);
    }
}
