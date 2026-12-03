package com.Details.Students.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Details.Students.Dto.StudentDto;
import com.Details.Students.Service.StudentService;
import com.Details.Students.entity.StudentEntity;

@RestController 
@RequestMapping ("/api/students")
public class StudentController {
    private  final StudentService studentService;
    public  StudentController(StudentService studentService){
        this.studentService= studentService;
    }
    @PostMapping 
    public StudentEntity addsStudent(@RequestBody  StudentDto dto){
        return studentService.addStudent(dto);
    }
    @GetMapping
    public List<StudentEntity> getAllStudents() {
        return studentService.getAllStudents();
}
    @PutMapping("/{id}")
    public StudentEntity updateStudent(
        @PathVariable Long id,
        @RequestBody StudentDto dto) {

    return studentService.updateStudent(id, dto);
}
@DeleteMapping("/{id}")
public String deleteStudent(@PathVariable Long id) {

    studentService.deleteStudent(id);

    return "Student deleted successfully";
}
}





