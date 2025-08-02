package com.govind.springdatajpa.service;

import com.govind.springdatajpa.dto.StudentDto;
import com.govind.springdatajpa.dto.StudentResponseDto;
import com.govind.springdatajpa.model.School;
import com.govind.springdatajpa.model.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentMapper {

    public Student toStudent(StudentDto studentDto) {
        if (studentDto == null) {
            throw new NullPointerException("The student dto should not be null.");
        }

        var student = new Student();
        student.setFirstName(studentDto.firstName());
        student.setLastName(studentDto.lastName());
        student.setEmail(studentDto.email());
        student.setAge(studentDto.age());

        var school = new School();
        school.setId(studentDto.schoolId());

        student.setSchool(school);
        return student;
    }

    public StudentResponseDto toStudentResponseDto(Student student) {
        return new StudentResponseDto(
                student.getFirstName(),
                student.getLastName(),
                student.getEmail()
        );
    }


}
