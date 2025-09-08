package com.zerowasteconnect.fooddonation.controller;

import com.zerowasteconnect.fooddonation.model.Users;
import com.zerowasteconnect.fooddonation.security.JwtUtil;
import com.zerowasteconnect.fooddonation.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = {"http://localhost:5500", "http://127.0.0.1:5500"}, allowCredentials = "true")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginRequest) {
        String email = loginRequest.get("email");
        String password = loginRequest.get("password");

        try {
            Users user = userService.loginUser(email, password);
            String token = jwtUtil.generateToken(user.getEmail(), user.getRole());

            return ResponseEntity.ok(Map.of(
                    "id", user.getId(),
                    "name", user.getName(),
                    "email", user.getEmail(),
                    "role", user.getRole().name(),
                    "token", token
            ));
        } catch (Exception e) {
            return ResponseEntity.status(401).body(Map.of("error", e.getMessage()));
        }
    }



    @GetMapping("/currentUser")
    public ResponseEntity<?> currentUser(HttpServletRequest request) {
        String token = jwtUtil.resolveToken(request);
        if (token == null) return ResponseEntity.status(401).body(Map.of("error","No token provided"));

        String email = jwtUtil.extractEmail(token);
        if (email == null) return ResponseEntity.status(401).body(Map.of("error","Invalid token"));

        Users user = userService.findByEmail(email);
        if (user == null || !jwtUtil.validateToken(token, user))
            return ResponseEntity.status(401).body(Map.of("error","Invalid token"));

        return ResponseEntity.ok(Map.of(
                "id", user.getId(),
                "name", user.getName(),
                "email", user.getEmail(),
                "role", user.getRole().name()
        ));
    }
}
