package com.bridgelabz.greetingapp.service;

import com.bridgelabz.greetingapp.model.Greeting;

public interface IGreetingService {

    String getGreeting();

    String getGreeting(String firstName, String lastName);

    Greeting saveGreeting(String firstName, String lastName);

    Greeting getGreetingById(Long id);
}
