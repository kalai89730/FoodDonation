
package com.zerowasteconnect.fooddonation.service;

import com.zerowasteconnect.fooddonation.model.Users;
import com.zerowasteconnect.fooddonation.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    BCryptPasswordEncoder passwordEncoder=new BCryptPasswordEncoder(12);
    @Autowired
    private UserRepository userRepository;
    @Autowired
    DonorService donorService;

    @Autowired
    NGOService ngoService;

    public Users registerUser(Users user) {
        // Set status based on role
        user.setPassword(passwordEncoder.encode(user.getPassword()));

//        if (user.getRole().name().equals("NGO")) {
//            user.setStatus(com.zerowasteconnect.fooddonation.model.Status.PENDING);
//        } else {
//            user.setStatus(com.zerowasteconnect.fooddonation.model.Status.APPROVED);
//        }
        // Save user first
        Users savedUser = userRepository.save(user);

        // If role is DONOR, automatically create a donor profile
        if (savedUser.getRole().name().equals("DONOR")) {

            donorService.saveDonor(savedUser.getId(), "", ""); // empty address & phone initially
        }else  if (savedUser.getRole().name().equals("NGO")) {

            ngoService.registerNGO(savedUser.getId()); // empty address & phone initially
        }

        return savedUser;
    }
    // inside UserService.java
    public Users loginUser(String email, String password) {
        Users user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));

        // verify password using BCrypt
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        // optionally check if user is approved
        if (user.getStatus() != com.zerowasteconnect.fooddonation.model.Status.APPROVED) {
            throw new RuntimeException("User not approved yet");
        }

        return user; // return user details including role
    }


    public Users findByEmail(String email){
        return userRepository.findByEmail(email).orElse(null);
    }
}
