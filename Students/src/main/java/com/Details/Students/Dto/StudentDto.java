package com.Details.Students.Dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Setter 
@Getter 

public class StudentDto {
    private String id;
// change spelling Department
//add @NotBlank annotation
@NotBlank 
    private  String name;
    @NotBlank 
    private  String department;
    @Min (15)
    @Max (30)
    private  Integer age;
    @Min (0)
    @Max (100)
    private Integer mark;
    @NotBlank 
    @Pattern (regexp ="Active|InActive")
    private String status;
}
