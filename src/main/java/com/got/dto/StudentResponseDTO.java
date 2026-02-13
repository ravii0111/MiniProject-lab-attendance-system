package com.got.dto;

public class StudentResponseDTO {
	private Long id;
	private String name;
	private String email;
	private String rollno;
	
	public StudentResponseDTO(Long id, String name, String email, String rollno) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.rollno = rollno;
	}

	public String getRollno() {
		return rollno;
	}

	public void setRollno(String rollno) {
		this.rollno = rollno;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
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

}
