package com.Details.Students.Exception;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.Details.Students.CustomerException.DuplicateStudentException;
import com.Details.Students.CustomerException.StudentNotFoundException;
import com.Details.Students.Response.ApiResponse;
@RestControllerAdvice 
public class GlobalException {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidationErrors(
            MethodArgumentNotValidException ex) {
                Map<String, String> errors = new LinkedHashMap<>();
                for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }

        ApiResponse<Object> response = new ApiResponse<>(
                HttpStatus.BAD_REQUEST.value(),
                "Validation failed",null,errors);
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleStudentNotFound(
            StudentNotFoundException ex) {ApiResponse<Object> response = new ApiResponse<>(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),null,null);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
    @ExceptionHandler(DuplicateStudentException.class)
    public ResponseEntity<ApiResponse<Object>>handleDuplicateStudent(DuplicateStudentException ex){
        ApiResponse<Object>response= new ApiResponse<Object>(HttpStatus.CONFLICT.value(),ex.getMessage(),null, null);
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);

    }

}
