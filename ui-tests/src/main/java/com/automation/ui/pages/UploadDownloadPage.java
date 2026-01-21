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
    private static final Path UPLOAD_DIR = Paths.get("src/test/resources");
    // Constructor
    public UploadDownloadPage(WebDriver driver) {
        super(driver);
    }
    // Locators
    private final By downloadButton = By.id("downloadButton");
    private final By uploadButton = By.id("uploadFile");
    private final By uploadedFilePath = By.id("uploadedFilePath");

    // Methods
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

    public void uploadFile(String fileName) {
        // Resolve full path safely
        Path filePath = UPLOAD_DIR.resolve(fileName);
        File file = filePath.toFile();
        if (!file.exists()) {
            throw new IllegalArgumentException("File not found: " + file.getAbsolutePath());
        }
        selenium.sendKeys(uploadButton, file.getAbsolutePath());
        logger.debug("Uploaded file: {}", file.getAbsolutePath());
    }

    public boolean isDownloadButtonDisplayed() {
        return selenium.isDisplayed(downloadButton);
    }

    public boolean isUploadButtonDisplayed() {
        return selenium.isDisplayed(uploadButton);
    }

    public boolean isFileUploaded() {
        return selenium.isDisplayed(uploadedFilePath);
    }

    public boolean waitForFileDownload(String fileName, int timeoutSeconds) {
        logger.debug("Waiting for file download: {}", fileName);
        Path filePath = Paths.get(DOWNLOAD_DIR, fileName);
        File file = filePath.toFile();
        
        long startTime = System.currentTimeMillis();
        long timeoutMillis = TimeUnit.SECONDS.toMillis(timeoutSeconds);
        
        while (System.currentTimeMillis() - startTime < timeoutMillis) {
            if (file.exists() && file.length() > 0) {
                logger.debug("File downloaded successfully: {}", fileName);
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
        logger.debug("File {} exists: {}", fileName, exists);
        return exists;
    }

    public void deleteDownloadedFile(String fileName) {
        Path filePath = Paths.get(DOWNLOAD_DIR, fileName);
        try {
            if (Files.exists(filePath)) {
                Files.delete(filePath);
                logger.debug("Deleted file: {}", fileName);
            }
        } catch (Exception e) {
            logger.error("Error deleting file: {}", fileName, e);
        }
    }
}
