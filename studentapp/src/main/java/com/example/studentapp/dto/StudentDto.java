package com.example.studentapp.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class StudentDto {
	private Long id;

	@NotBlank(message = "Name is required")
	private String name;

	@Email
	private String email;

	@NotBlank
	private String course;

	public void setName(String name) {
		this.name = name;

	}

	public void setEmail(String email) {
		this.email = email;

	}

	public void setId(Long id) {
		this.id = id;

	}

	public void setCourse(String course) {
		this.course = course;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public String getCourse() {
		return course;
	}

}
