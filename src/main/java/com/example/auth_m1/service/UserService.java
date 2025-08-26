package com.example.auth_m1.service;

import com.example.auth_m1.dto.LoginRequest;
import com.example.auth_m1.dto.RegisterRequest;
import com.example.auth_m1.entity.Role;
import com.example.auth_m1.entity.User;
import com.example.auth_m1.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    public User registerUser(RegisterRequest request) {
        User user = new User();
        user.setUsername(request.getUsername() != null ? request.getUsername().trim() : null);
        user.setEmail(request.getEmail().trim());
        user.setPassword(passwordEncoder.encode(request.getPassword().trim()));
        user.setPhone(request.getPhone());
        user.setAddress(request.getAddress());
        user.setRole(Role.USER); // ✅ default USER
        return userRepository.save(user);
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email.trim());
    }

    public boolean verifyPassword(String raw, String encoded) {
        return passwordEncoder.matches(raw.trim(), encoded);
    }


    // optional: update role (admin tool)
    public User updateRole(String email, Role newRole) {
        User u = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        u.setRole(newRole);
        return userRepository.save(u);
    }
}
