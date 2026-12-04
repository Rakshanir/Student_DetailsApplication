package com.Details.Students.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;


@Setter
@Document(collection = "details")
public class StudentEntity {

    @Id
    private String id;

    private String name;
    private String deparment;
    private int age;
    private int mark;
    private String status;
    public void setName(String name2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setName'");
    }
    public void setDepartment(String deparment) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setDepartment'");
    }
}