package com.Details.Students.Dto;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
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
    private  double fees;
}
