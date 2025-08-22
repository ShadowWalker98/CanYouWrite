package com.example.testproject.service;

import com.example.testproject.model.User;
import java.util.*;

public interface UserService {
    User addUser(User user);

    List<User> getAllUsers();

    User saveUser(User user);
}
