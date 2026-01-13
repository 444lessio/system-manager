package com.beanhub.manager.controller;

import com.beanhub.manager.model.User;

import com.beanhub.manager.repository.UserRepository;
import com.beanhub.manager.repository.DistributorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Optional;

@Controller
@CrossOrigin("*")
public class WebController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DistributorRepository distributorRepository;

    
    @GetMapping("/admin/monitor")
    public String paginaMonitoraggio(Model model) {
        
        model.addAttribute("distributors", distributorRepository.findAll());
        return "monitor"; 
    }

    
    @GetMapping("/addetto")
    public String paginaAddetto(Model model) {
        
        model.addAttribute("distributors", distributorRepository.findAll());
        return "maintenance-view"; 
    }

    
    @GetMapping("/client/home")
    public String paginaCliente(Model model, Principal principal) { 
        if (principal == null) return "redirect:/login";
        
        String username = principal.getName(); 
        User currentUser = userRepository.findByUsername(username);
        model.addAttribute("user", currentUser);
        return "client"; 
    }

    
    @GetMapping("/distributore/{id}")
    public String paginaDistributore(@PathVariable("id") String id, Model model) {
        model.addAttribute("machineId", id);
        return "distributor"; 
    }

    @GetMapping("/distributore")
    public String paginaDistributoreDefault() {
        return "redirect:/distributore/D-01";
    }

    @GetMapping("/login")
    public String login() {
        return "login"; 
    }

    @GetMapping("/register")
    public String paginaRegistrazione() {
        return "register"; 
    }

   

    @GetMapping("/api/user-info")
    @ResponseBody 
    public ResponseEntity<?> getUserInfo(@RequestParam Long userId) {
        return userRepository.findById(userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/api/purchase")
    @ResponseBody
    public ResponseEntity<String> purchase(@RequestParam Long userId, @RequestParam Double price) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (user.getCredit() >= price) {
                user.setCredit(user.getCredit() - price); 
                userRepository.save(user); 
                return ResponseEntity.ok("Successful purchase! Residual credit: " + String.format("%.2f", user.getCredit()) + " €");
            } else {
                return ResponseEntity.badRequest().body("Insufficient credit!");
            }
        }
        return ResponseEntity.badRequest().body("User not found.");
    }

    @PostMapping("/api/topup")
    @ResponseBody
    public ResponseEntity<String> topUp(@RequestParam Long userId, @RequestParam Double amount) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.setCredit(user.getCredit() + amount);
            userRepository.save(user);
            return ResponseEntity.ok("Charging done!");
        }
        return ResponseEntity.badRequest().body("USER NOT FOUND");
    }
}