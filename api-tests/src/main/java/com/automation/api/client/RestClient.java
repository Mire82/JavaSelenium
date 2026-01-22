package com.automation.api.client;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;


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

    public RestClient setBaseUri(String baseUri) {
        RestAssured.baseURI = baseUri;
        return this;
    }

    public RestClient addHeader(String key, String value) {
        requestSpec.header(key, value);
        return this;
    }

    public RestClient addHeaders(Map<String, String> headers) {
        requestSpec.headers(headers);
        return this;
    }

    public RestClient addQueryParam(String key, String value) {
        requestSpec.queryParam(key, value);
        return this;
    }

    public RestClient addQueryParams(Map<String, String> params) {
        requestSpec.queryParams(params);
        return this;
    }

    public RestClient addPathParam(String key, String value) {
        requestSpec.pathParam(key, value);
        return this;
    }

    public RestClient setAuthToken(String token) {
        requestSpec.header("Authorization", "Bearer " + token);
        return this;
    }

    public Response get(String endpoint) {
        logger.debug("Executing GET request: {}", endpoint);
        Response response = requestSpec.when().get(endpoint);
        logResponse(response);
        return response;
    }

    public Response post(String endpoint, Object body) {
        logger.debug("Executing POST request: {}", endpoint);
        logger.debug("Request body: {}", body);
        Response response = requestSpec.body(body).when().post(endpoint);
        logResponse(response);
        return response;
    }

    public Response post(String endpoint) {
        logger.debug("Executing POST request: {}", endpoint);
        Response response = requestSpec.when().post(endpoint);
        logResponse(response);
        return response;
    }

    public Response put(String endpoint, Object body) {
        logger.debug("Executing PUT request: {}", endpoint);
        logger.debug("Request body: {}", body);
        Response response = requestSpec.body(body).when().put(endpoint);
        logResponse(response);
        return response;
    }

    public Response patch(String endpoint, Object body) {
        logger.debug("Executing PATCH request: {}", endpoint);
        logger.debug("Request body: {}", body);
        Response response = requestSpec.body(body).when().patch(endpoint);
        logResponse(response);
        return response;
    }

    public Response delete(String endpoint) {
        logger.debug("Executing DELETE request: {}", endpoint);
        Response response = requestSpec.when().delete(endpoint);
        logResponse(response);
        return response;
    }

    public Response delete(String endpoint, Object body) {
        logger.debug("Executing DELETE request with body: {}", endpoint);
        logger.debug("Request body: {}", body);
        Response response = requestSpec.body(body).when().delete(endpoint);
        logResponse(response);
        return response;
    }

    public RequestSpecification getRequestSpec() {
        return requestSpec;
    }
    
    /**
     * Resets the request specification to its initial state.
     * Clears all headers, query parameters, and other request settings.
     * Use this between requests to avoid state pollution.
     * @return this RestClient instance for method chaining
     */
    public RestClient reset() {
        logger.debug("Resetting RestClient request specification");
        this.requestSpec = RestAssured.given()
            .contentType(ContentType.JSON)
            .accept(ContentType.JSON);
        return this;
    }

    private void logResponse(Response response) {
        logger.debug("Response status: {}", response.getStatusCode());
        logger.debug("Response body: {}", response.getBody().asString());
    }
}
