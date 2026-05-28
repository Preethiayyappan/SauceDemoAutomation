package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {

        return new Object[][]{

                {"standard_user", "secret_sauce", true},

                {"locked_out_user", "secret_sauce", false},

                {"", "", false}
        };
    }

    @Test(dataProvider = "loginData")
    public void verifyLogin(String username,
                            String password,
                            boolean expectedResult) {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername(username);

        loginPage.enterPassword(password);

        loginPage.clickLogin();

        if (expectedResult) {

            Assert.assertTrue(
                    driver.getCurrentUrl().contains("inventory")
            );

            System.out.println("Login Successful");
        }

        else {

            Assert.assertTrue(
                    loginPage.getErrorMessage().length() > 0
            );

            System.out.println("Login Validation Passed");
        }
    }
}