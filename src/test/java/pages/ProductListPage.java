package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class ProductListPage extends BasePage {

    public ProductListPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    By productTitle = By.className("title");

    By sortDropdown = By.className("product_sort_container");

    By firstProductName = By.className("inventory_item_name");

    By firstProductPrice = By.className("inventory_item_price");

    By addToCartButton = By.xpath("(//button[contains(text(),'Add to cart')])[1]");

    By cartBadge = By.className("shopping_cart_badge");

    By cartIcon = By.className("shopping_cart_link");

    // Methods
    public boolean isProductPageDisplayed() {
        return isElementDisplayed(productTitle);
    }

    public void sortByNameAZ() {

        Select select =
                new Select(driver.findElement(sortDropdown));

        select.selectByVisibleText("Name (A to Z)");
    }

    public void sortByPriceLowToHigh() {

        Select select =
                new Select(driver.findElement(sortDropdown));

        select.selectByVisibleText("Price (low to high)");
    }

    public String getFirstProductName() {
        return getElementText(firstProductName);
    }

    public String getFirstProductPrice() {
        return getElementText(firstProductPrice);
    }

    public void clickFirstProduct() {
        clickElement(firstProductName);
    }

    public void addFirstProductToCart() {
        clickElement(addToCartButton);
    }

    public String getCartBadgeCount() {
        return getElementText(cartBadge);
    }

    public void clickCartIcon() {
        clickElement(cartIcon);
    }
}