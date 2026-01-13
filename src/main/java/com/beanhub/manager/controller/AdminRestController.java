package com.beanhub.manager.controller;

import com.beanhub.manager.repository.DistributorRepository;
import com.beanhub.manager.entity.Distributor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin/machines")
public class AdminRestController {

    @Autowired
    private DistributorRepository distributorRepository;

    
    @GetMapping("/all")
    public List<Distributor> getAllMachines() {
        
        return (List<Distributor>) distributorRepository.findAll();
    }
}