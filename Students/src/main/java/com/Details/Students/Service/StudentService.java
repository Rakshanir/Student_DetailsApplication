package com.Details.Students.Service;

import java.util.List;

import com.Details.Students.Dto.StudentDto;
import com.Details.Students.entity.StudentEntity;

public interface StudentService {
    StudentEntity addStudent(StudentDto dto);

    
    List<StudentEntity> getAllStudents();
    StudentEntity updateStudent(Long id, StudentDto dto);
    void deleteStudent(Long id);

}
