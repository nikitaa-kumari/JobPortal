package com.project.jobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.jobportal.entities.User;


public interface UserRepository extends JpaRepository<User,Integer>{

    public User findById(int id);
    
}
