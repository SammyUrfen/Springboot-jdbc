package com.sammy.jdbc.database;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

@Configuration
public class DatabaseInitializer {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @PostConstruct
    public void init() {
        try {
            String sql = new String(Files.readAllBytes(
                    Paths.get("src/main/resources/schema.sql")
            ));
            jdbcTemplate.execute(sql);
        } catch (IOException e) {
            throw new RuntimeException("failed to initialize database ", e);
        }
    }
}
