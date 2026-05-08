package com.example.studentapp.service;


import java.util.List;


import com.example.studentapp.dto.StudentDto;

public interface StudentService {

    StudentDto saveStudent(StudentDto dto);

    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    StudentDto updateStudent(Long id, StudentDto dto);

    void deleteStudent(Long id);
}
