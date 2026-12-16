package com.bridgelabz.greetingapp.service;

import org.springframework.stereotype.Service;

@Service
public class GreetingService implements IGreetingService {

    @Override
    public String getGreeting() {
        return getGreeting(null, null);
    }

    @Override
    public String getGreeting(String firstName, String lastName) {

        String first = firstName == null ? "" : firstName.trim();
        String last = lastName == null ? "" : lastName.trim();

        String fullName = (first + " " + last).trim();

        return fullName.isEmpty()
                ? "Hello World"
                : "Hello " + fullName;
    }
}
