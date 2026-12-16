package com.bridgelabz.greetingapp.controller;

import com.bridgelabz.greetingapp.dto.GreetingDTO;
import com.bridgelabz.greetingapp.model.Greeting;
import com.bridgelabz.greetingapp.service.IGreetingService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.List;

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
    @ResponseStatus(HttpStatus.CREATED)
    public Greeting saveGreeting(
            @RequestBody(required = false) GreetingDTO dto) {

        return greetingService.saveGreeting(
                dto == null ? null : dto.firstName(),
                dto == null ? null : dto.lastName());
    }

    @PutMapping
    public Map<String, String> putGreeting() {
        return Map.of("message", greetingService.getGreeting());
    }

    @DeleteMapping
    public Map<String, String> deleteGreeting() {
        return Map.of("message", greetingService.getGreeting());
    }

    @GetMapping("/{id}")
    public Greeting getGreetingById(@PathVariable Long id) {
        return greetingService.getGreetingById(id);
    }

    @GetMapping("/all")
    public List<Greeting> getAllGreetings() {
        return greetingService.getAllGreetings();
    }

    @PutMapping("/{id}")
    public Greeting updateGreeting(
            @PathVariable Long id,
            @RequestBody GreetingDTO dto) {

        return greetingService.updateGreeting(
                id, dto.firstName(), dto.lastName());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGreeting(@PathVariable Long id) {
        greetingService.deleteGreeting(id);
    }
}
