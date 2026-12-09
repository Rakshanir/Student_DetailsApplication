
package com.Details.Students.Service;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import java.util.stream.Collectors;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.Details.Students.entity.StudentEntity;
import com.Details.Students.repository.StudentRepository;
import org.springframework.lang.NonNull;
import com.Details.Students.CustomerException.DuplicateStudentException;
import com.Details.Students.CustomerException.StudentNotFoundException;
import com.Details.Students.Dto.StudentDto;
import com.Details.Students.Mapper.DataMapperInter;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
@Service
public class StudentServiceImpl implements StudentService {
    @Autowired 
    private  StudentRepository studentRepository;
    @Autowired 
    private DataMapperInter dataMapperInter;
    @Override
    public StudentEntity addStudent(StudentDto dto){
        String id=dto.getId();
        if(id !=null && !id.trim().isEmpty()&&studentRepository.existsById(id)){
            throw new DuplicateStudentException("Student already exists with ID:"+id);
        }
        StudentEntity student= dataMapperInter.toEntity(dto);
        if(id==null || id.trim().isEmpty()){
            student.setId(UUID.randomUUID().toString());
        }
        return studentRepository.insert(student);
    }

   

@Override
public List<StudentDto> getAllStudents() {
////
    return studentRepository.findAll()
            .stream().map(dataMapperInter::toDto).collect(Collectors.toList());
}
@Override
public StudentEntity updateStudent(@NonNull String id, StudentDto dto) {
    StudentEntity student = studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not found with ID: " + id));
    student.setName(dto.getName());
    student.setAge(dto.getAge());
    student.setMark(dto.getMark());
    student.setDepartment(dto.getDepartment());
    student.setStatus(dto.getStatus());
    return studentRepository.save(student);
}
@Override
public void deleteStudent(@NonNull String id) {
    StudentEntity student = studentRepository.findById(id)
            .orElseThrow(() -> new StudentNotFoundException("Student not found with ID: " + id));
    if (student == null) {
        throw new StudentNotFoundException("Student not found with ID: " + id);
    }
    studentRepository.delete(student);
}
@Override
public StudentEntity getStudentById(@NonNull String id) {
    return studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
}
@Override 
public StudentEntity patchStudent(@NonNull String id, StudentDto dto) {
    StudentEntity student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
    if (dto.getName() != null) {
        student.setName(dto.getName());
    }
    if (dto.getDepartment() != null) {
        student.setDepartment(dto.getDepartment());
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
    return studentRepository.save(Objects.requireNonNull(student, "Student cannot be null"));
}
public StudentEntity getStudentById1(@NonNull String id) {
    return studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not found with ID: " + id));
}
@Override 
public List<StudentDto>  searchStudents(String name){
    return studentRepository.findByNameContainingIgnoreCase(name)
    .stream().map(dataMapperInter::toDto).collect(Collectors.toList());
}

@Override
public Map<String, Double> getTotalFeesByDepartment() {
    return studentRepository.findAll().stream().collect(Collectors.groupingBy(
                    student -> Objects.requireNonNull(student).getDepartment(),
                    Collectors.summingDouble(student -> Objects.requireNonNull(student).getFees())));
}
@Override 
public Page<StudentDto> getStudentsWithPagination(int page, int size, String sortBy, String direction){
    Sort sort;

    if(direction.equalsIgnoreCase("dese")){
        sort= Sort.by(sortBy).descending();
    }
    else{
        sort =Sort.by(sortBy).ascending();
    }
    Pageable pageable= PageRequest.of(page,size,sort);
    return studentRepository.findAll(pageable).map(dataMapperInter::toDto);
}
@Override
public Map<String, List<StudentDto>> getStudentGroupedByDepartment() {

    return studentRepository.findAll().stream().collect(Collectors.groupingBy(
                    StudentEntity::getDepartment,Collectors.mapping(dataMapperInter::toDto,Collectors.toList())));
}


}

