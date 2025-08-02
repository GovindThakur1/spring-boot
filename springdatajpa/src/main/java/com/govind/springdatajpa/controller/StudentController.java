package com.govind.springdatajpa.controller;

import com.govind.springdatajpa.dto.StudentDto;
import com.govind.springdatajpa.dto.StudentResponseDto;
import com.govind.springdatajpa.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @PostMapping("/students")
    public StudentResponseDto createStudent(
            @Valid @RequestBody StudentDto studentDto
    ) {
        return this.studentService.saveStudent(studentDto);
    }


    @GetMapping("/students")
    public List<StudentResponseDto> findAllStudents() {
        return this.studentService.findAllStudents();
    }

    @GetMapping("/students/{studentId}")
    public StudentResponseDto findStudentById(@PathVariable Integer studentId) {
        return this.studentService.findStudentById(studentId);
    }


    @GetMapping("/students/search/{studentName}")
    public List<StudentResponseDto> findStudentsByName(@PathVariable String studentName) {
        return this.studentService.findStudentsByFirstName(studentName);
    }


    @DeleteMapping("/students/{studentId}")
    @ResponseStatus(HttpStatus.OK)
    public void delete(@PathVariable Integer studentId) {
        this.studentService.deleteById(studentId);
    }


    // handler for method argument not valid exception which in this project's case is raised when a value is missing
    // in student dto
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException exception
    ) {
        var errors = new HashMap<String, String>();
        exception
                .getBindingResult()
                .getAllErrors()
                .forEach(error -> {
                    var fieldName = ((FieldError) error).getField();
                    var errorMessage = error.getDefaultMessage();
                    errors.put(fieldName, errorMessage);
                });
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

}
