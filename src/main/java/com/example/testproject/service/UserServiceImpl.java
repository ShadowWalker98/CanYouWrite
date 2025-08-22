package com.example.testproject.service;

import com.example.testproject.model.User;
import com.example.testproject.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User addUser(User user) {
        return this.userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return this.userRepository.findAllBy();
    }

    public User saveUser(User user) {
        return this.userRepository.save(user);
    }
}
