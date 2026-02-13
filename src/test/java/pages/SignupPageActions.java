package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class SignupPageActions extends BasePage {

    private final By accountInfoHeading = By.xpath("//b[text()='Enter Account Information']");
    private final By titleMr = By.id("id_gender1");
    private final By passwordInput = By.id("password");
    private final By dayDropdown = By.id("days");
    private final By monthDropdown = By.id("months");
    private final By yearDropdown = By.id("years");
    private final By newsletterCheckbox = By.id("newsletter");
    private final By offersCheckbox = By.id("optin");
    private final By firstNameInput = By.id("first_name");
    private final By lastNameInput = By.id("last_name");
    private final By companyInput = By.id("company");
    private final By address1Input = By.id("address1");
    private final By address2Input = By.id("address2");
    private final By countryDropdown = By.id("country");
    private final By stateInput = By.id("state");
    private final By cityInput = By.id("city");
    private final By zipcodeInput = By.id("zipcode");
    private final By mobileInput = By.id("mobile_number");
    private final By createAccountButton = By.cssSelector("button[data-qa='create-account']");
    private final By accountCreatedHeading = By.cssSelector("h2[data-qa='account-created']");
    private final By continueButton = By.cssSelector("a[data-qa='continue-button']");

    public SignupPageActions(WebDriver driver) {
        super(driver);
    }

    @Step("Verify 'ENTER ACCOUNT INFORMATION' is visible")
    public boolean isAccountInfoVisible() {
        return isElementVisible(accountInfoHeading);
    }

    @Step("Fill account details")
    public void fillAccountDetails(String password, String day, String month, String year) {
        click(titleMr);
        type(passwordInput, password);
        new Select(driver.findElement(dayDropdown)).selectByValue(day);
        new Select(driver.findElement(monthDropdown)).selectByValue(month);
        new Select(driver.findElement(yearDropdown)).selectByValue(year);
    }

    @Step("Select newsletter and special offers checkboxes")
    public void selectNewsletterAndOffers() {
        click(newsletterCheckbox);
        click(offersCheckbox);
    }

    @Step("Fill address details")
    public void fillAddressDetails(String firstName, String lastName, String company,
                                   String address1, String address2, String country,
                                   String state, String city, String zipcode, String mobile) {
        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(companyInput, company);
        type(address1Input, address1);
        type(address2Input, address2);
        new Select(driver.findElement(countryDropdown)).selectByVisibleText(country);
        type(stateInput, state);
        type(cityInput, city);
        type(zipcodeInput, zipcode);
        type(mobileInput, mobile);
    }

    @Step("Click Create Account button")
    public void clickCreateAccount() {
        click(createAccountButton);
    }

    @Step("Verify account created heading is visible")
    public boolean isAccountCreatedVisible() {
        return isElementVisible(accountCreatedHeading);
    }

    @Step("Click Continue button")
    public void clickContinue() {
        click(continueButton);
    }
}