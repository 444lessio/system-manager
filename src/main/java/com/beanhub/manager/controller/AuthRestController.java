package com.beanhub.manager.controller;

import com.beanhub.manager.model.User;
import com.beanhub.manager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


@RestController
@RequestMapping("/api/auth")
public class AuthRestController {

    @Autowired
    private UserRepository userRepository;

    // --- LOGIN (JSON) ---
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

       
        User user = userRepository.findByUsername(username);

        
        if (user != null && user.getPassword().equals(password)) {
            
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.badRequest().body("Invalid credentials!!");
        }
    }

    // --- REGISTRAZIONE (JSON) ---
   @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User newUser) {
       
        if (userRepository.findByUsername(newUser.getUsername()) != null) {
            return ResponseEntity.badRequest().body("Username already in use!");
        }

    
        newUser.setCredit(0.00); 
        newUser.setRole("CLIENT"); 
        
        userRepository.save(newUser);
        return ResponseEntity.ok("Registration complete! You will be redirected to login...");
    }
}