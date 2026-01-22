package com.automation.api.utils;

import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.hamcrest.Matchers.*;
import static org.testng.Assert.*;

public class ApiHelper {

    private static final Logger logger = LoggerFactory.getLogger(ApiHelper.class);

    public static void validateStatusCode(Response response, int expectedStatusCode) {
        logger.info("Validating status code. Expected: {}, Actual: {}", 
                    expectedStatusCode, response.getStatusCode());
        assertEquals(response.getStatusCode(), expectedStatusCode, 
                    "Status code mismatch");
    }

    public static void validateFieldExists(Response response, String fieldPath) {
        logger.info("Validating field exists: {}", fieldPath);
        response.then().body(fieldPath, notNullValue());
    }

    public static void validateFieldValue(Response response, String fieldPath, Object expectedValue) {
        logger.info("Validating field '{}' has value: {}", fieldPath, expectedValue);
        response.then().body(fieldPath, equalTo(expectedValue));
    }

    public static void validateResponseTime(Response response, long maxTimeInMs) {
        long responseTime = response.getTime();
        logger.info("Validating response time. Actual: {}ms, Max: {}ms", responseTime, maxTimeInMs);
        assertTrue(responseTime < maxTimeInMs, 
                  String.format("Response time %dms exceeded maximum %dms", responseTime, maxTimeInMs));
    }

    public static void validateContentType(Response response, String expectedContentType) {
        String actualContentType = response.getContentType();
        logger.info("Validating content type. Expected: {}, Actual: {}", 
                    expectedContentType, actualContentType);
        assertTrue(actualContentType.contains(expectedContentType), 
                  "Content type mismatch");
    }

    public static <T> T extractField(Response response, String fieldPath, Class<T> type) {
        logger.info("Extracting field: {}", fieldPath);
        return response.jsonPath().getObject(fieldPath, type);
    }

    public static String extractFieldAsString(Response response, String fieldPath) {
        logger.info("Extracting field as String: {}", fieldPath);
        return response.jsonPath().getString(fieldPath);
    }

    public static void validateJsonResponse(Response response) {
        logger.info("Validating JSON response");
        assertTrue(response.getContentType().contains("json"), 
                  "Response is not JSON");
    }

    public static void validateArraySize(Response response, String arrayPath, int expectedSize) {
        logger.info("Validating array '{}' size. Expected: {}", arrayPath, expectedSize);
        response.then().body(arrayPath, hasSize(expectedSize));
    }

    public static void validateArrayNotEmpty(Response response, String arrayPath) {
        logger.info("Validating array '{}' is not empty", arrayPath);
        response.then().body(arrayPath, not(empty()));
    }

    public static void validateAuthorization(Response response, boolean expectedAuthorized) {
        logger.info("Validating authorization result is: {}", expectedAuthorized);
        // Get the raw boolean value from response body
        String body = response.getBody().asString().trim();
        boolean actualAuthorized = Boolean.parseBoolean(body);
        if (actualAuthorized != expectedAuthorized) {
            throw new RuntimeException(String.format(
                    "Authorization validation failed! Expected: %s but got: %s", expectedAuthorized, actualAuthorized
            ));
        }
    }

    public static void logResponse(Response response) {
        logger.info("=== Response Details ===");
        logger.info("Status Code: {}", response.getStatusCode());
        logger.info("Status Line: {}", response.getStatusLine());
        logger.info("Content Type: {}", response.getContentType());
        logger.info("Response Time: {}ms", response.getTime());
        logger.info("Response Body: {}", response.getBody().asString());
    }
}
