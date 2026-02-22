package com.project.snowflake.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class SnowflakeOptimizationServiceImpl implements SnowflakeOptimizationService {

    private static final String OLLAMA_URL = "http://localhost:11434/api/generate";
    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public String optimizeQuery(String query) {

        String prompt = """
            Optimize this Snowflake SQL query for performance and explain the changes:

            Query: %s
            """
            .formatted(query);

        // 🔹 Build request body
        Map<String, Object> request = new HashMap<>();
        request.put("model", "llama3");
        request.put("prompt", prompt);
        request.put("stream", false);

        // 🔹 Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // 🔹 Build HTTP entity
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(request, headers);

        // 🔹 Call Ollama API
        Map<?, ?> response = restTemplate.postForObject(OLLAMA_URL, entity, Map.class);

        return response.get("response").toString();
    }
}