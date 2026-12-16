package com.bridgelabz.greetingapp.service;

import com.bridgelabz.greetingapp.model.Greeting;
import com.bridgelabz.greetingapp.repository.GreetingRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import com.bridgelabz.greetingapp.exception.GreetingNotFoundException;

@Service
public class GreetingService implements IGreetingService {

    private final GreetingRepository greetingRepository;

    public GreetingService(GreetingRepository greetingRepository) {
        this.greetingRepository = greetingRepository;
    }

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

    @Override
    public Greeting saveGreeting(String firstName, String lastName) {

        String message = getGreeting(firstName, lastName);

        Greeting greeting = new Greeting(message);

        return greetingRepository.save(greeting);
    }

    @Override
    public Greeting getGreetingById(Long id) {
        return greetingRepository.findById(id)
                .orElseThrow(() -> new GreetingNotFoundException(id));
    }

    @Override
    public List<Greeting> getAllGreetings() {
        return greetingRepository.findAll();
    }

    @Override
    public Greeting updateGreeting(Long id, String firstName, String lastName) {

        Greeting greeting = getGreetingById(id);

        greeting.setMessage(getGreeting(firstName, lastName));

        return greetingRepository.save(greeting);
    }

    @Override
    public void deleteGreeting(Long id) {
        Greeting greeting = getGreetingById(id);
        greetingRepository.delete(greeting);
    }
}
