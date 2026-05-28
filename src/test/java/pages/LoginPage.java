package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    By usernameField = By.id("user-name");

    By passwordField = By.id("password");

    By loginButton = By.id("login-button");

    By errorMessage = By.xpath("//h3[@data-test='error']");

    By menuButton = By.id("react-burger-menu-btn");

    By logoutLink = By.id("logout_sidebar_link");

    // Methods
    public void enterUsername(String username) {
        enterText(usernameField, username);
    }

    public void enterPassword(String password) {
        enterText(passwordField, password);
    }

    public void clickLogin() {
        clickElement(loginButton);
    }

    public String getErrorMessage() {
        return getElementText(errorMessage);
    }

    public void clickMenu() {
        clickElement(menuButton);
    }

    public void clickLogout() {
        clickElement(logoutLink);
    }
}