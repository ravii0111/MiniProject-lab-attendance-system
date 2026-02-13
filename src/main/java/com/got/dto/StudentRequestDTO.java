package com.got.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class StudentRequestDTO {
	@NotBlank(message = "Name is required")
	 private String name;
	
	@NotBlank(message = "email is required")
	@Email
	 private String email;
	
	@NotBlank(message = "Roll no required")
	private String rollno;
	 
	 public String getName() {
		return name;
	}

	public String getRollno() {
		return rollno;
	}

	 public void setRollno(String rollno) {
		 this.rollno = rollno;
	 }

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

//	 public StudentRequestDTO(String name, String email, String rollno) {
//		this.name = name;
//		this.email = email;
//		this.rollno = rollno;
//	}
	
	public StudentRequestDTO() {
		// TODO Auto-generated constructor stub
	}

}
