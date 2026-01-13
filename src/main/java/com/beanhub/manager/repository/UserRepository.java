package com.beanhub.manager.repository;

import com.beanhub.manager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, Long> {
    
    
    User findByUsername(String username);

   
    boolean existsByUsername(String username);
}