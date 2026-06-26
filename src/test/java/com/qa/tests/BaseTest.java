package com.qa.tests;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.qa.config.ConfigReader;
import com.qa.pages.LoginPage;
import com.qa.utils.DriverManager;
import com.qa.utils.ExtentReportManager;
import com.qa.utils.ScreenshotUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

public class BaseTest {

    protected static final Logger logger = LogManager.getLogger(BaseTest.class);
    protected static final ConfigReader config = ConfigReader.getInstance();
    protected WebDriver driver;
    protected LoginPage loginPage;

    @BeforeSuite(alwaysRun = true)
    public void initReport() {
        ExtentReportManager.getExtentReports();
        logger.info("=== Test Suite Started ===");
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp(java.lang.reflect.Method method) {
        driver = DriverManager.initDriver();
        loginPage = new LoginPage(driver);
        loginPage.navigateTo(config.getBaseUrl());

        ExtentTest test = ExtentReportManager.createTest(
                method.getName(),
                method.isAnnotationPresent(Test.class)
                        ? method.getAnnotation(Test.class).description()
                        : ""
        );
        test.log(Status.INFO, "Browser: " + config.getBrowser() + " | URL: " + config.getBaseUrl());
        logger.info("=== Starting test: {} ===", method.getName());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        ExtentTest test = ExtentReportManager.getTest();

        if (result.getStatus() == ITestResult.FAILURE) {
            // Capture screenshot on failure and attach to report
            String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getName());
            String base64 = ScreenshotUtil.captureScreenshotAsBase64(driver);
            if (test != null) {
                test.fail(result.getThrowable());
                test.addScreenCaptureFromBase64String(base64, "Failure Screenshot");
                logger.error("Test FAILED: {} | Screenshot: {}", result.getName(), screenshotPath);
            }
        } else if (result.getStatus() == ITestResult.SKIP) {
            if (test != null) test.skip(result.getThrowable());
            logger.warn("Test SKIPPED: {}", result.getName());
        } else {
            if (test != null) test.pass("Test passed successfully.");
            logger.info("Test PASSED: {}", result.getName());
        }

        DriverManager.quitDriver();
        logger.info("=== Test completed: {} ===", result.getName());
    }

    @AfterSuite(alwaysRun = true)
    public void flushReport() {
        ExtentReportManager.flushReports();
        logger.info("=== Test Suite Finished — Report generated ===");
    }

    protected com.qa.pages.DashboardPage performValidLogin() {
        loginPage.login(config.getValidUsername(), config.getValidPassword());
        return new com.qa.pages.DashboardPage(driver);
    }
}
