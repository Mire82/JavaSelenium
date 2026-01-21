package com.automation.ui.tests;

import com.automation.ui.base.BaseTest;
import com.automation.ui.pages.UploadDownloadPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UploadDownloadTest extends BaseTest {
    @Test
    public void uploadDownloadTest() throws InterruptedException {  }
    @Test(description = "Verify upload/download page loads successfully")
    public void testEmptyCredentials() {
        logger.info("Starting test: testEmptyCredentials");

        UploadDownloadPage uploadDownloadPage = new UploadDownloadPage(driver);
        navigateTo("/upload-download");

        Assert.assertTrue(uploadDownloadPage.isAt(), "Not on upload/download page");
        Assert.assertTrue(uploadDownloadPage.isDownloadButtonDisplayed(), "Download button not displayed");
    }
}
