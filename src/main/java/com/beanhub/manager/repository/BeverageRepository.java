package com.beanhub.manager.repository;

import com.beanhub.manager.model.Beverage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeverageRepository extends JpaRepository<Beverage, Long> {
    
}