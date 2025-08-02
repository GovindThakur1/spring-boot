package com.govind.springdatajpa.service;

import com.govind.springdatajpa.dto.StudentDto;
import com.govind.springdatajpa.dto.StudentResponseDto;
import com.govind.springdatajpa.model.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class StudentMapperTest {

    private StudentMapper studentMapper;

    @BeforeEach
    void setUp() {
        studentMapper = new StudentMapper();
    }

    @Test
    public void shouldMapStudentDtoToStudent() {
        StudentDto dto = new StudentDto(
                "John",
                "Doe",
                "john@gmail.com",
                67,
                3
        );

        Student student = studentMapper.toStudent(dto);

        Assertions.assertEquals(dto.firstName(), student.getFirstName());
        Assertions.assertEquals(dto.lastName(), student.getLastName());
        Assertions.assertEquals(dto.email(), student.getEmail());
        Assertions.assertNotNull(student.getSchool());
        Assertions.assertEquals(dto.schoolId(), student.getSchool().getId());
    }


    @Test
    public void should_throw_null_pointer_exception_when_studentDto_is_null() {
        var exp = Assertions.assertThrows(NullPointerException.class, () -> studentMapper.toStudent(null));
        Assertions.assertEquals("The student dto should not be null.", exp.getMessage());
    }


    @Test
    public void shouldMapStudentToStudentResponseDeto() {
        Student student = new Student();
        student.setFirstName("Govind");
        student.setLastName("Thakur");
        student.setEmail("Govindt7256@gmail.com");
        student.setAge(98);
        student.setId(88);

        StudentResponseDto studentResponseDto = studentMapper.toStudentResponseDto(student);

        Assertions.assertEquals(student.getFirstName(), studentResponseDto.firstName());
        Assertions.assertEquals(student.getLastName(), studentResponseDto.lastName());
        Assertions.assertEquals(student.getEmail(), studentResponseDto.email());
    }


}