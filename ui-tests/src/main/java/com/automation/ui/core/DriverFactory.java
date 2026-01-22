package com.automation.ui.core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class DriverFactory {
    
    private static final Logger logger = LoggerFactory.getLogger(DriverFactory.class);
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public static WebDriver getDriver() {
        if (driverThreadLocal.get() == null) {
            String browser = System.getProperty("browser", "chrome");
            driverThreadLocal.set(createDriver(browser));
        }
        return driverThreadLocal.get();
    }

    private static WebDriver createDriver(String browser) {
        WebDriver driver;
        
        logger.debug("Creating WebDriver for browser: {}", browser);
        
        switch (browser.toLowerCase()) {
            case "chrome":
                driver = createChromeDriver();
                break;
            case "chrome-headless":
                driver = createChromeHeadlessDriver();
                break;
            default:
                logger.warn("Unknown browser '{}', defaulting to Chrome", browser);
                driver = createChromeDriver();
        }
        
        // Set implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        
        return driver;
    }

    private static WebDriver createChromeDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-logging"});
        return new ChromeDriver(options);
    }
    
    private static WebDriver createChromeHeadlessDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-logging"});
        options.setExperimentalOption("useAutomationExtension", false);
        return new ChromeDriver(options);
    }
    
    public static void quitDriver() {
        if (driverThreadLocal.get() != null) {
            logger.debug("Quitting WebDriver");
            driverThreadLocal.get().quit();
            driverThreadLocal.remove();
        }
    }
}
