package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutOverviewPage extends BasePage {

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    By productName = By.className("inventory_item_name");

    By totalPrice = By.className("summary_total_label");

    By finishButton = By.id("finish");

    By confirmationMessage = By.className("complete-header");

    // Methods
    public String getProductName() {
        return getElementText(productName);
    }

    public String getTotalPrice() {
        return getElementText(totalPrice);
    }

    public void clickFinish() {
        clickElement(finishButton);
    }

    public String getConfirmationMessage() {
        return getElementText(confirmationMessage);
    }
}