package com.example.demoproj.testapi;

import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class TestRepository {
    // In-memory list pretending to be a database for now
    private List<String> users = new ArrayList<>(
            Arrays.asList("Alice", "Bob", "Charlie")
    );

    public List<String> getAllUsers() {
        return users;
    }

    public void addUser(String user) {
        users.add(user);
    }
}
