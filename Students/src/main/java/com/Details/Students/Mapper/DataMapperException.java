package com.Details.Students.Mapper;

import com.Details.Students.Dto.StudentDto;
import com.Details.Students.entity.StudentEntity;

public class DataMapperException {
    public static StudentEntity toEntity(StudentDto dto) {
        StudentEntity student = new StudentEntity();
        student.setName(dto.getName());
        student.setDepartment(dto.getDepartment());

        if (dto.getAge() != null) {
            student.setAge(dto.getAge());
        }

        if (dto.getMark() != null) {
            student.setMark(dto.getMark());
        }

        student.setStatus(dto.getStatus());

        return student;
    }
    public static StudentDto toDto(StudentEntity student) {
        StudentDto dto = new StudentDto();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setDepartment(student.getDepartment());
        dto.setAge(student.getAge());
        dto.setMark(student.getMark());
        dto.setStatus(student.getStatus());
        return dto;
    }
}