package com.sliit.se3040.lab07_springboot.service;

import com.sliit.se3040.lab07_springboot.model.User;
import com.sliit.se3040.lab07_springboot.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // GET all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // POST create user
    public User createUser(User user) {
        return userRepository.save(user);
    }

    // GET user by ID
    public Optional<User> getUserById(String id) {
        return userRepository.findById(id);
    }

    // PUT update user
    public User updateUser(String id, User user) {
        user.setId(id);
        return userRepository.save(user);
    }

    // DELETE user
    public void deleteUser(String id) {
        userRepository.deleteById(id);
    }
}