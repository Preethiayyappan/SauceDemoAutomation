package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    By cartItem = By.className("inventory_item_name");

    By removeButton = By.xpath("//button[contains(text(),'Remove')]");

    By checkoutButton = By.id("checkout");

    // Methods
    public boolean isCartItemDisplayed() {
        return isElementDisplayed(cartItem);
    }

    public void removeProduct() {
        clickElement(removeButton);
    }

    public void clickCheckout() {
        clickElement(checkoutButton);
    }
}