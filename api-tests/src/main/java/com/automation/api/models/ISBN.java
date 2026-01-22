package com.automation.api.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ISBN {

    @JsonProperty("isbn")
    private String isbn;

    // Constructors
    public ISBN() {};

    public ISBN(String isbn) {
        this.isbn = isbn;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    @Override
    public String toString() {
        return "Book{" + " isbn " + isbn + '}';
    }
}
