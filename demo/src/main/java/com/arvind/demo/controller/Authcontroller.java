package com.arvind.demo.controller;

import org.springframework.web.bind.annotation.RestController;

import com.arvind.demo.Utils.JwtUtil;
import com.arvind.demo.models.User;
import com.arvind.demo.repository.Userrepository;
import com.arvind.demo.service.Userservice;

import lombok.RequiredArgsConstructor;
import lombok.var;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;


@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class Authcontroller {
   
   private final Userrepository userrepository;
   private final Userservice userservice;
   private final PasswordEncoder passwordEncoder;
   private final JwtUtil jwtUtil;

   @PostMapping("/register")
   public ResponseEntity<String> registeruser(@RequestBody Map<String,String> body) {
       String email = body.get("email");
       String password = passwordEncoder.encode(body.get("password"));

       if(userrepository.findByEmail(email).isPresent()){
         return new ResponseEntity<>("email already exists",HttpStatus.CONFLICT);
       }

       userservice.createUser(User.builder().email(email).password(password).build());
       return new ResponseEntity<>("successfully registered",HttpStatus.CREATED);

    }
    @PostMapping("/login")
    public ResponseEntity<?> loginuser(@RequestBody Map<String,String> body) {
        String email = body.get("email");
        String password = body.get("password");

        var useroptional = userrepository.findByEmail(email);
        if(useroptional.isEmpty()){
          return new ResponseEntity<>("User not registererd",HttpStatus.UNAUTHORIZED);
        }
        User user = useroptional.get();
        if(!passwordEncoder.matches(password, user.getPassword())){
           return new ResponseEntity<>("invalid user",HttpStatus.UNAUTHORIZED);
        }

        String token = jwtUtil.generateToken(email);
        return ResponseEntity.ok(Map.of("token",token));
  }
    
}
