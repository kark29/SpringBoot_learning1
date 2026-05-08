package com.example.studentapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.studentapp.service.StudentService;

import jakarta.validation.Valid;

import com.example.studentapp.dto.StudentDto;

@RestController
@RequestMapping("/api/students")
public class StudentController {

	private final StudentService service;

	public StudentController(StudentService service) {
		this.service = service;
	}

	@PostMapping
	public StudentDto createStudent(@Valid @RequestBody StudentDto dto) {
		return service.saveStudent(dto);
	}

	@GetMapping
	public List<StudentDto> getAllStudents() {
		return service.getAllStudents();
	}
	
	@GetMapping("/{id}")
	public StudentDto getStudent(@PathVariable Long id) {
		return service.getStudentById(id);
	}
	
	@PutMapping("/{id}")
	public StudentDto updateStudent(@PathVariable Long id, @Valid @RequestBody StudentDto dto) {

		return service.updateStudent(id, dto);
	}

	@DeleteMapping("/{id}")
	public String deleteStudent(@PathVariable Long id) {
		service.deleteStudent(id);
		return "Deleted successfully";
	}
}
