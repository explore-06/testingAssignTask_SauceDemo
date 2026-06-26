package com.qa.tests;

import com.aventstack.extentreports.Status;
import com.qa.pages.DashboardPage;
import com.qa.pages.LoginPage;
import com.qa.pages.MenuPage;
import com.qa.utils.AssertionUtil;
import com.qa.utils.ExtentReportManager;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {

    @Test(priority = 1, description = "TC_LOGOUT_001 | Logout and verify redirect to login page")
    public void testLogoutRedirectsToLogin() {
        DashboardPage dashboardPage = performValidLogin();
        ExtentReportManager.getTest().log(Status.INFO, "Logged in. Initiating logout.");

        AssertionUtil.assertUrlContains(driver.getCurrentUrl(), "inventory",
                "TC_LOGOUT_001: Should be on inventory page before logout");

        MenuPage menuPage = new MenuPage(driver);
        LoginPage returnedLoginPage = menuPage.logout();

        AssertionUtil.assertUrlContains(driver.getCurrentUrl(), "saucedemo.com",
                "TC_LOGOUT_001: Should be redirected to login URL after logout");
        AssertionUtil.assertTrue(returnedLoginPage.isLoginPageDisplayed(),
                "TC_LOGOUT_001: Login page should be displayed after logout");
        AssertionUtil.assertTrue(returnedLoginPage.isUsernameFieldDisplayed(),
                "TC_LOGOUT_001: Username field should be visible on login page");
        AssertionUtil.assertTrue(returnedLoginPage.isPasswordFieldDisplayed(),
                "TC_LOGOUT_001: Password field should be visible on login page");

        ExtentReportManager.getTest().log(Status.PASS, "Logout successful. Redirected to login page.");
        logger.info("TC_LOGOUT_001 PASSED");
    }

    @Test(priority = 2, description = "TC_LOGOUT_002 | Protected page cannot be accessed after logout")
    public void testProtectedPageNotAccessibleAfterLogout() {
        DashboardPage dashboardPage = performValidLogin();
        ExtentReportManager.getTest().log(Status.INFO, "Logged in. Will logout then try to access inventory.");

        MenuPage menuPage = new MenuPage(driver);
        menuPage.logout();
        ExtentReportManager.getTest().log(Status.INFO, "Logged out successfully.");

        driver.get(config.getBaseUrl() + "inventory.html");
        ExtentReportManager.getTest().log(Status.INFO,
                "Attempted direct navigation to inventory.html after logout.");

        String currentUrl = driver.getCurrentUrl();
        boolean redirectedToLogin = !currentUrl.contains("inventory.html")
                || new LoginPage(driver).isLoginPageDisplayed();

        AssertionUtil.assertTrue(redirectedToLogin,
                "TC_LOGOUT_002: User should not be able to access inventory page after logout");

        ExtentReportManager.getTest().log(Status.PASS,
                "Protected page access correctly blocked after logout. URL: " + currentUrl);
        logger.info("TC_LOGOUT_002 PASSED — Current URL after direct access attempt: {}", currentUrl);
    }
}
