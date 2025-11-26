package com.model;

import java.time.LocalDate;


public class Student {
	
	private int rollno;
	private String firstName;
	private String lastName;
	private String gender;
	private long contactNo;
	private String Qualification;
	private String email;
	private LocalDate dob;
	private String skills;
	private String Academy;
	private String StuUid;
	private String password;
	private String role;

	
	
	
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	
	public LocalDate getDob() {
		return dob;
	}
	public void setDob(LocalDate dob) {
		this.dob = dob;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getQualification() {
		return Qualification;
	}

	public void setQualification(String qualification) {
		Qualification = qualification;
	}

	public long getContactNo() {
		return contactNo;
	}
	public void setContactNo(long contactNo) {
		this.contactNo = contactNo;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getSkills() {
		return skills;
	}

	public void setSkills(String skills) {
		this.skills = skills;
	}

	public String getAcademy() {
		return Academy;
	}

	public void setAcademy(String academy) {
		Academy = academy;
	}

	public int getRollno() {
		return rollno;
	}

	public String getStuUid() {
		return StuUid;
	}

	public void setStuUid(String stuUid) {
		this.StuUid = stuUid;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
}
