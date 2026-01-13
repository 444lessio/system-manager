package com.beanhub.manager.controller;

import com.beanhub.manager.model.User;
import com.beanhub.manager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/client")
@CrossOrigin(origins = "*")
public class ClientController {

    @Autowired
    private UserRepository userRepository;

  
    @GetMapping("/balance/{userId}")
    public ResponseEntity<?> getBalance(@PathVariable Long userId) {
        Optional<User> user = userRepository.findById(userId);
        if (user.isPresent()) {
            return ResponseEntity.ok(Map.of("credit", user.get().getCredit()));
        }
        return ResponseEntity.notFound().build();
    }


    @PostMapping("/topup")
    public ResponseEntity<?> topUp(@RequestBody Map<String, Object> payload) {
        
        Long userId = Long.valueOf(payload.get("userId").toString());
        Double amount = Double.valueOf(payload.get("amount").toString());

        Optional<User> userOpt = userRepository.findById(userId);
        
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            
            double newCredit = user.getCredit() + amount;
            user.setCredit(newCredit);
            userRepository.save(user); 
            
            return ResponseEntity.ok(Map.of(
                "message", "Charging done!", 
                "newCredit", newCredit
            ));
        }
        return ResponseEntity.badRequest().body("USER NOT FOUND");
    }



  
    @PostMapping("/purchase")
    public ResponseEntity<?> purchase(@RequestBody Map<String, Object> payload) {
        try {
            Long userId = Long.valueOf(payload.get("userId").toString());
            Double price = Double.valueOf(payload.get("amount").toString());

            User user = userRepository.findById(userId).orElse(null);

            if (user == null) {
                return ResponseEntity.badRequest().body("USER NOT FOUND");
            }

            
            if (user.getCredit() >= price) {
                double nuovoSaldo = user.getCredit() - price;
                user.setCredit(nuovoSaldo);
                userRepository.save(user);

                return ResponseEntity.ok(Map.of(
                    "message", "Purchase made!", 
                    "newBalance", nuovoSaldo,
                    "status", "SUCCESS"
                ));
            } else {
                return ResponseEntity.status(400).body(Map.of(
                    "message", "Insufficient credit!", 
                    "status", "NO_CREDIT"
                ));
            }

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error in purchase request");
        }
    }
}