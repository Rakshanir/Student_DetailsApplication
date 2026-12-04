
package com.Details.Students.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Details.Students.entity.StudentEntity;
import com.Details.Students.repository.StudentRepository;
import com.Details.Students.CustomerException.StudentNotFoundException;
import com.Details.Students.Dto.StudentDto;
import com.Details.Students.Mapper.StudentMapper;


@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
@Autowired 
    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    @Override
      public StudentEntity addStudent(StudentDto dto) {

    StudentEntity student = StudentMapper.toEntity(dto);

    return studentRepository.save(student);
}

        
    
    @Override
       public List<StudentEntity> getAllStudents() {
    return studentRepository.findAll();
}
public StudentEntity updateStudent(String id, StudentDto dto) {

    StudentEntity student = studentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Student not found"));

    student.setName(dto.getName());
    student.setAge(dto.getAge());
    student.setMark(dto.getMark());
    student.setDepartment(dto.getDeparment());
    student.setStatus(dto.getStatus());

    return studentRepository.save(student);
}
public void deleteStudent(String id) {
    StudentEntity student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
    studentRepository.delete(student);
}
@Override
public StudentEntity getStudentById(String id) {
    return studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
}
public StudentEntity patchStudent(String id, StudentDto dto) {
    StudentEntity student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
    if (dto.getName() != null) {
        student.setName(dto.getName());
    }
    if (dto.getDeparment() != null) {
        student.setDepartment(dto.getDeparment());
    }
    if (dto.getAge() != null) {
        student.setAge(dto.getAge());
    }
    if (dto.getMark() != null) {
        student.setMark(dto.getMark());
    }
    if (dto.getStatus() != null) {
        student.setStatus(dto.getStatus());
    }
    return studentRepository.save(student);
}
public StudentEntity getStudentById1(String id) {
    return studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not found with ID: " + id));
}
}

