package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    public String buildGreeting(String name) {
        if (name == null || name.isBlank()) {
            return "Hello, stranger!";
        }
        String trimmed = name.trim();
        if (trimmed.length() > 30) {
            trimmed = trimmed.substring(0, 30) + "...";
        }
        return "Hello, " + capitalize(trimmed) + "!";
    }

    private String capitalize(String value) {
        if (value.isEmpty()) {
            return value;
        }
        return Character.toUpperCase(value.charAt(0)) + value.substring(1);
    }
}
