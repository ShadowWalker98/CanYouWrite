package com.example.testproject.repository;

import com.example.testproject.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    List<User> findAllBy();
    User findUserByUserId(UUID userId);
    User findUserByEmail(String email);
    User save(User user);
}
