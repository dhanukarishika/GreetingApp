package com.bridgelabz.greetingapp.controller;

import com.bridgelabz.greetingapp.dto.GreetingDTO;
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
    public Map<String, String> getGreeting(
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName) {

        return Map.of("message",
                greetingService.getGreeting(firstName, lastName));
    }

    @PostMapping
    public Map<String, String> postGreeting(
            @RequestBody(required = false) GreetingDTO dto) {

        String message = dto == null
                ? greetingService.getGreeting()
                : greetingService.getGreeting(
                        dto.firstName(), dto.lastName());

        return Map.of("message", message);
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
