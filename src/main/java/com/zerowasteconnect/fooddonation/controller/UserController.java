package com.zerowasteconnect.fooddonation.controller;

import com.zerowasteconnect.fooddonation.model.Users;
import com.zerowasteconnect.fooddonation.security.JwtUtil;
import com.zerowasteconnect.fooddonation.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = {"http://127.0.0.1:5500","http://localhost:5500"}, allowCredentials = "true")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;



    @PostMapping("/public/register")
    public ResponseEntity<?> register(@RequestBody Users user) {
        try {
            Users savedUser = userService.registerUser(user);
            return ResponseEntity.ok(savedUser);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }


}
