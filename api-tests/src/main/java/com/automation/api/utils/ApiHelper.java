package com.automation.api.utils;

import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.hamcrest.Matchers.*;
import static org.testng.Assert.*;

import java.security.SecureRandom;

public class ApiHelper {

    private static final Logger logger = LoggerFactory.getLogger(ApiHelper.class);

    public static void validateStatusCode(Response response, int expectedStatusCode) {
        logger.debug("Validating status code. Expected: {}, Actual: {}",
                    expectedStatusCode, response.getStatusCode());
        assertEquals(response.getStatusCode(), expectedStatusCode, 
                    "Status code mismatch");
    }

    public static void validateFieldExists(Response response, String fieldPath) {
        logger.debug("Validating field exists: {}", fieldPath);
        response.then().body(fieldPath, notNullValue());
    }

    public static boolean validateFieldValue(Response response, String fieldPath, Object expectedValue) {
        logger.debug("Validating field '{}' has value: {}", fieldPath, expectedValue);
        response.then().body(fieldPath, equalTo(expectedValue));
        return true;
    }

    public static <T> T extractField(Response response, String fieldPath, Class<T> type) {
        logger.debug("Extracting field: {}", fieldPath);
        return response.jsonPath().getObject(fieldPath, type);
    }

    public static String extractFieldAsString(Response response, String fieldPath) {
        logger.debug("Extracting field as String: {}", fieldPath);
        return response.jsonPath().getString(fieldPath);
    }

    public static void validateJsonResponse(Response response) {
        logger.debug("Validating Content Type for JSON in the response");
        assertTrue(response.getContentType().contains("json"), 
                  "Content Type of the response is not JSON");
    }

    public static void validateArraySize(Response response, String arrayPath, int expectedSize) {
        logger.debug("Validating array '{}' size. Expected: {}", arrayPath, expectedSize);
        response.then().body(arrayPath, hasSize(expectedSize));
    }

    public static void validateAuthorization(Response response, boolean expectedAuthorized) {
        logger.debug("Validating authorization result is: {}", expectedAuthorized);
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

    public static String randomString(int length) {
        SecureRandom random = new SecureRandom();
        return random.ints(length, 'A', 'Z' + 1)
                .collect(StringBuilder::new,
                        StringBuilder::appendCodePoint,
                        StringBuilder::append)
                .toString();
    }

}
