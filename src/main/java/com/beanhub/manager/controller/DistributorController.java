package com.beanhub.manager.controller;

import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/distributor")
public class DistributorController {

    
    private static Map<String, Object> mockUserData = new HashMap<>();

    static {
        
        mockUserData.put("username", "Mario Rossi");
        mockUserData.put("credit", 5.00); 
        mockUserData.put("connected", true);
    }

   
    @GetMapping("/poll")
    public Map<String, Object> pollUserData() {
        return mockUserData;
    }

   
    @PostMapping("/buy")
    public Map<String, Object> buyBeverage(@RequestParam double price) {
        Map<String, Object> response = new HashMap<>();
        double currentCredit = (double) mockUserData.get("credit");

        if (currentCredit >= price) {
            
            currentCredit -= price;
            mockUserData.put("credit", currentCredit);
            
            response.put("status", "OK");
            response.put("message", "Delivery in progress...");
            response.put("newCredit", currentCredit);
        } else {
            response.put("status", "ERROR");
            response.put("message", "Insufficient credit!");
        }
        return response;
    }
}