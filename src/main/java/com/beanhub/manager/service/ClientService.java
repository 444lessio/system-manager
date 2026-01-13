package com.beanhub.manager.service;

import com.beanhub.manager.entity.Client;
import com.beanhub.manager.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    
    public Client registerClient(Client client) {
        if (clientRepository.findByEmail(client.getEmail()).isPresent()) {
            throw new RuntimeException("Email already in use!");
        }
        return clientRepository.save(client);
    }

    // Login
    public Client login(String email, String password) {
        
        return clientRepository.findByEmailAndPassword(email, password)
                .orElse(null); 
    }
}