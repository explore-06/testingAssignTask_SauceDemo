package com.qa.tests;

import com.aventstack.extentreports.Status;
import com.qa.pages.DashboardPage;
import com.qa.utils.AssertionUtil;
import com.qa.utils.ExtentReportManager;
import com.qa.utils.TestDataReader;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(priority = 1, description = "TC_LOGIN_001 | Valid login with correct credentials")
    public void testValidLogin() {
        ExtentReportManager.getTest().log(Status.INFO, "Entering valid credentials");

        DashboardPage dashboardPage = performValidLogin();

        AssertionUtil.assertUrlContains(driver.getCurrentUrl(), "inventory",
                "TC_LOGIN_001: URL should contain 'inventory' after login");

        AssertionUtil.assertEquals(dashboardPage.getPageHeading(), "Products",
                "TC_LOGIN_001: Dashboard heading should be 'Products'");

        AssertionUtil.assertTrue(dashboardPage.isAppLogoDisplayed(),
                "TC_LOGIN_001: App logo should be visible");
        AssertionUtil.assertTrue(dashboardPage.isCartIconDisplayed(),
                "TC_LOGIN_001: Cart icon should be visible");
        AssertionUtil.assertTrue(dashboardPage.isHamburgerMenuDisplayed(),
                "TC_LOGIN_001: Hamburger menu should be visible");
        AssertionUtil.assertTrue(dashboardPage.areProductsDisplayed(),
                "TC_LOGIN_001: Products should be displayed on dashboard");

        ExtentReportManager.getTest().log(Status.PASS, "Valid login successful. Dashboard validated.");
        logger.info("TC_LOGIN_001 PASSED");
    }

    @Test(priority = 2, description = "TC_LOGIN_002 | Invalid login with wrong credentials")
    public void testInvalidLogin() {
        ExtentReportManager.getTest().log(Status.INFO, "Entering invalid credentials");

        loginPage.login(config.getInvalidUsername(), config.getInvalidPassword());

        AssertionUtil.assertTrue(loginPage.isErrorDisplayed(),
                "TC_LOGIN_002: Error message should be displayed");
        AssertionUtil.assertContains(loginPage.getErrorMessage(),
                "Username and password do not match",
                "TC_LOGIN_002: Error message text mismatch");
        AssertionUtil.assertTrue(loginPage.isLoginPageDisplayed(),
                "TC_LOGIN_002: User should remain on login page");

        ExtentReportManager.getTest().log(Status.PASS, "Invalid login correctly blocked with error message.");
        logger.info("TC_LOGIN_002 PASSED");
    }

    @Test(priority = 3, description = "TC_LOGIN_003 | Login with locked-out user account")
    public void testLockedOutUserLogin() {
        ExtentReportManager.getTest().log(Status.INFO, "Attempting login with locked_out_user");

        loginPage.login(config.getLockedUsername(), config.getValidPassword());

        AssertionUtil.assertTrue(loginPage.isErrorDisplayed(),
                "TC_LOGIN_003: Error message should be displayed for locked user");
        AssertionUtil.assertContains(loginPage.getErrorMessage(),
                "Sorry, this user has been locked out",
                "TC_LOGIN_003: Locked-out error message mismatch");

        ExtentReportManager.getTest().log(Status.PASS, "Locked-out user correctly blocked.");
        logger.info("TC_LOGIN_003 PASSED");
    }

    @DataProvider(name = "edgeCaseData")
    public Object[][] edgeCaseDataProvider() {
        return TestDataReader.getEdgeCaseDataProvider();
    }

    @Test(priority = 4,
          dataProvider = "edgeCaseData",
          description = "TC_LOGIN_004–009 | Edge case login scenarios")
    public void testLoginEdgeCases(String username, String password, String expectedError) {
        String label = username.isEmpty() && password.isEmpty() ? "empty-both"
                     : username.isEmpty() ? "empty-username"
                     : password.isEmpty() ? "empty-password"
                     : "invalid-input";

        ExtentReportManager.getTest().log(Status.INFO,
                "Edge case: username='" + username + "' | expected error contains: '" + expectedError + "'");

        loginPage.login(username, password);

        AssertionUtil.assertTrue(loginPage.isErrorDisplayed(),
                "Edge case [" + label + "]: Error message should be shown");
        AssertionUtil.assertContains(loginPage.getErrorMessage(), expectedError,
                "Edge case [" + label + "]: Error message mismatch");
        AssertionUtil.assertTrue(loginPage.isLoginPageDisplayed(),
                "Edge case [" + label + "]: User should remain on login page");

        logger.info("Edge case [{}] passed", label);
    }
}
