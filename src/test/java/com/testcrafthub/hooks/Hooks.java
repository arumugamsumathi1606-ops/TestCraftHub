package com.testcrafthub.hooks;
import com.testcrafthub.utils.DriverFactory;
import com.testcrafthub.utils.ExtentReportManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    @Before
    public void setUp(Scenario scenario) {

        ExtentReportManager.startTest(scenario.getName());
        DriverFactory.initDriver();
    }

    @After
    public void tearDown(Scenario scenario) {

        if (scenario.isFailed()) {

            byte[] screenshot = ((TakesScreenshot) DriverFactory
                    .getDriver())
                    .getScreenshotAs(OutputType.BYTES);

            scenario.attach(screenshot,
                    "image/png",
                    "Screenshot on Failure");

            ExtentReportManager.failTest(scenario.getName());

        } else {

            ExtentReportManager.passTest(scenario.getName());
        }

        DriverFactory.quitDriver();
        ExtentReportManager.flushReport();
    }
}