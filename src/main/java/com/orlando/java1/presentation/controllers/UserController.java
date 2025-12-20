package com.orlando.java1.presentation.controllers;

import com.orlando.java1.persistence.entities.UserEntity;
import com.orlando.java1.persistence.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users") // La URL base será http://localhost:8080/api/users
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // Este método responde a peticiones GET
    @GetMapping("/all")
    public List<UserEntity> getAllUsers() {
        return (List<UserEntity>) userRepository.findAll();
    }
}