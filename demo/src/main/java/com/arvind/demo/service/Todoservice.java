package com.arvind.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.arvind.demo.models.Todo;
import com.arvind.demo.repository.Todorepository;

@Service  //For service classes (business logic)
public class Todoservice {
    
    @Autowired
    private Todorepository todorepository;

    //create record
    public Todo createTodo(Todo todo){
        return todorepository.save(todo);
    }

    public Todo gettodobyId(Long id){
        return todorepository.findById(id).orElseThrow(()-> new RuntimeException("todo not found")); 
    }

    public List<Todo> getalltoTodos(){
        return todorepository.findAll();
    }

    public Todo updatetodobyid(Todo todo){
        return todorepository.save(todo);
    }

    public void deletetodobyid(long id){
        // todorepository.delete(gettodobyId(id));
        todorepository.delete(gettodobyId(id));
    }

} 


