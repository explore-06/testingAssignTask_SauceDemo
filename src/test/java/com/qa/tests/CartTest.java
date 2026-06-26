package com.qa.tests;

import com.aventstack.extentreports.Status;
import com.qa.pages.CartPage;
import com.qa.pages.DashboardPage;
import com.qa.utils.AssertionUtil;
import com.qa.utils.ExtentReportManager;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

	@Test(priority = 1, description = "TC_CART_001 | Add item to cart and verify cart badge count")
    public void testAddItemToCartAndVerifyBadge() {
        DashboardPage dashboardPage = performValidLogin();
        ExtentReportManager.getTest().log(Status.INFO, "Logged in. Adding first item to cart.");

        String firstProductName = dashboardPage.getFirstProductName();
        dashboardPage.addFirstItemToCart();

        // Verify badge is displayed and shows count of 1
        AssertionUtil.assertTrue(dashboardPage.isCartBadgeDisplayed(),
                "TC_CART_001: Cart badge should be visible after adding item");
        AssertionUtil.assertEquals(dashboardPage.getCartBadgeCount(), "1",
                "TC_CART_001: Cart badge should show count of 1");

        ExtentReportManager.getTest().log(Status.PASS,
                "Item '" + firstProductName + "' added. Cart badge = 1.");
        logger.info("TC_CART_001 PASSED — Product: {}", firstProductName);
    }

    @Test(priority = 2, description = "TC_CART_002 | Open cart and validate selected item details")
    public void testCartItemDetails() {
        DashboardPage dashboardPage = performValidLogin();
        ExtentReportManager.getTest().log(Status.INFO, "Adding Sauce Labs Backpack to cart by name");

        String targetProduct = "Sauce Labs Backpack";
        dashboardPage.addItemToCartByName(targetProduct);

        CartPage cartPage = dashboardPage.goToCart();

        // Verify cart URL
        AssertionUtil.assertUrlContains(driver.getCurrentUrl(), "cart",
                "TC_CART_002: URL should contain 'cart'");

        // Verify cart page title
        AssertionUtil.assertEquals(cartPage.getCartPageTitle(), "Your Cart",
                "TC_CART_002: Cart page title should be 'Your Cart'");

        // Verify item count
        AssertionUtil.assertEquals(cartPage.getCartItemCount(), 1,
                "TC_CART_002: Cart should contain exactly 1 item");

        // Verify the correct item is in cart
        AssertionUtil.assertTrue(cartPage.isItemInCart(targetProduct),
                "TC_CART_002: '" + targetProduct + "' should be in cart");

        ExtentReportManager.getTest().log(Status.PASS,
                "Cart validated. Item '" + targetProduct + "' found in cart.");
        logger.info("TC_CART_002 PASSED");
    }

    // ──────────────────────────────────────────────────────────────────────────
    // TC_CART_003 — Cart Page UI Elements
    // ──────────────────────────────────────────────────────────────────────────
    @Test(priority = 3, description = "TC_CART_003 | Verify cart page UI elements (checkout, continue shopping)")
    public void testCartPageUiElements() {
        DashboardPage dashboardPage = performValidLogin();
        dashboardPage.addFirstItemToCart();
        CartPage cartPage = dashboardPage.goToCart();

        ExtentReportManager.getTest().log(Status.INFO, "Verifying cart page UI elements");

        AssertionUtil.assertTrue(cartPage.isCheckoutButtonDisplayed(),
                "TC_CART_003: Checkout button should be visible");
        AssertionUtil.assertTrue(cartPage.isContinueShoppingButtonDisplayed(),
                "TC_CART_003: Continue Shopping button should be visible");
        AssertionUtil.assertTrue(cartPage.getCartItemCount() > 0,
                "TC_CART_003: Cart should contain at least one item");

        ExtentReportManager.getTest().log(Status.PASS, "Cart page UI elements verified.");
        logger.info("TC_CART_003 PASSED");
    }
}
