package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailPage extends BasePage {

    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    By productName = By.className("inventory_details_name");

    By productPrice = By.className("inventory_details_price");

    // Methods
    public String getProductName() {
        return getElementText(productName);
    }

    public String getProductPrice() {
        return getElementText(productPrice);
    }
}