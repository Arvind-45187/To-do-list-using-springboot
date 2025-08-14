package com.arvind.demo.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.arvind.demo.models.Todo;
import com.arvind.demo.service.Todoservice;



@RestController//For MVC controllers (web layer)

@RequestMapping("/todo") // to set as a common endpoint.no need for writing the parent url repetedly
public class Todocontroller{

    @Autowired
    private Todoservice todoservice;
    //path variable(it should be declared within curly braces with id)
    @PostMapping("/create")
    public ResponseEntity<Todo> createuser(@RequestBody Todo todo){
        return new ResponseEntity<Todo>(todoservice.createTodo(todo),HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Todo> getMethodName(@PathVariable long id) {
            Todo createTodo = todoservice.gettodobyId(id);
            return new ResponseEntity<Todo>(createTodo,HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Todo>> getall(){
        return new ResponseEntity<List<Todo>>(todoservice.getalltoTodos(), HttpStatus.OK);
    }
    
    @PutMapping
    public ResponseEntity<Todo> update(@RequestBody Todo todo){
        return new ResponseEntity<>(todoservice.updatetodobyid(todo),HttpStatus.OK);
    }
    
    @DeleteMapping("/{id}")
    public void deletetodobyid(@PathVariable long id){
        todoservice.deletetodobyid(id);
    }
    


    @GetMapping("/out")
        public String gen(){
            return "success";
        }
        
    

    // public String getMethodName2() {
    //     return "todo with id";
    // }

    //requestparam
    // @GetMapping("")
    // public String getMethodName3(@RequestParam("todoid") long id) { //after question mark,u can write your own url
    //     return "todo with id "+id;
    // }

    //reqbody to hide details to provide security(ex:getting password as input by hiding the password in url)
    
     
    
    
    
}
