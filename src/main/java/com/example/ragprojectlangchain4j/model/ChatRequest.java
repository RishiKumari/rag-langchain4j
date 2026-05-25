package com.example.ragprojectlangchain4j.model;

public class ChatRequest {

    private String query;

    // Default constructor
    public ChatRequest() {
    }

    // Constructor
    public ChatRequest(String query) {
        this.query = query;
    }

    // Getter
    public String getQuery() {
        return query;
    }

    // Setter
    public void setQuery(String query) {
        this.query = query;
    }
}
