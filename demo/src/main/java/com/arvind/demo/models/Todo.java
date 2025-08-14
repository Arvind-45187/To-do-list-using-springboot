package com.arvind.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;


@Entity
@Data

public class Todo {
    @GeneratedValue
    @Id
    long id;
    String name;
    boolean iscompleted;

    

}
