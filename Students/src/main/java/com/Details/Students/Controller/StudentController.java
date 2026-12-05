package com.Details.Students.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Details.Students.Dto.StudentDto;
import com.Details.Students.Service.StudentService;
import com.Details.Students.entity.StudentEntity;

import jakarta.validation.Valid;

@RestController 
@RequestMapping ("/api/students") 
public class StudentController {
    private  final StudentService studentService;
    public  StudentController(StudentService studentService){
        this.studentService= studentService;
    }
    @PostMapping 
    //add @ valid annotation
    public StudentEntity addsStudent(@Valid  @RequestBody  StudentDto dto){
        return studentService.addStudent(dto);
    }
    //ADD @REQUESTPARAM
    @GetMapping("/search")
    public String searchStudent(@RequestParam String name) {
        return "Searching student: " + name;
}
    //add get one student details method
    @GetMapping("/{id}")
     public StudentEntity getStudentById(@PathVariable String id) {
    return studentService.getStudentById(id);
}
    @GetMapping
      public List<StudentDto> getAllStudents() {
    return studentService.getAllStudents();
}

    //public List<StudentEntity> getAllStudents() {
        //return studentService.getAllStudents();
//}

    @PutMapping("/{id}")
    public StudentEntity updateStudent(
        //add @valid annotation
        @PathVariable String id,
        @Valid @RequestBody StudentDto dto) {
            return studentService.updateStudent(id, dto);
}
@DeleteMapping("/{id}")
public String deleteStudent(@PathVariable String id) {
    studentService.deleteStudent(id);
    return "Student deleted successfully";
}
//ADD patch annotation 
@PatchMapping("/{id}")
public StudentEntity patchStudent(@PathVariable String id,@RequestBody StudentDto dto) {
    return studentService.patchStudent(id, dto);
}

}




