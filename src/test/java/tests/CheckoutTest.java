package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.*;

public class CheckoutTest extends BaseTest {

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
    public void verifyCheckoutFlow() {

        productPage.addFirstProductToCart();

        productPage.clickCartIcon();

        CartPage cartPage = new CartPage(driver);

        cartPage.clickCheckout();

        CheckoutPage checkoutPage =
                new CheckoutPage(driver);

        checkoutPage.enterFirstName("Preethi");

        checkoutPage.enterLastName("A");

        checkoutPage.enterZipCode("624001");

        checkoutPage.clickContinue();

        CheckoutOverviewPage overviewPage =
                new CheckoutOverviewPage(driver);

        Assert.assertNotNull(
                overviewPage.getProductName()
        );

        Assert.assertNotNull(
                overviewPage.getTotalPrice()
        );

        overviewPage.clickFinish();

        Assert.assertEquals(
                overviewPage.getConfirmationMessage(),
                "Thank you for your order!"
        );

        System.out.println("Checkout Flow Verified");
    }
}