package com.Details.Students.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;
@Getter 
@Setter
@Document(collection = "details")
public class StudentEntity {

    @Id
    private String id;

    private String name;
    private String department;
    private int age;
    private int mark;
    private String status;
    private double fees;
    
}