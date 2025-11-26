package com.controller;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.model.Student;
import com.model.Dao.StudentDao;

/**
 * Servlet implementation class UpdateStudentServlet
 */
@WebServlet("/UpdateStudentServlet")
public class UpdateStudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(true);
		int rollno = 0;
		if(request.getParameter("rollno") != null) {
			rollno = Integer.parseInt(request.getParameter("rollno"));
			System.out.println(rollno);
		}
		String firstName = request.getParameter("fName");
		System.out.println("FirstName :" + firstName);

		String lastName = request.getParameter("lName");
		System.out.println("LastName :" + lastName);

		String email = request.getParameter("email");
		System.out.println("Email :" + email);

		long contactNo = Long.parseLong(request.getParameter("contactNo"));
		System.out.println("Contact No :" + contactNo);

		LocalDate dob = LocalDate.parse(request.getParameter("dob"));
		System.out.println("DOB :" + dob);

		String gender = request.getParameter("gender");
		System.out.println("Gender :" + gender);

		String qualification = request.getParameter("qualification");
		System.out.println("Qualification :" + qualification);

		String skills = request.getParameter("skills");
		System.out.println("Skills :" + skills);

		String academy = request.getParameter("academy");
		System.out.println("Academy :" + academy);
		
		String role = request.getParameter("role");
		System.out.println("Role :" +role);

		Student student = new Student();

		student.setRollno(rollno);
		student.setFirstName(firstName);
		student.setLastName(lastName);
		student.setEmail(email);
		student.setContactNo(contactNo);
		student.setDob(dob);
		student.setGender(gender);
		student.setQualification(qualification);
		student.setAcademy(academy);
		student.setSkills(skills);
		student.setRole(role);

		try {
			StudentDao stuDetail = new StudentDao();
			int result = stuDetail.updateStudentDetails(student);
			if (result == 1) {
				System.out.println("Your row is updated successfully");
				session.setAttribute("stuDetails",student);
				response.sendRedirect("index.jsp");
			} else {
				response.sendRedirect("error.jsp");
			}

		} catch (ClassNotFoundException | SQLException e) {

			e.printStackTrace();
		}

	}
}
