package com.automation.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.TimeUnit;
import com.automation.ui.utils.ConfigReader;

public class UploadDownloadPage extends BasePage {

    private static final Logger logger = LoggerFactory.getLogger(UploadDownloadPage.class);
    private static final String DOWNLOAD_DIR = System.getProperty("user.home") + "/Downloads";
    private static final int DOWNLOAD_TIMEOUT_SECONDS = Integer.parseInt(ConfigReader.getTimeout());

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
    
    public void downloadFile() {
        selenium.click(downloadButton);
    }
    
    public UploadDownloadPage uploadFile(String filePath) {
        selenium.type(uploadFileInput, filePath);
        return this;
    }

    // Methods
    public boolean isDownloadButtonDisplayed() {
        return selenium.isDisplayed(downloadButton);
    }

    public boolean waitForFileDownload(String fileName, int timeoutSeconds) {
        logger.info("Waiting for file download: {}", fileName);
        Path filePath = Paths.get(DOWNLOAD_DIR, fileName);
        File file = filePath.toFile();
        logger.info("File download started: {}", file.getAbsolutePath());
        logger.info("File download finished: {}", filePath);
        logger.info("File download finished: {}", file);
        
        long startTime = System.currentTimeMillis();
        long timeoutMillis = TimeUnit.SECONDS.toMillis(timeoutSeconds);
        
        while (System.currentTimeMillis() - startTime < timeoutMillis) {
            if (file.exists() && file.length() > 0) {
                logger.info("File downloaded successfully: {}", fileName);
                return true;
            }
            
            try {
                Thread.sleep(500); // Check every 500ms
            } catch (InterruptedException e) {
                logger.error("Thread interrupted while waiting for download", e);
                Thread.currentThread().interrupt();
                return false;
            }
        }
        
        logger.error("File download timeout: {}", fileName);
        return false;
    }
    
    // Download with the default timeout
    public boolean waitForFileDownload(String fileName) {
        return waitForFileDownload(fileName, DOWNLOAD_TIMEOUT_SECONDS);
    }

    public boolean isFileDownloaded(String fileName) {
        Path filePath = Paths.get(DOWNLOAD_DIR, fileName);
        boolean exists = Files.exists(filePath);
        logger.info("File {} exists: {}", fileName, exists);
        return exists;
    }

    public void deleteDownloadedFile(String fileName) {
        Path filePath = Paths.get(DOWNLOAD_DIR, fileName);
        try {
            if (Files.exists(filePath)) {
                Files.delete(filePath);
                logger.info("Deleted file: {}", fileName);
            }
        } catch (Exception e) {
            logger.error("Error deleting file: {}", fileName, e);
        }
    }
}
