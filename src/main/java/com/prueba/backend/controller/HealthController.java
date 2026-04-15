package com.prueba.backend.controller;

import java.util.LinkedHashMap;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.time.LocalDateTime;
import java.sql.Connection;
import javax.sql.DataSource;

@RestController
@RequestMapping("/api/health")
@RequiredArgsConstructor
public class HealthController {

    private final DataSource dataSource;

    @GetMapping
    public Map<String, Object> checkHealth() {
        Map<String, Object> status = new LinkedHashMap<>();
        status.put("timestamp", LocalDateTime.now().toString());
        try(Connection connection = dataSource.getConnection()) {
            status.put("database", "CONNECTED");
            status.put("databaseProductName", connection.getMetaData().getDatabaseProductName());
            status.put("databaseVersion", connection.getMetaData().getDatabaseProductVersion());  
        } catch (Exception e) {
            status.put("database", "DOWN");
            status.put("error", "No se pudo establer conexión a la base de datos: " + e.getMessage());
        }
        return status;
    }
    
}
