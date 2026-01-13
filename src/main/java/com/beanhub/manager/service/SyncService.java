package com.beanhub.manager.service;

import com.beanhub.manager.entity.Distributor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class SyncService {

    @Autowired
    private RestTemplate restTemplate;

    private final String MONITORING_API = "http://localhost:8080/monitoring-service-1.0-SNAPSHOT/api/sync";

    
    public void syncToJakarta(Distributor distributor) {
        try {
            System.out.println("[SYNC] Sending data to Jakarta by ID: " + distributor.getId());

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Distributor> request = new HttpEntity<>(distributor, headers);

            String response = restTemplate.postForObject(MONITORING_API, request, String.class);
            
            System.out.println("[SYNC OK] Jakarta Answer: " + response);

        } catch (Exception e) {
            System.err.println("[SYNC FAIL] Connection error: " + e.getMessage());
        }
    }

    
    public void deleteFromJakarta(String id) {
        try {
            String deleteUrl = MONITORING_API + "/" + id;
            System.out.println("[SYNC DELETE] Request deletion at: " + deleteUrl);
            
            
            HttpHeaders headers = new HttpHeaders();
            HttpEntity<Object> entity = new HttpEntity<>(headers);

            restTemplate.exchange(deleteUrl, HttpMethod.DELETE, entity, String.class);
            
            System.out.println("[SYNC DELETE OK] Deleted distributor on Jakarta.");

        } catch (Exception e) {
            
            System.err.println("[SYNC DELETE FAIL] Error: " + e.getMessage());
        }
    }


    public void updateInJakarta(Distributor d) {
        System.out.println("[SYNC UPDATE] Forwarding update...");
        syncToJakarta(d);
    }
}