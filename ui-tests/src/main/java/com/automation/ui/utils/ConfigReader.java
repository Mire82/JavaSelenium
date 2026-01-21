package com.automation.ui.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    
    private static Properties properties;
    private static final String CONFIG_FILE = "src/test/resources/config.properties";
    
    static {
        loadProperties();
    }
    
    private static void loadProperties() {
        properties = new Properties();
        try {
            FileInputStream fis = new FileInputStream(CONFIG_FILE);
            properties.load(fis);
            fis.close();
        } catch (IOException e) {
            System.err.println("Failed to load config file: " + CONFIG_FILE);
            // Initialize with empty properties to avoid null pointer
            properties = new Properties();
        }
    }
    
    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
    
    public static String getBaseUrl() {
        return getProperty("base.url", "https://demoqa.com");
    }

    public static String getTimeout() {
        return getProperty("timeout", "15");
    }
}
