package com.automation.api.tests;

import com.automation.api.base.ApiTestBase;

import org.testng.annotations.Test;

public class BookStoreApiTest extends ApiTestBase {
    @Test(description = "first test")
    public void emptyTest() {
        logger.info("starting bookstore");
    }
}
