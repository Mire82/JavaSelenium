package com.automation.ui.core;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.List;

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
        logger.info("Navigating to URL: {}", url);
        driver.get(url);
    }

    public void click(By locator) {
        try {
            logger.info("Clicking on element: {}", locator);
            WebElement element = waitForElementToBeClickable(locator);
            element.click();
        } catch (Exception e) {
            logger.error("Failed to click on element: {}", locator, e);
            throw new RuntimeException("Click failed: " + locator, e);
        }
    }

    public void type(By locator, String text) {
        try {
            logger.info("Typing '{}' into element: {}", text, locator);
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
            logger.info("Getting text from element: {}", locator);
            WebElement element = waitForElementVisible(locator);
            return element.getText();
        } catch (Exception e) {
            logger.error("Failed to get text from element: {}", locator, e);
            throw new RuntimeException("Get text failed: " + locator, e);
        }
    }

    public boolean isDisplayed(By locator) {
        try {
            logger.info("Checking if element is displayed: {}", locator);
            WebElement element = driver.findElement(locator);
            return element.isDisplayed();
        } catch (NoSuchElementException e) {
            logger.info("Element not found: {}", locator);
            return false;
        } catch (Exception e) {
            logger.error("Error checking element visibility: {}", locator, e);
            return false;
        }
    }

    public boolean isEnabled(By locator) {
        try {
            logger.info("Checking if element is enabled: {}", locator);
            WebElement element = driver.findElement(locator);
            return element.isEnabled();
        } catch (Exception e) {
            logger.error("Error checking element enabled state: {}", locator, e);
            return false;
        }
    }

    public boolean isSelected(By locator) {
        try {
            logger.info("Checking if element is selected: {}", locator);
            WebElement element = driver.findElement(locator);
            return element.isSelected();
        } catch (Exception e) {
            logger.error("Error checking element selected state: {}", locator, e);
            return false;
        }
    }

    public void selectByVisibleText(By locator, String text) {
        try {
            logger.info("Selecting option '{}' from dropdown: {}", text, locator);
            WebElement element = waitForElementVisible(locator);
            Select select = new Select(element);
            select.selectByVisibleText(text);
        } catch (Exception e) {
            logger.error("Failed to select option from dropdown: {}", locator, e);
            throw new RuntimeException("Select failed: " + locator, e);
        }
    }

    public void selectByValue(By locator, String value) {
        try {
            logger.info("Selecting option by value '{}' from dropdown: {}", value, locator);
            WebElement element = waitForElementVisible(locator);
            Select select = new Select(element);
            select.selectByValue(value);
        } catch (Exception e) {
            logger.error("Failed to select option from dropdown: {}", locator, e);
            throw new RuntimeException("Select failed: " + locator, e);
        }
    }

    public List<WebElement> getElements(By locator) {
        try {
            logger.info("Getting all elements: {}", locator);
            return driver.findElements(locator);
        } catch (Exception e) {
            logger.error("Failed to get elements: {}", locator, e);
            throw new RuntimeException("Get elements failed: " + locator, e);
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

    public boolean waitForTextPresent(By locator, String text) {
        try {
            logger.debug("Waiting for text '{}' in element: {}", text, locator);
            return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
        } catch (Exception e) {
            logger.error("Text not present within timeout: {}", locator, e);
            return false;
        }
    }

    public boolean waitForTitleContains(String title) {
        try {
            logger.debug("Waiting for page title to contain: {}", title);
            return wait.until(ExpectedConditions.titleContains(title));
        } catch (Exception e) {
            logger.error("Title not found within timeout: {}", title, e);
            return false;
        }
    }


    
    /**
     * Get current URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    
    /**
     * Get page title
     */
    public String getTitle() {
        return driver.getTitle();
    }
    
    /**
     * Refresh page
     */
    public void refresh() {
        logger.info("Refreshing page");
        driver.navigate().refresh();
    }
    
    /**
     * Navigate back
     */
    public void navigateBack() {
        logger.info("Navigating back");
        driver.navigate().back();
    }
    
    /**
     * Navigate forward
     */
    public void navigateForward() {
        logger.info("Navigating forward");
        driver.navigate().forward();
    }
    
    /**
     * Scroll to element
     */
    public void scrollToElement(By locator) {
        logger.info("Scrolling to element: {}", locator);
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }
    
    /**
     * Switch to frame
     */
    public void switchToFrame(By locator) {
        logger.info("Switching to frame: {}", locator);
        WebElement frame = waitForElementVisible(locator);
        driver.switchTo().frame(frame);
    }
    
    /**
     * Switch to default content
     */
    public void switchToDefaultContent() {
        logger.info("Switching to default content");
        driver.switchTo().defaultContent();
    }
    
    /**
     * Accept alert
     */
    public void acceptAlert() {
        try {
            logger.info("Accepting alert");
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
        } catch (Exception e) {
            logger.error("Failed to accept alert", e);
            throw new RuntimeException("Accept alert failed", e);
        }
    }
    
    /**
     * Dismiss alert
     */
    public void dismissAlert() {
        try {
            logger.info("Dismissing alert");
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().dismiss();
        } catch (Exception e) {
            logger.error("Failed to dismiss alert", e);
            throw new RuntimeException("Dismiss alert failed", e);
        }
    }
    
    /**
     * Get alert text
     */
    public String getAlertText() {
        try {
            logger.info("Getting alert text");
            wait.until(ExpectedConditions.alertIsPresent());
            return driver.switchTo().alert().getText();
        } catch (Exception e) {
            logger.error("Failed to get alert text", e);
            throw new RuntimeException("Get alert text failed", e);
        }
    }
}
