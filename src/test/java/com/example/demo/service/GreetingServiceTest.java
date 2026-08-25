package com.example.demo.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingServiceTest {

    private final GreetingService service = new GreetingService();

    @Test
    void nullNameReturnsStrangerGreeting() {
        assertEquals("Hello, stranger!", service.buildGreeting(null));
    }

    @Test
    void blankNameReturnsStrangerGreeting() {
        assertEquals("Hello, stranger!", service.buildGreeting("   "));
    }

    @Test
    void normalNameGetsCapitalized() {
        assertEquals("Hello, Ansar!", service.buildGreeting("ansar"));
    }

    @Test
    void nameWithSurroundingWhitespaceIsTrimmed() {
        assertEquals("Hello, Ansar!", service.buildGreeting("  ansar  "));
    }

    @Test
    void longNameGetsTruncated() {
        String longName = "a".repeat(50);
        String result = service.buildGreeting(longName);
        assertEquals("Hello, " + "A" + "a".repeat(29) + "...!", result);
    }
}
