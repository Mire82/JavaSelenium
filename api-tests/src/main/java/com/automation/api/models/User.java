package com.automation.api.models;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class User {

    @JsonProperty("userID")
    @JsonAlias("userId")
    private String id;
    
    @JsonProperty("userName")
    @JsonAlias("username")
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
    
    public String getUsername() {
        return userName;
    }
    
    public String getPassword() {
        return password;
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
