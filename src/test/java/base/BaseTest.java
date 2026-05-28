package base;

import factory.DriverFactory;

import org.openqa.selenium.WebDriver;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import utils.ConfigReader;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod

    public void setup() {

        String browser =
                ConfigReader.getBrowser();

        driver =
                DriverFactory.initializeDriver();

        driver.get(
                ConfigReader.getBaseUrl()
        );
    }

    @AfterMethod

    public void tearDown() {

        if (driver != null) {

            driver.quit();
        }
    }
}