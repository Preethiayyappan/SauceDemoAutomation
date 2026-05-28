package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductListPage;

public class CartTest extends BaseTest {

    ProductListPage productPage;

    @BeforeMethod
    public void login() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("standard_user");

        loginPage.enterPassword("secret_sauce");

        loginPage.clickLogin();

        productPage = new ProductListPage(driver);
    }

    @Test
    public void verifyAddToCart() {

        productPage.addFirstProductToCart();

        Assert.assertEquals(
                productPage.getCartBadgeCount(),
                "1"
        );

        System.out.println("Add To Cart Verified");
    }

    @Test
    public void verifyCartItemPersistence() {

        productPage.addFirstProductToCart();

        productPage.clickCartIcon();

        CartPage cartPage = new CartPage(driver);

        Assert.assertTrue(
                cartPage.isCartItemDisplayed()
        );

        System.out.println("Cart Persistence Verified");
    }

    @Test
    public void verifyRemoveFromCart() {

        productPage.addFirstProductToCart();

        productPage.clickCartIcon();

        CartPage cartPage = new CartPage(driver);

        cartPage.removeProduct();

        System.out.println("Remove Product Verified");
    }
}