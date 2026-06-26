package com.qa.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.qa.config.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class ExtentReportManager {

    private static final Logger logger = LogManager.getLogger(ExtentReportManager.class);
    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> extentTestThread = new ThreadLocal<>();

    private ExtentReportManager() {}

    public static synchronized ExtentReports getExtentReports() {
        if (extent == null) {
            String reportPath = ConfigReader.getInstance().getReportPath();
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setTheme(Theme.DARK);
            sparkReporter.config().setDocumentTitle("QA Automation Test Report");
            sparkReporter.config().setReportName("SauceDemo E2E Automation Report");
            sparkReporter.config().setTimeStampFormat("dd MMM yyyy, HH:mm:ss");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            extent.setSystemInfo("Application", "SauceDemo");
            extent.setSystemInfo("Environment", ConfigReader.getInstance().getProperty("environment"));
            extent.setSystemInfo("Browser", ConfigReader.getInstance().getBrowser());
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Author", "QA Automation Engineer");

            logger.info("ExtentReports initialized. Report path: {}", reportPath);
        }
        return extent;
    }

    public static ExtentTest createTest(String testName, String description) {
        ExtentTest test = getExtentReports().createTest(testName, description);
        extentTestThread.set(test);
        return test;
    }

    public static ExtentTest getTest() {
        return extentTestThread.get();
    }

    public static void flushReports() {
        if (extent != null) {
            extent.flush();
            logger.info("ExtentReports flushed successfully.");
        }
    }
}
