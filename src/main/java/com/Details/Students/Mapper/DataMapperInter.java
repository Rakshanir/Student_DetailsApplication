package com.Details.Students.Mapper;

import org.mapstruct.Mapper;
import com.Details.Students.Dto.StudentDto;
import com.Details.Students.entity.StudentEntity;

@Mapper(componentModel = "spring")
public interface DataMapperInter {

    StudentDto toDto(StudentEntity entity);

    StudentEntity toEntity(StudentDto dto);

}