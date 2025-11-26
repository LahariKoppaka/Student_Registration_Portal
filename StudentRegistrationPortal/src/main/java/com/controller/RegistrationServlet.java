package com.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.model.Student;
import com.model.Dao.StudentDao;

/**
 * Servlet implementation class RegistrationServlet
 */
@WebServlet("/RegistrationServlet")
public class RegistrationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("In DoGet");
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("In DoPost");
		

		HttpSession session = request.getSession(true);
		String firstName = request.getParameter("fName");
		System.out.println("FirstName :"+ firstName);
		
		String lastName = request.getParameter("lName");
		System.out.println("LastName :"+ lastName);
		
		String email = request.getParameter("email");
		System.out.println("Email :"+ email);
		
		long contactNo = Long.parseLong(request.getParameter("contactNo"));
		System.out.println("Contact No :"+ contactNo);
		
		LocalDate dob = LocalDate.parse(request.getParameter("dob"));
		System.out.println("DOB :"+dob);
		
		String gender = request.getParameter("gender");
		System.out.println("Gender :"+ gender);
		
		String qualification = request.getParameter("qualification");
		System.out.println("Qualification :"+ qualification);
		
		String[] skills = request.getParameterValues("skills");
		StringBuilder stuSkill = new StringBuilder("");
		for(String s: skills) {
			stuSkill.append(" "+s);
		}
		System.out.println("Skills :"+ Arrays.toString(skills));
		
		String academy = request.getParameter("academy");
		System.out.println("Academy :"+ academy);
		
		Student student = new Student();
		
		
		student.setFirstName(firstName);
		student.setLastName(lastName);
		student.setEmail(email);
		student.setContactNo(contactNo);
		student.setDob(dob);
		student.setGender(gender);
		student.setQualification(qualification);
		student.setAcademy(academy);
		student.setSkills(stuSkill.toString().trim());
		String defaultRole = "Student";
		student.setRole(defaultRole);

		int rollno =0;

		try {
			StudentDao stud = new StudentDao();
			rollno = stud.insertStudentDetails(student);
			if (rollno != 0) {
				
				String stuId = "S00" + student.getRollno();
				student.setStuUid(stuId);
				String password = student.getStuUid() + "@" + "123";
				boolean credentialInsertionSuccess = false;
				credentialInsertionSuccess = stud.insertStuCredentials(student,password,credentialInsertionSuccess);
				if(credentialInsertionSuccess) {
					session.setAttribute("successMsg", "RegistrationSuccess");
					session.setAttribute("stuCred1", student.getStuUid());
					session.setAttribute("stuCred2", password);
					response.sendRedirect("index.jsp");
				}else {
					response.sendRedirect("error.jsp");
				}
			}
			else {
				response.sendRedirect("error.jsp");
			}
			
			
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}
		
		
		
	}

}