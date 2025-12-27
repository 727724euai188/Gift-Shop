package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;

@Service
public class UserServiceImpl implements UserService {

    private List<User> users = new ArrayList<>();

    @Override
    public User addUser(User user) {
        user.setUserId(1L);
        users.add(user);
        return user;
    }

    @Override
    public List<User> getAllUsers() {
        return users;
    }

    @Override
    public User getUserById(Long id) {
        if (users.isEmpty()) return null;
        return users.get(0);
    }

    @Override
    public User updateUser(Long id, User user) {
        if (users.isEmpty()) return null;

        User existing = users.get(0);
        existing.setUsername(user.getUsername());
        existing.setEmail(user.getEmail());
        existing.setRole(user.getRole());
        return existing;
    }

    @Override
    public List<User> getUsersByRole(String role) {
        return users.stream()
                .filter(u -> role.equals(u.getRole()))
                .collect(Collectors.toList());
    }

    @Override
    public List<User> getUserByUsernameAndRole(String username, String role) {
        return users.stream()
                .filter(u -> username.equals(u.getUsername()) && role.equals(u.getRole()))
                .collect(Collectors.toList());
    }
}
