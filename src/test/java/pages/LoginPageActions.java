package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageActions extends BasePage {

    private final By newUserSignupHeading = By.xpath("//h2[text()='New User Signup!']");
    private final By loginHeading = By.xpath("//h2[text()='Login to your account']");
    private final By signupNameInput = By.cssSelector("input[data-qa='signup-name']");
    private final By signupEmailInput = By.cssSelector("input[data-qa='signup-email']");
    private final By signupButton = By.cssSelector("button[data-qa='signup-button']");
    private final By loginEmailInput = By.cssSelector("input[data-qa='login-email']");
    private final By loginPasswordInput = By.cssSelector("input[data-qa='login-password']");
    private final By loginButton = By.cssSelector("button[data-qa='login-button']");
    private final By loginErrorMessage = By.xpath("//p[text()='Your email or password is incorrect!']");
    private final By signupErrorMessage = By.xpath("//p[text()='Email Address already exist!']");


    public LoginPageActions(WebDriver driver) {
        super(driver);
    }

    @Step("Verify 'New User Signup!' is visible")
    public boolean isNewUserSignupVisible() {
        return isElementVisible(newUserSignupHeading);
    }

    @Step("Verify 'Login to your account' is visible")
    public boolean isLoginFormVisible() {
        return isElementVisible(loginHeading);
    }

    @Step("Enter signup name '{name}' and email '{email}'")
    public void enterSignupDetails(String name, String email) {
        type(signupNameInput, name);
        type(signupEmailInput, email);
    }

    @Step("Click Signup button")
    public void clickSignup() {
        click(signupButton);
    }

    @Step("Enter login email '{email}' and password")
    public void enterLoginDetails(String email, String password) {
        type(loginEmailInput, email);
        type(loginPasswordInput, password);
    }

    @Step("Click Login button")
    public void clickLogin() {
        click(loginButton);
    }

    @Step("Verify login error message is visible")
    public boolean isLoginErrorVisible() {
        return isElementVisible(loginErrorMessage);
    }

    @Step("Verify signup error message is visible")
    public boolean isSignupErrorVisible() {
        return isElementVisible(signupErrorMessage);
    }
}
