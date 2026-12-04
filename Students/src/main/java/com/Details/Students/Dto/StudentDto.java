package com.Details.Students.Dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter 
@Getter 

public class StudentDto {
    private Long id;
// change spelling Department
//add @NotBlank annotation
@NotBlank (message = "student name cannot be empty")
    private  String name;
    private  String deparment;
    private  Integer age;
    private Integer mark;
    private String status;
}
