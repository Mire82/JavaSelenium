package com.automation.api.tests;

import com.automation.api.base.ApiTestBase;
import com.automation.api.models.User;
import com.automation.api.utils.ApiHelper;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;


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
        ApiHelper.logResponse(response);
        // Validate response
        ApiHelper.validateStatusCode(response, 201);
        ApiHelper.validateJsonResponse(response);
        ApiHelper.validateFieldExists(response, "userID");
        ApiHelper.validateFieldExists(response, "username");
        // Extract created user
        User createdUser = response.as(User.class);
        String createduser = createdUser.getUsername();
        Assert.assertNotNull(createdUser.getId(), "Created user should have an ID");
        Assert.assertEquals(createduser, username, "Username mismatch");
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
        // 1st case: Define user
        String username = "TestApi_" + System.currentTimeMillis();
        String password = "ApiTest@Capcade4";
        User user = new User(username, password);
        // Check authorization
        Response authResponse1 = restClient.post("/Account/v1/Authorized", user);
        ApiHelper.validateStatusCode(authResponse1, 404);
        ApiHelper.validateJsonResponse(authResponse1);
        ApiHelper.validateFieldValue(authResponse1, "code", "1207");
        ApiHelper.validateFieldValue(authResponse1, "message", "User not found!");

        // 2nd case: Create the user
        Response userResponse = restClient.post("/Account/v1/User", user);
        ApiHelper.validateStatusCode(userResponse, 201);
        // Check authorization
        Response authResponse2 = restClient.post("/Account/v1/Authorized", user);
        ApiHelper.validateStatusCode(authResponse2, 200);
        ApiHelper.validateJsonResponse(authResponse2);
        ApiHelper.validateAuthorization(authResponse2, false);

        // 3rd case: Authorize the user
        Response response = restClient.post("/Account/v1/GenerateToken", user);
        ApiHelper.validateStatusCode(response, 200);
        // Check authorization
        Response authResponse3 = restClient.post("/Account/v1/Authorized", user);
        ApiHelper.validateStatusCode(authResponse3, 200);
        ApiHelper.validateJsonResponse(authResponse3);
        ApiHelper.validateAuthorization(authResponse3, true);
    }


    @Test(description = "Verify GET request retrieves user data by ID")
    public void testGetUserById() {
        logger.info("Starting test: testGetUserById");
        // Prepare user data
        String username = "TestApi_" + System.currentTimeMillis();
        String password = "ApiTest@Capcade5";
        User user = new User(username, password);

        Response response = restClient.post("/Account/v1/User", user);
        ApiHelper.validateStatusCode(response, 201);
        String userID = response.as(User.class).getId();

        Response tokenresponse = restClient.post("/Account/v1/GenerateToken", user);
        ApiHelper.validateStatusCode(tokenresponse, 200);
        String token = ApiHelper.extractFieldAsString(tokenresponse, "token");

        // Fetch the existing user
        Response userResponse = restClient
                .setAuthToken(token)
                .get("/Account/v1/User/" + userID);
        ApiHelper.validateStatusCode(userResponse, 200);
        ApiHelper.validateFieldExists(userResponse, "username");
        ApiHelper.validateFieldExists(userResponse, "books");

        // Fetch a nonexisting user
        Response nUserResponse = restClient
                .setAuthToken(token)
                .get("/Account/v1/User/35bfd0c6-fc18-4a45-ad6c-a0210d2b528a");
        ApiHelper.validateStatusCode(nUserResponse, 400);
    }
}
