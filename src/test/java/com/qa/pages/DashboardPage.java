package com.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class DashboardPage extends BasePage {

    @FindBy(className = "app_logo")
    private WebElement appLogo;

    @FindBy(className = "title")
    private WebElement pageHeading;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement hamburgerMenuBtn;

    @FindBy(className = "shopping_cart_link")
    private WebElement shoppingCartIcon;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(className = "inventory_item")
    private List<WebElement> inventoryItems;

    @FindBy(css = ".inventory_item_name")
    private List<WebElement> productNames;

    @FindBy(css = ".inventory_item_price")
    private List<WebElement> productPrices;

    @FindBy(css = ".btn_inventory")
    private List<WebElement> addToCartButtons;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement burgerMenuButton;

    public DashboardPage(WebDriver driver) {
        super(driver);
    }


    public DashboardPage addFirstItemToCart() {
        logger.info("Adding first item to cart");
        click(addToCartButtons.get(0));
        return this;
    }

    public DashboardPage addItemToCartByName(String productName) {
        for (int i = 0; i < productNames.size(); i++) {
            if (productNames.get(i).getText().equals(productName)) {
                logger.info("Adding '{}' to cart", productName);
                click(addToCartButtons.get(i));
                return this;
            }
        }
        throw new RuntimeException("Product not found on dashboard: " + productName);
    }

    public CartPage goToCart() {
        click(shoppingCartIcon);
        logger.info("Navigated to cart page");
        return new CartPage(driver);
    }

    public void openMenu() {
        click(burgerMenuButton);
    }


    public String getPageHeading() {
        return getText(pageHeading);
    }

    public boolean isAppLogoDisplayed() {
        return isDisplayed(appLogo);
    }

    public boolean isHamburgerMenuDisplayed() {
        return isDisplayed(hamburgerMenuBtn);
    }

    public boolean isCartIconDisplayed() {
        return isDisplayed(shoppingCartIcon);
    }

    public boolean areProductsDisplayed() {
        return !inventoryItems.isEmpty();
    }

    public int getInventoryItemCount() {
        return inventoryItems.size();
    }

    public String getCartBadgeCount() {
        return isDisplayed(cartBadge) ? getText(cartBadge) : "0";
    }

    public boolean isCartBadgeDisplayed() {
        return isDisplayed(cartBadge);
    }

    public String getFirstProductName() {
        return getText(productNames.get(0));
    }
}
