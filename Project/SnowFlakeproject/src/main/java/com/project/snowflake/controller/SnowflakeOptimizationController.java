package com.project.snowflake.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.project.snowflake.service.SnowflakeOptimizationService;

@RestController
@RequestMapping("/api/snowflake")
@CrossOrigin("*")
public class SnowflakeOptimizationController {

    private final SnowflakeOptimizationService optimizationService;

    @Autowired
    public SnowflakeOptimizationController(SnowflakeOptimizationService optimizationService) {
        this.optimizationService = optimizationService;
    }

    // 🔹 POST endpoint to optimize a query
    @PostMapping("/optimize")
    public ResponseEntity<String> optimizeQuery(@RequestBody String query) {
        try {
            String optimizedResult = optimizationService.optimizeQuery(query);
            return ResponseEntity.ok(optimizedResult);
        } catch (Exception e) {
            return ResponseEntity
                    .status(500)
                    .body("Error optimizing query: " + e.getMessage());
        }
    }
}