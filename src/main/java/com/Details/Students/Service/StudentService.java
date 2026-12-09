package com.Details.Students.Service;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;

import com.Details.Students.Dto.StudentDto;
import com.Details.Students.entity.StudentEntity;
import org.springframework.lang.NonNull;

public interface StudentService {
        StudentEntity addStudent(StudentDto dto);
           List<StudentDto> getAllStudents();
                StudentEntity updateStudent(@NonNull String id, StudentDto dto);
                void deleteStudent(@NonNull String id);
                //add get by id method
                StudentEntity getStudentById(@NonNull String id);
                //add patch method
                StudentEntity patchStudent(@NonNull String id, StudentDto dto);
                List<StudentDto> searchStudents(String name);
                Map<String, Double> getTotalFeesByDepartment();
                Page<StudentDto> getStudentsWithPagination(int page, int size, String sortBy, String direction);
                Map<String, List<StudentDto>> getStudentGroupedByDepartment();
               
                
    

}
