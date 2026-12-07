package com.Details.Students.Service;

import java.util.List;
import java.util.Map;

import com.Details.Students.Dto.StudentDto;
import com.Details.Students.entity.StudentEntity;

public interface StudentService {
        StudentEntity addStudent(StudentDto dto);
           List<StudentDto> getAllStudents();
                StudentEntity updateStudent(String id, StudentDto dto);
                void deleteStudent(String id);
                //add get by id method
                StudentEntity getStudentById(String id);
                //add patch method
                StudentEntity patchStudent(String id, StudentDto dto);
                List<StudentDto> searchStudents(String name);
                Map<String, List<StudentDto>> getStudentGroupedByDepartment();
                Map<String, Double> getTotalFeesByDepartment();
               
                
    

}
