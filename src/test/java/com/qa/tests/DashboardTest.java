package com.qa.tests;

import com.aventstack.extentreports.Status;
import com.qa.pages.DashboardPage;
import com.qa.utils.AssertionUtil;
import com.qa.utils.ExtentReportManager;
import org.testng.annotations.Test;

public class DashboardTest extends BaseTest {

    @Test(priority = 1, description = "TC_DASH_001 | Verify browser page title after login")
    public void testDashboardPageTitle() {
        DashboardPage dashboardPage = performValidLogin();
        ExtentReportManager.getTest().log(Status.INFO, "Checking browser page title");

        String title = dashboardPage.getTitle();
        AssertionUtil.assertEquals(title, "Swag Labs",
                "TC_DASH_001: Browser page title should be 'Swag Labs'");

        ExtentReportManager.getTest().log(Status.PASS, "Page title verified: " + title);
        logger.info("TC_DASH_001 PASSED — Title: {}", title);
    }

    @Test(priority = 2, description = "TC_DASH_002 | Verify URL after successful login")
    public void testDashboardUrl() {
        performValidLogin();
        ExtentReportManager.getTest().log(Status.INFO, "Checking current URL");

        String currentUrl = driver.getCurrentUrl();
        AssertionUtil.assertUrlContains(currentUrl, "inventory.html",
                "TC_DASH_002: URL should contain 'inventory.html'");

        ExtentReportManager.getTest().log(Status.PASS, "URL verified: " + currentUrl);
        logger.info("TC_DASH_002 PASSED — URL: {}", currentUrl);
    }

    @Test(priority = 3, description = "TC_DASH_003 | Verify at least 3 UI elements on dashboard")
    public void testDashboardUiElements() {
        DashboardPage dashboardPage = performValidLogin();
        ExtentReportManager.getTest().log(Status.INFO, "Verifying dashboard UI elements");

        AssertionUtil.assertEquals(dashboardPage.getPageHeading(), "Products",
                "TC_DASH_003: Page heading should be 'Products'");
        ExtentReportManager.getTest().log(Status.INFO, "Page heading: " + dashboardPage.getPageHeading());

        AssertionUtil.assertTrue(dashboardPage.isAppLogoDisplayed(),
                "TC_DASH_003: App logo/header should be visible");

        AssertionUtil.assertTrue(dashboardPage.isHamburgerMenuDisplayed(),
                "TC_DASH_003: Navigation hamburger menu should be visible");

        AssertionUtil.assertTrue(dashboardPage.isCartIconDisplayed(),
                "TC_DASH_003: Shopping cart icon should be visible");

        AssertionUtil.assertTrue(dashboardPage.areProductsDisplayed(),
                "TC_DASH_003: Product list section should be visible");

        ExtentReportManager.getTest().log(Status.PASS, "All 5 UI elements verified on dashboard.");
        logger.info("TC_DASH_003 PASSED");
    }

    @Test(priority = 4, description = "TC_DASH_004 | Verify products are loaded on dashboard")
    public void testProductsLoaded() {
        DashboardPage dashboardPage = performValidLogin();
        ExtentReportManager.getTest().log(Status.INFO, "Checking inventory item count");

        int count = dashboardPage.getInventoryItemCount();
        AssertionUtil.assertTrue(count > 0,
                "TC_DASH_004: Inventory should contain at least 1 product");

        ExtentReportManager.getTest().log(Status.PASS, "Products loaded: " + count + " items found.");
        logger.info("TC_DASH_004 PASSED — {} items found", count);
    }
}
