package com.automation.api.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ReplaceBookRequest {

    @JsonProperty("userId")
    private String userId;

    @JsonProperty("isbn")
    private String isbn;

    // Constructor
    public ReplaceBookRequest() {}

    public ReplaceBookRequest(String userId, String isbn) {
        this.userId = userId;
        this.isbn = isbn;
    }

    // Getters and Setters
    public String getUserId() {
        return userId;
    }
    public void setUserId(String userId) {
        this.userId = userId;
    }
    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}
