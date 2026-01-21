package com.automation.api.base;

import com.automation.api.client.RestClient;
import com.automation.api.config.ApiConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.BeforeClass;

/**
 * Base test class for API tests
 */
public class ApiTestBase {
    
    protected static final Logger logger = LoggerFactory.getLogger(ApiTestBase.class);
    protected RestClient restClient;
    
    @BeforeClass
    public void setUp() {
        logger.info("Setting up API test");
        restClient = new RestClient(ApiConfig.getBaseUri());
    }
}
