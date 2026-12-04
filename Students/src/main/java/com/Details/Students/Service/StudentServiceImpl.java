
package com.Details.Students.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Details.Students.entity.StudentEntity;
import com.Details.Students.repository.StudentRepository;
import com.Details.Students.CustomerException.StudentNotFoundException;
import com.Details.Students.Dto.StudentDto;


@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public StudentEntity addStudent(StudentDto dto) {

        StudentEntity student = new StudentEntity();

        student.setName(dto.getName());
        student.setDeparment(dto.getDeparment());
        student.setAge(dto.getAge());
        student.setMark(dto.getMark());
        student.setStatus(dto.getStatus());

        return studentRepository.save(student);
    }
    @Override
       public List<StudentEntity> getAllStudents() {
    return studentRepository.findAll();
}
@Override
public StudentEntity updateStudent(Long id, StudentDto dto) {

    StudentEntity student = studentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Student not found"));

    student.setName(dto.getName());
    student.setAge(dto.getAge());
    student.setMark(dto.getMark());
    student.setDeparment(dto.getDeparment());
    student.setStatus(dto.getStatus());

    return studentRepository.save(student);
}
@Override
public void deleteStudent(Long id) {
    StudentEntity student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
    studentRepository.delete(student);
}
@Override
public StudentEntity getStudentById(Long id) {
    return studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
}
@Override
public StudentEntity patchStudent(Long id, StudentDto dto) {
    StudentEntity student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
    if (dto.getName() != null) {
        student.setName(dto.getName());
    }
    if (dto.getDeparment() != null) {
        student.setDeparment(dto.getDeparment());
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
@Override
public StudentEntity getStudentById1(Long id) {
    return studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not found with ID: " + id));
}
}
