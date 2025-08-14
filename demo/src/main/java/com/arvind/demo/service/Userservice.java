package com.arvind.demo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.arvind.demo.models.User;
import com.arvind.demo.repository.Userrepository;

@Service  //For service classes (business logic)
public class Userservice {
    
    @Autowired
    private Userrepository userrepository;

    //create record
    public User createUser(User user){
        return userrepository.save(user);
    }

    public User getuserbyId(Long id){
        return userrepository.findById(id).orElseThrow(()-> new RuntimeException("user not found")); 
    }


} 


