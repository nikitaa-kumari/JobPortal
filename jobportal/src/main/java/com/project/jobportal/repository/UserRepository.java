package com.project.jobportal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.jobportal.entities.User;
import java.util.List;


@Repository
public interface UserRepository extends JpaRepository<User, Integer>{

    // Check if email already exists
    boolean existsByEmail(String email);

     // Check if phone number already exists
    boolean existsByPhone(String phone);

   // Find user by email (Login ke time use hoga)
    Optional<User> findByEmail(String email);
    
}
