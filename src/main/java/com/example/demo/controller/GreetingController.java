package com.example.demo.controller;

import com.example.demo.service.GreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

    private final GreetingService greetingService;

    @Autowired
    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GetMapping("/api/greeting")
    public String greeting(@RequestParam(required = false) String name) {
        return greetingService.buildGreeting(name);
    }

    @GetMapping("/api/version")
    public String version() {
        // Bump this string and watch it flow through the pipeline on deploy —
        // it's the easiest way to visually confirm a new build actually shipped.
        return "v1.0.0";
    }
}
