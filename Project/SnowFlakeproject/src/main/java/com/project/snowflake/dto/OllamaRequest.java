package com.project.snowflake.dto;

public class OllamaRequest {
    private String prompt;

    public OllamaRequest() {}
    public OllamaRequest(String prompt) {
        this.prompt = prompt;
    }
    public String getPrompt() {
        return prompt;
    }
    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }
}