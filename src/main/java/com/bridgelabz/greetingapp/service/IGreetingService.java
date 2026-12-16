package com.bridgelabz.greetingapp.service;

import com.bridgelabz.greetingapp.model.Greeting;
import java.util.List;

public interface IGreetingService {

    String getGreeting();

    String getGreeting(String firstName, String lastName);

    Greeting saveGreeting(String firstName, String lastName);

    Greeting getGreetingById(Long id);

    List<Greeting> getAllGreetings();

    Greeting updateGreeting(Long id, String firstName, String lastName);

    void deleteGreeting(Long id);
}
