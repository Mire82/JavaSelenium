package com.automation.ui.base;

import com.automation.ui.core.DriverFactory;
import com.automation.ui.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

// All UI test classes extend
public class BaseTest {
    
    protected static final Logger logger = LoggerFactory.getLogger(BaseTest.class);
    protected WebDriver driver;
    protected String baseUrl;
    
    @BeforeMethod
    public void setUp() {
        logger.debug("Setting up test");
        driver = DriverFactory.getDriver();
        baseUrl = ConfigReader.getBaseUrl();
        logger.debug("Base URL: {}", baseUrl);
    }
    
    @AfterMethod
    public void tearDown() {
        logger.debug("Tearing down test");
        DriverFactory.quitDriver();
    }

    protected void navigateTo(String path) {
        String url = baseUrl + path;
        logger.debug("Navigating to: {}", url);
        driver.get(url);
    }
}
