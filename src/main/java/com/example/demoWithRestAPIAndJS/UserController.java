package com.example.demoWithRestAPIAndJS;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;




import com.example.demoWithRestAPIAndJS.BadRequestException;
import com.example.demoWithRestAPIAndJS.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


/*
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/submit")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User savedUser = userRepository.save(user);
        return ResponseEntity.ok(savedUser);
    }
    
    
    
    @GetMapping("/all")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userRepository.findAll();
        return ResponseEntity.ok(users);
    }

    
    
    
}  

*/




@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;
    
    
    @Autowired
    private EmailService emailService;

    @PostMapping("/submit")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        // Business Validation: Prevent saving a user with missing criteria
        if (user.getName() == null || user.getName().trim().isEmpty()) {
            throw new BadRequestException("User name field cannot be blank or missing.");
        }
        
        User savedUser = userRepository.save(user);// This is for data upload to DataBase
        
        
        emailService.sendEmail(user.getEmail());// This is for Asychronous  Commounications.......
        
        
        
        
        return ResponseEntity.ok(savedUser);
    }

    @GetMapping("/all")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userRepository.findAll();
        
        // Business Validation: Throw exception if no users exist in database
        if (users.isEmpty()) {
            throw new ResourceNotFoundException("No user records were found in the database system.");
        }
        
        return ResponseEntity.ok(users);
    }
}
