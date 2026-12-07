package com.Details.Students.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.Details.Students.entity.StudentEntity;

public interface StudentRepository extends MongoRepository<StudentEntity, String> {
    List<StudentEntity> findByNameContainingIgnoreCase(String name);
    boolean existsByNameAndDepartment(String name, String department);
    

}