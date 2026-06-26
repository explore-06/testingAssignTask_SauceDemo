package com.qa.pages;

import com.qa.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MenuPage extends BasePage {

    @FindBy(id = "react-burger-menu-btn")
    private WebElement hamburgerMenuBtn;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    @FindBy(id = "inventory_sidebar_link")
    private WebElement allItemsLink;

    @FindBy(id = "react-burger-cross-btn")
    private WebElement closeMenuBtn;

    public MenuPage(WebDriver driver) {
        super(driver);
    }


    public LoginPage logout() {
        logger.info("Opening menu and logging out");
        click(hamburgerMenuBtn);
        WaitUtil.waitForVisibility(driver, By.id("logout_sidebar_link"));
        click(logoutLink);
        logger.info("Logout successful");
        return new LoginPage(driver);
    }

    public void openMenu() {
        click(hamburgerMenuBtn);
    }

    public void closeMenu() {
        click(closeMenuBtn);
    }
}
