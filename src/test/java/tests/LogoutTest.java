package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LogoutTest extends BaseTest {

    @Test
    public void verifyLogout() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("standard_user");

        loginPage.enterPassword("secret_sauce");

        loginPage.clickLogin();

        loginPage.clickMenu();

        loginPage.clickLogout();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("saucedemo")
        );

        System.out.println("Logout Successful");
    }
}