package com.example.demoproj.userapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found: " + id));
    }

    public void deleteUserById(Long id) {
            userRepository.deleteById(id);
    }

    public User updateUserById(Long id, User updatedUser) {
            User existingUser = getUserById(id);
            existingUser.setUname(updatedUser.getUname());
            existingUser.setEmail(updatedUser.getEmail());
            return userRepository.save(existingUser);
    }
}
