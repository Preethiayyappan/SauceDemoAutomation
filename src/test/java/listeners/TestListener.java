package listeners;

import base.BaseTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import com.aventstack.extentreports.Status;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import utils.ExtentManager;
import utils.ScreenshotUtils;

public class TestListener extends BaseTest
        implements ITestListener {

    ExtentReports extent =
            ExtentManager.getReportObject();

    ExtentTest test;


    @Override
    public void onTestStart(ITestResult result) {

        test = extent.createTest(
                result.getMethod().getMethodName()
        );
    }


    @Override
    public void onTestSuccess(ITestResult result) {

        test.log(
                Status.PASS,
                "Test Passed"
        );
    }


    @Override
    public void onTestFailure(ITestResult result) {

        test.fail(result.getThrowable());


        String screenshotPath =
                ScreenshotUtils.captureScreenshot(
                        driver,
                        result.getMethod().getMethodName()
                );

        try {

            test.addScreenCaptureFromPath(
                    screenshotPath
            );
        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }


    @Override
    public void onTestSkipped(ITestResult result) {

        test.log(
                Status.SKIP,
                "Test Skipped"
        );
    }


    @Override
    public void onFinish(ITestContext context) {

        extent.flush();
    }
}