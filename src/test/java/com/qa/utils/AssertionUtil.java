package com.qa.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

/**
 * AssertionUtil - Wrapper around TestNG assertions with logging.
 */
public class AssertionUtil {

    private static final Logger logger = LogManager.getLogger(AssertionUtil.class);

    private AssertionUtil() {}

    public static void assertEquals(Object actual, Object expected, String message) {
        logger.info("Asserting [{}]: expected='{}', actual='{}'", message, expected, actual);
        Assert.assertEquals(actual, expected, message);
    }

    public static void assertTrue(boolean condition, String message) {
        logger.info("Asserting true [{}]: result={}", message, condition);
        Assert.assertTrue(condition, message);
    }

    public static void assertFalse(boolean condition, String message) {
        logger.info("Asserting false [{}]: result={}", message, condition);
        Assert.assertFalse(condition, message);
    }

    public static void assertContains(String actual, String expected, String message) {
        logger.info("Asserting contains [{}]: '{}' should contain '{}'", message, actual, expected);
        Assert.assertTrue(actual.contains(expected),
                message + " | Expected to contain: '" + expected + "', Actual: '" + actual + "'");
    }

    public static void assertNotNull(Object object, String message) {
        logger.info("Asserting not null [{}]", message);
        Assert.assertNotNull(object, message);
    }

    public static void assertUrlContains(String actualUrl, String expectedFragment, String message) {
        logger.info("Asserting URL contains [{}]: url='{}', fragment='{}'", message, actualUrl, expectedFragment);
        Assert.assertTrue(actualUrl.contains(expectedFragment),
                message + " | URL: '" + actualUrl + "' does not contain: '" + expectedFragment + "'");
    }
}
