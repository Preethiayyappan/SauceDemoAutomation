package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    By firstNameField = By.id("first-name");

    By lastNameField = By.id("last-name");

    By zipCodeField = By.id("postal-code");

    By continueButton = By.id("continue");

    // Methods
    public void enterFirstName(String firstName) {
        enterText(firstNameField, firstName);
    }

    public void enterLastName(String lastName) {
        enterText(lastNameField, lastName);
    }

    public void enterZipCode(String zipCode) {
        enterText(zipCodeField, zipCode);
    }

    public void clickContinue() {
        clickElement(continueButton);
    }
}