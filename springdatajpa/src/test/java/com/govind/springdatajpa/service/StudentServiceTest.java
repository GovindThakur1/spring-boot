package com.govind.springdatajpa.service;

import com.govind.springdatajpa.dto.StudentDto;
import com.govind.springdatajpa.dto.StudentResponseDto;
import com.govind.springdatajpa.model.Student;
import com.govind.springdatajpa.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    // which service we want to test
    @InjectMocks
    private StudentService studentService;

    // declare the dependencies
    @Mock
    private StudentRepository studentRepository;
    @Mock
    private StudentMapper studentMapper;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }


    @Test
    public void should_successfully_save_a_student() {
        // Given
        StudentDto dto = new StudentDto(
                "John",
                "Doe",
                "john@gmail.com",
                34,
                3
        );

        Student student = new Student(
                "John",
                "Doe",
                "john@gmail.com",
                34
        );

        Student savedStudent = new Student(
                "John",
                "Doe",
                "john@gmail.com",
                34
        );

        savedStudent.setId(1);

        // mock the calls
        // here we need to simulate all the calls thats being made inside the method we want to test
        Mockito.when(studentMapper.toStudent(dto))
                .thenReturn(student);

        Mockito.when(studentRepository.save(student))
                .thenReturn(savedStudent);

        Mockito.when(studentMapper.toStudentResponseDto(savedStudent))
                .thenReturn(new StudentResponseDto("John", "Doe", "john@gmail.com"));


        // when
        StudentResponseDto responseDto = studentService.saveStudent(dto);

        // then
        assertEquals(dto.firstName(), responseDto.firstName());
        assertEquals(dto.lastName(), responseDto.lastName());
        assertEquals(dto.email(), responseDto.email());


        // verify that the methods inside saveStudent() are called only once
        Mockito.verify(studentMapper, Mockito.times(1)).toStudent(dto);
        Mockito.verify(studentRepository, Mockito.times(1)).save(student);
        Mockito.verify(studentMapper, Mockito.times(1)).toStudentResponseDto(savedStudent);
    }


    public void should_return_all_students() {
        // Given
        List<Student> students = new ArrayList<>();
        students.add(new Student(
                "John",
                "Doe",
                "john@gmail.com",
                3
        ));


        // mock the calls
        Mockito.when(studentRepository.findAll()).thenReturn(students);
        Mockito.when(studentMapper.toStudentResponseDto(Mockito.any(Student.class)))
                .thenReturn(new StudentResponseDto(
                        "John",
                        "Doe",
                        "john@gamil.com"
                ));


        // when
        List<StudentResponseDto> responseDtos = studentService.findAllStudents();

        // then
        assertEquals(students.size(), responseDtos.size());

        Mockito.verify(studentRepository, Mockito.times(1)).findAll();
    }


    @Test
    public void should_return_student_by_id() {
        // Given
        Integer studentId = 1;
        Student student = new Student(
                "John",
                "Doe",
                "john@gmail.com",
                3
        );

        // Mock the calls
        Mockito.when(studentRepository.findById(studentId))
                .thenReturn(Optional.of(student));
        Mockito.when(studentMapper.toStudentResponseDto(Mockito.any(Student.class)))
                .thenReturn(new StudentResponseDto(
                        "John",
                        "Doe",
                        "john@gmail.com"
                ));

        // When
        StudentResponseDto dto = studentService.findStudentById(studentId);

        assertEquals(dto.firstName(), student.getFirstName());
        assertEquals(dto.lastName(), student.getLastName());
        assertEquals(dto.email(), student.getEmail());

        // verify that the repository has been called only one time
        Mockito.verify(studentRepository, Mockito.times(1)).findById(studentId);
    }


    @Test
    public void should_return_student_by_name() {
        // Given
        String studentName = "John";
        List<Student> students = new ArrayList<>();
        students.add(new Student(
                "John",
                "Doe",
                "john@gmail.com",
                3
        ));

        // Mock the calls
        Mockito.when(studentRepository.findAllByFirstNameContaining(studentName))
                .thenReturn(students);
        Mockito.when(studentMapper.toStudentResponseDto(Mockito.any(Student.class)))
                .thenReturn(new StudentResponseDto(
                        "John",
                        "Doe",
                        "john@gmail.com"
                ));

        // When
        var responseDtos = studentService.findStudentsByFirstName(studentName);

        // Then
        assertEquals(students.size(), responseDtos.size());

        Mockito.verify(studentRepository, Mockito.times(1)).findAllByFirstNameContaining(studentName);
    }


}