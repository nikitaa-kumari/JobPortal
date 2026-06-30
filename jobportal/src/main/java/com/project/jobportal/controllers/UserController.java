package com.project.jobportal.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.project.jobportal.entities.User;
import com.project.jobportal.services.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
public class UserController {

    @Autowired
   private UserService userService;

    //get all user handler
    @GetMapping("/users")
    public List<User> getUsers(){
        return this.userService.getAllUsers();
    }

    //get single user handler
    @GetMapping("/users/{id}")
    public User getuser(@PathVariable("id") int id){
        return userService.getUserById(id);
    }

    //new user handler
    @PostMapping("/users")
    public User addUser(@RequestBody User user){
         User u = this.userService.adduser(user);
        return u;
    }
    
    // delete user handler
    @DeleteMapping("/users/{userId}")
    public void deleteUser(@PathVariable("userId") int userId){
      this.userService.deleteUser(userId);
    }

    //update user handler
    @PutMapping("/users/{userId}")
    public User updateUser(@RequestBody User user,@PathVariable("userId") int userId){
        this.userService.updateUser(user,userId);
        return user;
    }
}

