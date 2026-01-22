package com.automation.ui.tests;

import com.automation.ui.base.BaseTest;
import com.automation.ui.pages.UploadDownloadPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UploadDownloadTest extends BaseTest {
    @Test(description = "Verify upload/download page loads successfully")
    public void verifyUploadDownloadPageLoadsSuccessfully() {
        logger.debug("Starting test: testSuccessfulLoad");
        UploadDownloadPage uploadDownloadPage = new UploadDownloadPage(driver);
        // Navigate to page
        navigateTo("/upload-download");
        Assert.assertTrue(uploadDownloadPage.isAt(), "Not on upload/download page");
        Assert.assertTrue(uploadDownloadPage.isDownloadButtonDisplayed(), "Download button not displayed");
    }

    @Test(description = "Download file")
    public void verifyDownloadFile() {
        logger.debug("Starting test: testSuccessfulDownload");
        UploadDownloadPage uploadDownloadPage = new UploadDownloadPage(driver);
        // Navigate to page
        navigateTo("/upload-download");
        Assert.assertTrue(uploadDownloadPage.isDownloadButtonDisplayed(), "Download button not displayed");
        // Download the file
        uploadDownloadPage.downloadFile();
        Assert.assertTrue(uploadDownloadPage.waitForFileDownload("sampleFile.jpeg"), "File not downloaded");
        Assert.assertTrue(uploadDownloadPage.isFileDownloaded("sampleFile.jpeg"), "File not present in Downloads");
        // Cleanup
        uploadDownloadPage.deleteDownloadedFile("sampleFile.jpeg");
        Assert.assertFalse(uploadDownloadPage.isFileDownloaded("sampleFile.jpeg"), "File present in Downloads");
    }

    @Test(description = "Upload file")
    public void verifyUploadFile() {
        logger.debug("Starting test: testSuccessfulUpload");
        UploadDownloadPage uploadDownloadPage = new UploadDownloadPage(driver);
        // Navigate to page
        navigateTo("/upload-download");
        Assert.assertTrue(uploadDownloadPage.isUploadButtonDisplayed(), "Upload button not displayed");
        Assert.assertFalse(uploadDownloadPage.isFileUploaded(), "There is a file uploaded");
        // Upload the file
        uploadDownloadPage.uploadFile("uploadFile.jpg");
        Assert.assertTrue(uploadDownloadPage.isFileUploaded(), "File not uploaded");
    }
}
