package com.automation.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UploadDownloadPage extends BasePage {

    // Constructor
    public UploadDownloadPage(WebDriver driver) {
        super(driver);
    }
    // Locators
    private final By downloadButton = By.id("downloadButton");
    private final By uploadFileInput = By.id("uploadFile");


    
    @Override
    public boolean isAt() {
        try {
            selenium.waitForElementVisible(downloadButton);
            return selenium.getCurrentUrl().contains("/upload-download");
        } catch (Exception e) {
            return false;
        }
    }
    
    public UploadDownloadPage downloadFile() {
        selenium.click(downloadButton);
        return this;
    }
    
    public UploadDownloadPage uploadFile(String filePath) {
        selenium.type(uploadFileInput, filePath);
        return this;
    }

    // Methods
    public boolean isDownloadButtonDisplayed() {
        return selenium.isDisplayed(downloadButton);
    }
}
