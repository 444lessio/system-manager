package com.beanhub.manager.repository;

import com.beanhub.manager.entity.Distributor; 
import org.springframework.data.jpa.repository.JpaRepository;

public interface DistributorRepository extends JpaRepository<Distributor, String> {
}