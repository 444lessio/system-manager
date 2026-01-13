package com.beanhub.manager.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime; 

@Entity
@Table(name = "distributors_main")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Distributor {
    
    @Id
    private String id; 
    
    private String city;
    
    private String position;
    
    private Double latitude;
    
    private Double longitude;
    
    private String status; 

    
    @Column(name = "last_heartbeat")
    private LocalDateTime lastHeartbeat;
}