package com.Details.Students.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Details.Students.entity.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity, Long>{

}
