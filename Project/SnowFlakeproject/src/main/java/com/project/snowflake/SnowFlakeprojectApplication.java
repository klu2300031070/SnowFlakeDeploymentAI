package com.project.snowflake;




import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@SpringBootApplication
public class SnowFlakeprojectApplication implements CommandLineRunner {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public static void main(String[] args) {
        SpringApplication.run(SnowFlakeprojectApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        List<Map<String, Object>> results = jdbcTemplate.queryForList("SELECT CURRENT_DATE");
        results.forEach(row -> System.out.println(row));
    }
}