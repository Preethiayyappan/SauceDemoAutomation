package utils;

import com.aventstack.extentreports.ExtentReports;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    static ExtentReports extent;

    // Create Extent Report
    public static ExtentReports getReportObject() {

        String reportPath =
                "reports/ExtentReport.html";

        ExtentSparkReporter reporter =
                new ExtentSparkReporter(reportPath);

        reporter.config().setReportName(
                "SauceDemo Automation Report"
        );

        reporter.config().setDocumentTitle(
                "Test Results"
        );

        extent = new ExtentReports();

        extent.attachReporter(reporter);

        extent.setSystemInfo(
                "Tester",
                "Preethi"
        );

        return extent;
    }
}