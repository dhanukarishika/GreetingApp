package com.bridgelabz.greetingapp.service;

public interface IGreetingService {

    String getGreeting();

    String getGreeting(String firstName, String lastName);
}
