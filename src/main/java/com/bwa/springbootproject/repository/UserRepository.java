package com.bwa.springbootproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bwa.springbootproject.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByUsernameAndPassword(String username, String password);
}
