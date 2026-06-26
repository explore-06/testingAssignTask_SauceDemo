package com.qa.pages;

import com.qa.utils.WaitUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class BasePage {

    protected WebDriver driver;
    protected final Logger logger = LogManager.getLogger(getClass());

    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    protected void click(WebElement element) {
        WaitUtil.waitForClickability(driver, element);
        element.click();
        logger.debug("Clicked element: {}", element);
    }

    protected void type(WebElement element, String text) {
        WaitUtil.waitForVisibility(driver, element);
        element.clear();
        element.sendKeys(text);
        logger.debug("Typed '{}' into element", text);
    }

    protected String getText(WebElement element) {
        WaitUtil.waitForVisibility(driver, element);
        return element.getText();
    }

    protected boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
