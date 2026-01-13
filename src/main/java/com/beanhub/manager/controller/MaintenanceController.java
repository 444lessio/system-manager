package com.beanhub.manager.controller;

import com.beanhub.manager.entity.Distributor;
import com.beanhub.manager.repository.DistributorRepository;
import com.beanhub.manager.service.SyncService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity; 
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*; 

@Controller
public class MaintenanceController {

    @Autowired
    private DistributorRepository distributorRepo;

    @Autowired
    private SyncService syncService;

    @GetMapping("/maintenance-view")
    public String viewDashboard(Model model) {
        model.addAttribute("distributors", distributorRepo.findAll());
        return "maintenance-view";
    }

    
    @PostMapping("/maintenance/updateStatus")
    @ResponseBody 
    public ResponseEntity<?> updateStatus(@RequestParam String id, @RequestParam String newStatus) {
        
        Distributor d = distributorRepo.findById(id).orElse(null);

        if (d != null) {
            
            d.setStatus(newStatus);
            distributorRepo.save(d);
            
            
            syncService.updateInJakarta(d);
            
            
            return ResponseEntity.ok("successfully updated");
        }

        return ResponseEntity.status(404).body("Distributor not found");
    }
}