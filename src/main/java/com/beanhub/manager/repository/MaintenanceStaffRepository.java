package com.beanhub.manager.repository;

import com.beanhub.manager.entity.MaintenanceStaff;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaintenanceStaffRepository extends JpaRepository<MaintenanceStaff, Long> {
    
}