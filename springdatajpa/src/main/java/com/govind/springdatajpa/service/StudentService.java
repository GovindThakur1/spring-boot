package com.govind.springdatajpa.service;

import com.govind.springdatajpa.dto.StudentDto;
import com.govind.springdatajpa.dto.StudentResponseDto;
import com.govind.springdatajpa.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentService(StudentRepository studentRepository, StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    public StudentResponseDto saveStudent(StudentDto studentDto) {
        var student = studentMapper.toStudent(studentDto);
        var savedStudent = studentRepository.save(student);
        return studentMapper.toStudentResponseDto(savedStudent);
    }

    public List<StudentResponseDto> findAllStudents() {
        return studentRepository
                .findAll()
                .stream()
                .map(this.studentMapper::toStudentResponseDto)
                .toList();
    }


    public StudentResponseDto findStudentById(Integer id) {
        return studentRepository
                .findById(id)
                .map(this.studentMapper::toStudentResponseDto)
                .orElse(null);
    }

    public List<StudentResponseDto> findStudentsByFirstName(String firstName) {
        return studentRepository
                .findAllByFirstNameContaining(firstName)
                .stream()
                .map(this.studentMapper::toStudentResponseDto)
                .collect(Collectors.toList());
    }

    public void deleteById(Integer id) {
        this.studentRepository.deleteById(id);
    }


}
