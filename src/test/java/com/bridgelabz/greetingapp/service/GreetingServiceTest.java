package com.bridgelabz.greetingapp.service;

import com.bridgelabz.greetingapp.model.Greeting;
import com.bridgelabz.greetingapp.repository.GreetingRepository;
import com.bridgelabz.greetingapp.exception.GreetingNotFoundException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GreetingServiceTest {

    private GreetingRepository repository;
    private GreetingService service;

    @BeforeEach
    void setUp() {
        repository = mock(GreetingRepository.class);
        service = new GreetingService(repository);
    }

    @Test
    void shouldReturnHelloWorld() {
        assertEquals("Hello World", service.getGreeting());
    }

    @Test
    void shouldGreetUsingFirstName() {
        assertEquals("Hello Rishika",
                service.getGreeting("Rishika", null));
    }

    @Test
    void shouldGreetUsingLastName() {
        assertEquals("Hello Dhanuka",
                service.getGreeting(null, "Dhanuka"));
    }

    @Test
    void shouldGreetUsingBothNames() {
        assertEquals("Hello Rishika Dhanuka",
                service.getGreeting("Rishika", "Dhanuka"));
    }

    @Test
    void shouldHandleBlankNames() {
        assertEquals("Hello World",
                service.getGreeting(" ", " "));
    }

    @Test
    void shouldSaveGreeting() {
        when(repository.save(any(Greeting.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Greeting result = service.saveGreeting("Rishika", "Dhanuka");

        assertEquals("Hello Rishika Dhanuka", result.getMessage());
        verify(repository).save(any(Greeting.class));
    }

    @Test
    void shouldFindGreetingById() {
        Greeting greeting = new Greeting("Hello World");

        when(repository.findById(1L))
                .thenReturn(Optional.of(greeting));

        assertEquals(greeting, service.getGreetingById(1L));
    }

    @Test
    void shouldThrowExceptionForInvalidId() {
        when(repository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(GreetingNotFoundException.class,
                () -> service.getGreetingById(999L));
    }

    @Test
    void shouldListAllGreetings() {
        when(repository.findAll()).thenReturn(List.of(
                new Greeting("Hello World"),
                new Greeting("Hello Rishika")
        ));

        assertEquals(2, service.getAllGreetings().size());
    }

    @Test
    void shouldUpdateGreeting() {
        Greeting greeting = new Greeting("Hello World");

        when(repository.findById(1L))
                .thenReturn(Optional.of(greeting));

        when(repository.save(greeting)).thenReturn(greeting);

        Greeting updated = service.updateGreeting(
                1L, "Rishika", "Dhanuka");

        assertEquals("Hello Rishika Dhanuka",
                updated.getMessage());

        verify(repository).save(greeting);
    }

    @Test
    void shouldDeleteGreeting() {
        Greeting greeting = new Greeting("Hello World");

        when(repository.findById(1L))
                .thenReturn(Optional.of(greeting));

        service.deleteGreeting(1L);

        verify(repository).delete(greeting);
    }
}
