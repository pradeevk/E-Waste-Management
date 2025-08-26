package com.example.auth_m1.controller;

import com.example.auth_m1.entity.Role;
import com.example.auth_m1.entity.User;
import com.example.auth_m1.repository.UserRepository;
import com.example.auth_m1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// RBAC: restricted in SecurityConfig to ADMIN
@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {

    @Autowired private UserRepository userRepository;
    @Autowired private UserService userService;

    @GetMapping("/users")
    public List<User> allUsers() {
        return userRepository.findAll();
    }

    @PutMapping("/users/{email}/role")
    public ResponseEntity<User> updateUserRole(@PathVariable String email, @RequestParam("role") String role) {
        Role r = Role.valueOf(role.toUpperCase());
        return ResponseEntity.ok(userService.updateRole(email, r));
    }
}
