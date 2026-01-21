package com.automation.api.client;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

/**
 * REST client wrapper for API operations using RestAssured
 */
public class RestClient {
    
    private static final Logger logger = LoggerFactory.getLogger(RestClient.class);
    private RequestSpecification requestSpec;
    
    public RestClient() {
        this.requestSpec = RestAssured.given()
            .contentType(ContentType.JSON)
            .accept(ContentType.JSON);
    }
    
    public RestClient(String baseUri) {
        RestAssured.baseURI = baseUri;
        this.requestSpec = RestAssured.given()
            .contentType(ContentType.JSON)
            .accept(ContentType.JSON);
    }
    
    /**
     * Set base URI
     */
    public RestClient setBaseUri(String baseUri) {
        RestAssured.baseURI = baseUri;
        return this;
    }
    
    /**
     * Add header to request
     */
    public RestClient addHeader(String key, String value) {
        requestSpec.header(key, value);
        return this;
    }
    
    /**
     * Add headers to request
     */
    public RestClient addHeaders(Map<String, String> headers) {
        requestSpec.headers(headers);
        return this;
    }
    
    /**
     * Add query parameter
     */
    public RestClient addQueryParam(String key, String value) {
        requestSpec.queryParam(key, value);
        return this;
    }
    
    /**
     * Add query parameters
     */
    public RestClient addQueryParams(Map<String, String> params) {
        requestSpec.queryParams(params);
        return this;
    }
    
    /**
     * Add path parameter
     */
    public RestClient addPathParam(String key, String value) {
        requestSpec.pathParam(key, value);
        return this;
    }
    
    /**
     * Set authentication token
     */
    public RestClient setAuthToken(String token) {
        requestSpec.header("Authorization", "Bearer " + token);
        return this;
    }
    
    /**
     * Set basic authentication
     */
    public RestClient setBasicAuth(String username, String password) {
        requestSpec.auth().basic(username, password);
        return this;
    }
    
    /**
     * Execute GET request
     */
    public Response get(String endpoint) {
        logger.info("Executing GET request: {}", endpoint);
        Response response = requestSpec.when().get(endpoint);
        logResponse(response);
        return response;
    }
    
    /**
     * Execute POST request
     */
    public Response post(String endpoint, Object body) {
        logger.info("Executing POST request: {}", endpoint);
        logger.debug("Request body: {}", body);
        Response response = requestSpec.body(body).when().post(endpoint);
        logResponse(response);
        return response;
    }
    
    /**
     * Execute POST request without body
     */
    public Response post(String endpoint) {
        logger.info("Executing POST request: {}", endpoint);
        Response response = requestSpec.when().post(endpoint);
        logResponse(response);
        return response;
    }
    
    /**
     * Execute PUT request
     */
    public Response put(String endpoint, Object body) {
        logger.info("Executing PUT request: {}", endpoint);
        logger.debug("Request body: {}", body);
        Response response = requestSpec.body(body).when().put(endpoint);
        logResponse(response);
        return response;
    }
    
    /**
     * Execute PATCH request
     */
    public Response patch(String endpoint, Object body) {
        logger.info("Executing PATCH request: {}", endpoint);
        logger.debug("Request body: {}", body);
        Response response = requestSpec.body(body).when().patch(endpoint);
        logResponse(response);
        return response;
    }
    
    /**
     * Execute DELETE request
     */
    public Response delete(String endpoint) {
        logger.info("Executing DELETE request: {}", endpoint);
        Response response = requestSpec.when().delete(endpoint);
        logResponse(response);
        return response;
    }
    
    /**
     * Execute DELETE request with body
     */
    public Response delete(String endpoint, Object body) {
        logger.info("Executing DELETE request with body: {}", endpoint);
        logger.debug("Request body: {}", body);
        Response response = requestSpec.body(body).when().delete(endpoint);
        logResponse(response);
        return response;
    }
    
    /**
     * Get request specification for advanced usage
     */
    public RequestSpecification getRequestSpec() {
        return requestSpec;
    }
    
    /**
     * Reset request specification
     */
    public RestClient reset() {
        this.requestSpec = RestAssured.given()
            .contentType(ContentType.JSON)
            .accept(ContentType.JSON);
        return this;
    }
    
    /**
     * Log response details
     */
    private void logResponse(Response response) {
        logger.info("Response status: {}", response.getStatusCode());
        logger.debug("Response body: {}", response.getBody().asString());
    }
}
