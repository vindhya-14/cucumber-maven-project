package com.training.demo.hooks;
 
import com.aventstack.extentreports.MediaEntityBuilder;
import com.training.demo.driver.DriverFactory;
import com.training.demo.reports.ExtentLogger;
import com.training.demo.reports.ExtentManager;
import com.training.demo.reports.ExtentTestContext;
 
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
 
public class Hooks {
 
    @BeforeAll
    public static void beforeAll() {
        // Initialize Extent once for the whole run
        ExtentManager.getExtent();
    }
 
    @Before
    public void beforeScenario(Scenario scenario) {
        DriverFactory.initDriver();
        ExtentTestContext.createTest(scenario.getName());
        ExtentLogger.info("Scenario started: " + scenario.getName());
    }
 
    @After
    public void afterScenario(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                String b64 = DriverFactory.getScreenshotBase64();
                ExtentLogger.fail("Scenario FAILED");
 
                if (b64 != null) {
                    ExtentTestContext.getTest()
                        .fail("Screenshot on failure",
                              MediaEntityBuilder.createScreenCaptureFromBase64String(b64).build());
                }
            } else {
                ExtentLogger.pass("Scenario PASSED");
            }
        } finally {
            DriverFactory.quitDriver();
            ExtentTestContext.remove();
        }
    }
 
    @AfterAll
    public static void afterAll() {
        ExtentManager.getExtent().flush();
        System.out.println("\n Extent report generated at: " + ExtentManager.getReportPath());
    }
}