package com.automation.api.config;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ApiConfig {
    
    private static Properties properties;
    private static final String CONFIG_FILE = "src/test/resources/api-config.properties";
    
    static {
        loadProperties();
        setupRestAssured();
    }
    
    private static void loadProperties() {
        properties = new Properties();
        try {
            FileInputStream fis = new FileInputStream(CONFIG_FILE);
            properties.load(fis);
            fis.close();
        } catch (IOException e) {
            System.err.println("Failed to load API config file: " + CONFIG_FILE);
            properties = new Properties();
        }
    }
    
    private static void setupRestAssured() {
        RestAssured.baseURI = getBaseUri();
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    public static String getBaseUri() {
        return System.getProperty("api.base.uri", 
               properties.getProperty("api.base.uri", "https://demoqa.com"));
    }

    public static int getTimeout() {
        return Integer.parseInt(properties.getProperty("api.timeout", "30"));
    }

    public static String getAuthToken() {
        return System.getProperty("api.auth.token", 
               properties.getProperty("api.auth.token", ""));
    }

    public static RequestSpecification getDefaultRequestSpec() {
        return new RequestSpecBuilder()
            .setBaseUri(getBaseUri())
            .setContentType(ContentType.JSON)
            .setAccept(ContentType.JSON)
            .log(LogDetail.ALL)
            .build();
    }

    public static ResponseSpecification getDefaultResponseSpec() {
        return new ResponseSpecBuilder()
            .log(LogDetail.ALL)
            .build();
    }

    public static RequestSpecification getAuthenticatedRequestSpec() {
        String token = getAuthToken();
        RequestSpecBuilder builder = new RequestSpecBuilder()
            .setBaseUri(getBaseUri())
            .setContentType(ContentType.JSON)
            .setAccept(ContentType.JSON)
            .log(LogDetail.ALL);
        
        if (!token.isEmpty()) {
            builder.addHeader("Authorization", "Bearer " + token);
        }
        
        return builder.build();
    }
}
