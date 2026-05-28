package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductDetailPage;
import pages.ProductListPage;

public class ProductTest extends BaseTest {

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
    public void verifyProductListing() {

        Assert.assertTrue(
                productPage.isProductPageDisplayed()
        );

        System.out.println("Product Listing Verified");
    }

    @Test
    public void verifySortByName() {

        productPage.sortByNameAZ();

        Assert.assertNotNull(
                productPage.getFirstProductName()
        );

        System.out.println("Sort By Name Verified");
    }

    @Test
    public void verifySortByPrice() {

        productPage.sortByPriceLowToHigh();

        Assert.assertNotNull(
                productPage.getFirstProductPrice()
        );

        System.out.println("Sort By Price Verified");
    }

    @Test
    public void verifyProductDetail() {

        String productName =
                productPage.getFirstProductName();

        String productPrice =
                productPage.getFirstProductPrice();

        productPage.clickFirstProduct();

        ProductDetailPage detailPage =
                new ProductDetailPage(driver);

        Assert.assertEquals(
                detailPage.getProductName(),
                productName
        );

        Assert.assertEquals(
                detailPage.getProductPrice(),
                productPrice
        );

        System.out.println("Product Detail Verified");
    }
}