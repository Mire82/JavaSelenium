package com.automation.api.base;

import com.automation.api.client.RestClient;
import com.automation.api.config.ApiConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;


public class ApiTestBase {
    
    protected static final Logger logger = LoggerFactory.getLogger(ApiTestBase.class);
    protected RestClient restClient;
    
    @BeforeClass
    public void setUp() {
        logger.debug("Setting up API test");
        restClient = new RestClient(ApiConfig.getBaseUri());
    }
    
    @AfterMethod
    public void tearDown() {
        logger.debug("Resetting RestClient for next test");
        // Create a fresh RestClient instance to avoid state pollution between tests
        restClient = new RestClient(ApiConfig.getBaseUri());
    }
}
