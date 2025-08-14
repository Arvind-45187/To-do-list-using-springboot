package com.arvind.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arvind.demo.models.User;

public interface Userrepository extends JpaRepository<User,Long>{
    //find user by email
    Optional<User> findByEmail(String email);
}
