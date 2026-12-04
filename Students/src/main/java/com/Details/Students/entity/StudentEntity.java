package com.Details.Students.entity;

import org.springframework.context.annotation.DependsOn;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.GenerationType;


@Entity 
@Document (collection = "details")
//@Table (name="student_details")
// add getter setteer annotation
@Getter 
@Setter 

public class StudentEntity {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private  Long id;
    private  String name;
    // change spelling Department
    private String deparment;
    private  int age;
    private  int mark;
    private String status;
}
