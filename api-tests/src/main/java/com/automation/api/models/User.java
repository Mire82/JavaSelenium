package com.automation.api.models;

import com.automation.api.utils.ApiHelper;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class User {

    @JsonProperty("userID")
    private String id;
    
    @JsonProperty("userName")
    private String userName;
    
    @JsonProperty("password")
    private String password;
    
    // Constructors
    public User() {}
    
    public User(String username, String password) {
        this.userName = username;
        this.password = password;
    }
    
    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    
    public String getUsername() {
        return userName;
    }
    
    public void setUsername(String username) {
        this.userName = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + userName + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
