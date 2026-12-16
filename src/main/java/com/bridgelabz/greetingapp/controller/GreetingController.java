package com.bridgelabz.greetingapp.controller;

import com.bridgelabz.greetingapp.service.IGreetingService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/greeting")
public class GreetingController {

    private final IGreetingService greetingService;

    public GreetingController(IGreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GetMapping
    public Map<String, String> getGreeting() {
        return Map.of("message", greetingService.getGreeting());
    }

    @PostMapping
    public Map<String, String> postGreeting() {
        return Map.of("message", greetingService.getGreeting());
    }

    @PutMapping
    public Map<String, String> putGreeting() {
        return Map.of("message", greetingService.getGreeting());
    }

    @DeleteMapping
    public Map<String, String> deleteGreeting() {
        return Map.of("message", greetingService.getGreeting());
    }
}
