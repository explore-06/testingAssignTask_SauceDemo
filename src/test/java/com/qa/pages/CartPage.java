package com.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends BasePage {

    @FindBy(className = "title")
    private WebElement cartTitle;

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(css = ".inventory_item_name")
    private List<WebElement> itemNames;

    @FindBy(css = ".inventory_item_price")
    private List<WebElement> itemPrices;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    public CartPage(WebDriver driver) {
        super(driver);
    }


    public String getCartPageTitle() {
        return getText(cartTitle);
    }

    public int getCartItemCount() {
        return cartItems.size();
    }

    public boolean isItemInCart(String productName) {
        for (WebElement name : itemNames) {
            if (name.getText().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    public String getFirstItemName() {
        if (!itemNames.isEmpty()) {
            return getText(itemNames.get(0));
        }
        return "";
    }

    public String getFirstItemPrice() {
        if (!itemPrices.isEmpty()) {
            return getText(itemPrices.get(0));
        }
        return "";
    }

    public boolean isCheckoutButtonDisplayed() {
        return isDisplayed(checkoutButton);
    }

    public boolean isContinueShoppingButtonDisplayed() {
        return isDisplayed(continueShoppingButton);
    }

    public DashboardPage continueShopping() {
        click(continueShoppingButton);
        return new DashboardPage(driver);
    }
}
