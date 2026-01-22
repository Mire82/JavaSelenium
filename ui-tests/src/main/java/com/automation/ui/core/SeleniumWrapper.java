package com.automation.ui.core;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class SeleniumWrapper {
    
    private static final Logger logger = LoggerFactory.getLogger(SeleniumWrapper.class);
    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final int DEFAULT_TIMEOUT = 10;
    
    public SeleniumWrapper(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
    }

    public void navigateTo(String url) {
        logger.debug("Navigating to URL: {}", url);
        driver.get(url);
    }

    public void click(By locator) {
        try {
            logger.debug("Clicking on element: {}", locator);
            WebElement element = waitForElementToBeClickable(locator);
            element.click();
        } catch (Exception e) {
            logger.error("Failed to click on element: {}", locator, e);
            throw new RuntimeException("Click failed: " + locator, e);
        }
    }

    public void type(By locator, String text) {
        try {
            logger.debug("Typing '{}' into element: {}", text, locator);
            WebElement element = waitForElementVisible(locator);
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            logger.error("Failed to type into element: {}", locator, e);
            throw new RuntimeException("Type failed: " + locator, e);
        }
    }

    public String getText(By locator) {
        try {
            logger.debug("Getting text from element: {}", locator);
            WebElement element = waitForElementVisible(locator);
            return element.getText();
        } catch (Exception e) {
            logger.error("Failed to get text from element: {}", locator, e);
            throw new RuntimeException("Get text failed: " + locator, e);
        }
    }

    public boolean isDisplayed(By locator) {
        try {
            logger.debug("Checking if element is displayed: {}", locator);
            WebElement element = driver.findElement(locator);
            return element.isDisplayed();
        } catch (NoSuchElementException e) {
            logger.debug("Element not found: {}", locator);
            return false;
        } catch (Exception e) {
            logger.error("Error checking element visibility: {}", locator, e);
            return false;
        }
    }

    public WebElement waitForElementVisible(By locator) {
        try {
            logger.debug("Waiting for element to be visible: {}", locator);
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (Exception e) {
            logger.error("Element not visible within timeout: {}", locator, e);
            throw new RuntimeException("Wait for visibility failed: " + locator, e);
        }
    }

    public WebElement waitForElementToBeClickable(By locator) {
        try {
            logger.debug("Waiting for element to be clickable: {}", locator);
            return wait.until(ExpectedConditions.elementToBeClickable(locator));
        } catch (Exception e) {
            logger.error("Element not clickable within timeout: {}", locator, e);
            throw new RuntimeException("Wait for clickable failed: " + locator, e);
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void sendKeys(By locator, String text) {
        try {
            logger.debug("Sending keys '{}' to element: {}", text, locator);
            WebElement element = waitForElementVisible(locator);
            element.sendKeys(text);
        } catch (Exception e) {
            logger.error("Failed to send keys to element: {}", locator, e);
            throw new RuntimeException("SendKeys failed: " + locator, e);
        }
    }
}
