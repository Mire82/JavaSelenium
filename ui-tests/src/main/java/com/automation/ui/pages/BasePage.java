package com.automation.ui.pages;

import com.automation.ui.core.SeleniumWrapper;
import org.openqa.selenium.WebDriver;

// All UI Page classes extend this page
public abstract class BasePage {
    
    protected WebDriver driver;
    protected SeleniumWrapper selenium;
    
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.selenium = new SeleniumWrapper(driver);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
    
    // Implemented by child classes
    public abstract boolean isAt();
}
