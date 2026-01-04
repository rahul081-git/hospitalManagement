package com.example.learnspringboot.hospitalmanagement.hospitalManagement.repository;

import com.example.learnspringboot.hospitalmanagement.hospitalManagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
}