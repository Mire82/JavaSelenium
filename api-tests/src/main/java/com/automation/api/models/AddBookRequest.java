package com.automation.api.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class AddBookRequest {

    @JsonProperty("userId")
    private String userId;

    @JsonProperty("collectionOfIsbns")
    private List<ISBN> collectionOfIsbns;

    // Constructors
    public AddBookRequest() {}

    public AddBookRequest(String userId, List<ISBN> collectionOfIsbns) {
        this.userId = userId;
        this.collectionOfIsbns = collectionOfIsbns;
    }

    // Getters and Setters
    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setCollectionOfIsbns(List<ISBN> collectionOfIsbns) {
        this.collectionOfIsbns = collectionOfIsbns;
    }
}

