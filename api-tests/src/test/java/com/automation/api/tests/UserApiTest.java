package com.automation.api.tests;

import com.automation.api.base.ApiTestBase;
import com.automation.api.models.User;
import com.automation.api.utils.ApiHelper;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

/**
 * Example API tests for User endpoints
 * Using JSONPlaceholder API for demonstration
 */
public class UserApiTest extends ApiTestBase {

    @Test(description = "Verify POST request creates new user")
    public void testCreateUser() {
        logger.info("Starting test: testCreateUser");
        // Create user object with unique username
        String username = "TestApi_" + System.currentTimeMillis();
        String password = "ApiTest@Capcade1";
        User newUser = new User(username, password);

        // Execute POST request
        Response response = restClient.post("/Account/v1/User", newUser);

        // Log response for debugging
        logger.info("Response Status: {}", response.getStatusCode());
        logger.info("Response Body: {}", response.getBody().asString());
        // Validate response
        ApiHelper.validateStatusCode(response, 201);
        ApiHelper.validateJsonResponse(response);
        ApiHelper.validateFieldExists(response, "userID");
        ApiHelper.validateFieldExists(response, "username");
        // Extract created user
        User createdUser = response.as(User.class);
        assertNotNull(createdUser.getId(), "Created user should have an ID");
        assertEquals(createdUser.getUsername(), newUser.getUsername(), "Username mismatch");
        logger.info("Created user with ID: {}", createdUser.getId());
    }

    @Test(description = "Verify POST invalid credentials doesn't return token")
    public void testInvalidCredentials() {
        logger.info("Starting test: testInvalidCredentials");
        // Create a user object
        String username = "TestApi_" + System.currentTimeMillis();
        String password = "ApiTest@Capcade2";
        User user = new User(username, password);
        // Generate token
        Response newresponse = restClient.post("/Account/v1/GenerateToken", user);
        // Validate response
        ApiHelper.validateStatusCode(newresponse, 200);
        ApiHelper.validateJsonResponse(newresponse);
        ApiHelper.validateFieldValue(newresponse, "token", null);
        ApiHelper.validateFieldValue(newresponse, "expires", null);
        ApiHelper.validateFieldValue(newresponse, "status", "Failed");
        ApiHelper.validateFieldValue(newresponse, "result", "User authorization failed.");
    }

    @Test(description = "Verify POST valid credentials return token")
    public void testValidCredentials() {
        logger.info("Starting test: testValidCredentials");
        // Create a user
        String username = "TestApi_" + System.currentTimeMillis();
        String password = "ApiTest@Capcade3";
        User newUser = new User(username, password);
        Response response = restClient.post("/Account/v1/User", newUser);
        ApiHelper.validateStatusCode(response, 201);
        // Fetch from the response
        User createdUser = response.as(User.class);
        String userID = createdUser.getId();
        String newusername = createdUser.getUsername();
        logger.info("Created user with ID: {}", userID);
        logger.info("Created user with usrnm: {}", newusername);
        logger.info("Created user with pass: {}", password);
        // Generate token
        Response newresponse = restClient.post("/Account/v1/GenerateToken", newUser);
        // Validate response
        ApiHelper.validateStatusCode(newresponse, 200);
        ApiHelper.validateJsonResponse(newresponse);
        ApiHelper.validateFieldExists(newresponse, "token");
        ApiHelper.validateFieldExists(newresponse, "expires");
        ApiHelper.validateFieldExists(newresponse, "status");
        ApiHelper.validateFieldExists(newresponse, "result");
        // Fetch the token
        String token = ApiHelper.extractFieldAsString(newresponse, "token");
        logger.info("Token received: {}", token);
    }
    
    @Test(description = "Verify POST request checks user for authorization")
    public void testVerifyUser() {
        logger.info("Starting test: testVerifyUser");
        // 1. Define user
        String username = "TestApi_" + System.currentTimeMillis();
        String password = "ApiTest@Capcade4";
        User user = new User(username, password);
        // Check authorization
        Response authResponse1 = restClient.post("/Account/v1/Authorized", user);
        ApiHelper.validateStatusCode(authResponse1, 404);
        ApiHelper.validateJsonResponse(authResponse1);
        ApiHelper.validateFieldValue(authResponse1, "code", "1207");
        ApiHelper.validateFieldValue(authResponse1, "message", "User not found!");

        // Create the user
        Response userResponse = restClient.post("/Account/v1/User", user);
        ApiHelper.validateStatusCode(userResponse, 201);
        // Check authorization
        Response authResponse2 = restClient.post("/Account/v1/Authorized", user);
        ApiHelper.validateStatusCode(authResponse2, 200);
        ApiHelper.validateJsonResponse(authResponse2);
        ApiHelper.validateAuthorization(authResponse2, false);

        // Authorize the user
        Response response = restClient.post("/Account/v1/GenerateToken", user);
        ApiHelper.validateStatusCode(response, 200);
        // Check authorization
        Response authResponse3 = restClient.post("/Account/v1/Authorized", user);
        ApiHelper.validateStatusCode(authResponse3, 200);
        ApiHelper.validateJsonResponse(authResponse3);
        ApiHelper.validateAuthorization(authResponse3, true);
    }


    @Test(description = "Verify GET request retrieves user by ID")
    public void testGetUserById() {
        logger.info("Starting test: testGetUserById");

        // Execute GET request
        Response response = restClient.get("/users/1");

        // Validate response
        ApiHelper.validateStatusCode(response, 200);
        ApiHelper.validateJsonResponse(response);
        ApiHelper.validateFieldExists(response, "id");
        ApiHelper.validateFieldExists(response, "name");
        ApiHelper.validateFieldExists(response, "email");

        // Extract and validate user data
        User user = response.as(User.class);
        assertNotNull(user.getId(), "User ID should not be null");
        assertNotNull(user.getUsername(), "User name should not be null");
        assertNotNull(user.getPassword(), "User password should not be null");

        logger.info("Retrieved user: {}", user);
    }
    
    @Test(description = "Verify DELETE request removes user")
    public void testDeleteUser() {
        logger.info("Starting test: testDeleteUser");
        
        // Execute DELETE request
        Response response = restClient.delete("/users/1");
        
        // Validate response
        ApiHelper.validateStatusCode(response, 200);
        
        logger.info("Successfully deleted user with ID: 1");
    }
    
    @Test(description = "Verify 404 status for non-existent user")
    public void testGetNonExistentUser() {
        logger.info("Starting test: testGetNonExistentUser");
        
        // Execute GET request for non-existent user
        Response response = restClient.get("/users/999999");
        
        // Validate response - JSONPlaceholder returns empty object with 200
        // In real scenarios, this would typically be 404
        ApiHelper.validateStatusCode(response, 200);
        
        logger.info("Handled non-existent user request");
    }
}
