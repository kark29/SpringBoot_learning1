package com.example.studentapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.studentapp.dto.StudentDto;
import com.example.studentapp.entity.Student;
import com.example.studentapp.exception.ResourceNotFoundException;
import com.example.studentapp.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService{
	private final StudentRepository repository;
	

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }
    
    private StudentDto mapToDto(Student student) {
        StudentDto dto = new StudentDto();
        dto.setId((Long) student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setCourse(student.getCourse());
        return dto;
    }

    @Override
    public StudentDto saveStudent(StudentDto dto) {

        Student student = new Student();

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setCourse(dto.getCourse());

        Student savedStudent = repository.save(student);

        return mapToDto(savedStudent);
    }

    @Override
    public List<StudentDto> getAllStudents() {

        List<Student> students = repository.findAll();

        return students.stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public StudentDto getStudentById(Long id) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));

        return mapToDto(student);
    }
    
    @Override
    public StudentDto updateStudent(Long id, StudentDto dto) {

        Student existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id:" + id));

        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing.setCourse(dto.getCourse());

        Student updatedStudent = repository.save(existing);

        return mapToDto(updatedStudent);
    }
    
    @Override
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }
}
