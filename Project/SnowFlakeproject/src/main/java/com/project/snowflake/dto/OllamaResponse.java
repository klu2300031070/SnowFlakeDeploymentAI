package com.project.snowflake.dto;

public class OllamaResponse {
    private String text;

    public OllamaResponse() {}
    public OllamaResponse(String text) {
        this.text = text;
    }
    public String getText() {
        return text;
    }
    public void setText(String text) {
        this.text = text;
    }
}