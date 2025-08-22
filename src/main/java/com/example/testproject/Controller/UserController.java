package com.example.testproject.Controller;


import com.example.testproject.model.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;
@RestController
@RequestMapping("/user")
public class UserController {

    @GetMapping
    public List<User> getAllUsers() {
        return List.of(new User());
    }

}
