package com.example.auth_m1.controller;

import com.example.auth_m1.entity.User;
import com.example.auth_m1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")  // ✅ allow cookies for session
public class UserController {

    @Autowired
    private UserService userService;

    // ✅ Profile endpoint uses logged-in user (no email param)
    @GetMapping("/profile")
    public ResponseEntity<?> getProfile(@AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails == null) {
            return ResponseEntity.status(401).body("Not authenticated");
        }
        return userService.findByEmail(userDetails.getUsername())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Update profile securely for logged-in user
    @PutMapping("/profile")
    public ResponseEntity<?> updateProfile(@AuthenticationPrincipal UserDetails userDetails,
                                           @RequestBody User data) {
        if (userDetails == null) {
            return ResponseEntity.status(401).body("Not authenticated");
        }
        return userService.findByEmail(userDetails.getUsername())
                .map(u -> {
                    u.setUsername(data.getUsername());
                    u.setPhone(data.getPhone());
                    u.setAddress(data.getAddress());
                    return ResponseEntity.ok(userService.registerUser(toRegister(u)));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // helper: convert entity to RegisterRequest for saving
    private com.example.auth_m1.dto.RegisterRequest toRegister(User u) {
        com.example.auth_m1.dto.RegisterRequest r = new com.example.auth_m1.dto.RegisterRequest();
        r.setUsername(u.getUsername());
        r.setEmail(u.getEmail());
        r.setPassword(u.getPassword()); // already encoded
        r.setPhone(u.getPhone());
        r.setAddress(u.getAddress());
        return r;
    }
}
