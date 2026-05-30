package com.testcrafthub.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    private static ExtentReports extent;
    private static ExtentTest test;

    public static void startTest(String testName) {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter(
                "reports/TestCraftHub-Report.html");
            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
        test = extent.createTest(testName);
    }

    public static void passTest(String testName) {
        if (test != null) {
            test.pass(testName + " Passed");
        }
    }

    public static void failTest(String testName) {
        if (test != null) {
            test.fail(testName + " Failed");
        }
    }

    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}
