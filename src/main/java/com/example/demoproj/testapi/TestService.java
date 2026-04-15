package com.example.demoproj.testapi;

import org.springframework.stereotype.Service;

@Service
public class TestService {

    public String getGreeting(String name) {
        return "Hello " + name + "! Welcome";
    }

    public String getDefaultGreeting() {
        return "Hello from Spring boot!";
    }
}
