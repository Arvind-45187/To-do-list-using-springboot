package com.arvind.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.arvind.demo.models.Todo;

@Repository //For DAO/Repository (data access layer)
public interface Todorepository extends JpaRepository<Todo,Long>{

} 
