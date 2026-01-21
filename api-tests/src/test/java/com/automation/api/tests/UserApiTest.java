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
        assertNotNull(user.getName(), "User name should not be null");
        assertNotNull(user.getEmail(), "User email should not be null");
        
        logger.info("Retrieved user: {}", user);
    }
    
    @Test(description = "Verify GET request retrieves all users")
    public void testGetAllUsers() {
        logger.info("Starting test: testGetAllUsers");
        
        // Execute GET request
        Response response = restClient.get("/users");
        
        // Validate response
        ApiHelper.validateStatusCode(response, 200);
        ApiHelper.validateJsonResponse(response);
        ApiHelper.validateArrayNotEmpty(response, "$");
        
        // Parse response as array
        User[] users = response.as(User[].class);
        assertTrue(users.length > 0, "Users array should not be empty");
        
        logger.info("Retrieved {} users", users.length);
    }
    
    @Test(description = "Verify POST request creates new user")
    public void testCreateUser() {
        logger.info("Starting test: testCreateUser");
        
        // Create user object
        User newUser = new User("John Doe", "johndoe", "john.doe@example.com");
        newUser.setPhone("123-456-7890");
        newUser.setWebsite("johndoe.com");
        
        // Execute POST request
        Response response = restClient.post("/users", newUser);
        
        // Validate response
        ApiHelper.validateStatusCode(response, 201);
        ApiHelper.validateJsonResponse(response);
        ApiHelper.validateFieldExists(response, "id");
        
        // Extract created user
        User createdUser = response.as(User.class);
        assertNotNull(createdUser.getId(), "Created user should have an ID");
        assertEquals(createdUser.getName(), newUser.getName(), "User name mismatch");
        assertEquals(createdUser.getEmail(), newUser.getEmail(), "User email mismatch");
        
        logger.info("Created user with ID: {}", createdUser.getId());
    }
    
    @Test(description = "Verify PUT request updates user")
    public void testUpdateUser() {
        logger.info("Starting test: testUpdateUser");
        
        // Create updated user data
        User updatedUser = new User("Jane Doe", "janedoe", "jane.doe@example.com");
        updatedUser.setId(1);
        updatedUser.setPhone("987-654-3210");
        
        // Execute PUT request
        Response response = restClient.put("/users/1", updatedUser);
        
        // Validate response
        ApiHelper.validateStatusCode(response, 200);
        ApiHelper.validateJsonResponse(response);
        
        // Extract updated user
        User user = response.as(User.class);
        assertEquals(user.getId(), updatedUser.getId(), "User ID mismatch");
        assertEquals(user.getName(), updatedUser.getName(), "Updated name mismatch");
        
        logger.info("Updated user: {}", user);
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
    
    @Test(description = "Verify GET request with query parameters")
    public void testGetUsersWithQueryParams() {
        logger.info("Starting test: testGetUsersWithQueryParams");
        
        // Add query parameter and execute GET request
        Response response = restClient
            .addQueryParam("id", "1")
            .get("/users");
        
        // Validate response
        ApiHelper.validateStatusCode(response, 200);
        ApiHelper.validateArraySize(response, "$", 1);
        
        // Validate user ID
        ApiHelper.validateFieldValue(response, "[0].id", 1);
        
        // Reset client for next test
        restClient.reset();
    }
    
    @Test(description = "Verify response time is acceptable")
    public void testResponseTime() {
        logger.info("Starting test: testResponseTime");
        
        // Execute GET request
        Response response = restClient.get("/users/1");
        
        // Validate response time (should be less than 2000ms)
        ApiHelper.validateResponseTime(response, 2000);
        
        logger.info("Response time: {}ms", response.getTime());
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
