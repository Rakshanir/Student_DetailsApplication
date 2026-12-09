package com.Details.Students.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
import com.Details.Students.Mapper.DataMapperInter;
import com.Details.Students.Response.ApiResponse;
import com.Details.Students.Service.StudentService;
import com.Details.Students.entity.StudentEntity;
import org.springframework.lang.NonNull;
import javax.validation.Valid;

@RestController 
@RequestMapping ("/api/students") 
public class StudentController {
    private  final StudentService studentService;
    private final DataMapperInter dataMapperInter;
    public  StudentController(StudentService studentService, DataMapperInter dataMapperInter){
        this.studentService= studentService;
        this.dataMapperInter= dataMapperInter;
    }
    //@PostMapping 
    //add @ valid annotation
    //public StudentEntity addsStudent(@Valid  @RequestBody  StudentDto dto){
      //  return studentService.addStudent(dto);
    //}
    @PostMapping
      public ResponseEntity<ApiResponse<StudentDto>> addStudent(
        @Valid @RequestBody StudentDto dto) {

    StudentEntity savedStudent = studentService.addStudent(dto);

    StudentDto responseDto = dataMapperInter.toDto(savedStudent);

    ApiResponse<StudentDto> response = new ApiResponse<>(
            HttpStatus.CREATED.value(),
            "Student created successfully",
            responseDto,
            null
    );

    return ResponseEntity.status(HttpStatus.CREATED).body(response);
}
    //ADD @REQUESTPARAM
    @GetMapping("/search")
    public String searchStudent(@RequestParam String name) {
        return "Searching student: " + name;
}
    @GetMapping("/searchs")
     public List<StudentDto> searchStudents(
        @RequestParam String name) {

    return studentService.searchStudents(name);
}
    //add get one student details method
    @GetMapping("/{id}")
     public StudentEntity getStudentById(@PathVariable @NonNull  String id) {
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
        @PathVariable @NonNull String id,
        @Valid @RequestBody StudentDto dto) {
            return studentService.updateStudent(id, dto);
}
@DeleteMapping("/{id}")
public String deleteStudent(@PathVariable @NonNull  String id) {
    studentService.deleteStudent(id);
    return "Student deleted successfully";
}
//ADD patch annotation 
@PatchMapping("/{id}")
public StudentEntity patchStudent(@PathVariable @NonNull  String id,@RequestBody StudentDto dto) {
    return studentService.patchStudent(id, dto);
}
@GetMapping("/grouping")
public ResponseEntity<ApiResponse<Map<String, List<StudentDto>>>>
        getStudentsGroupedByDepartment() {

    Map<String, List<StudentDto>> students =
            studentService.getStudentGroupedByDepartment();

    ApiResponse<Map<String, List<StudentDto>>> response =
            new ApiResponse<>(
                    HttpStatus.OK.value(),
                    "Students grouped by department successfully",
                    students,
                    null
            );

    return ResponseEntity.ok(response);
}
@GetMapping("/fees")
public ResponseEntity<ApiResponse<Map<String, Double>>> getTotalFeesByDepartment() {

    Map<String, Double> totalFees =
            studentService.getTotalFeesByDepartment();

    ApiResponse<Map<String, Double>> response = new ApiResponse<>(
            HttpStatus.OK.value(),
            "Department wise total fees calculated successfully",
            totalFees,
            null
    );

    return ResponseEntity.ok(response);
}
@GetMapping ("/page")
public ResponseEntity<ApiResponse<Page<StudentDto>>> getStudentsWithPaginatioEntity(@RequestParam (defaultValue = "0")int page,
  @RequestParam (defaultValue = "3")int size,
  @RequestParam (defaultValue = "name")String sortBy,
  @RequestParam (defaultValue = "asc")String direction){
    Page<StudentDto>students=studentService.getStudentsWithPagination(page, size,sortBy,direction);
    ApiResponse<Page<StudentDto>>response= new ApiResponse<>(
        HttpStatus.OK.value(),"Students retrieved successfully",students,null);
        return ResponseEntity.ok(response);
  }


}



