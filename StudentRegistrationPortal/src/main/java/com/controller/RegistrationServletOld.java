package com.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.model.Student;
import com.model.Dao.StudentDao;

/**
 * Servlet implementation class RegistrationServletOld
 */
@WebServlet("/RegistrationServletOld")
public class RegistrationServletOld extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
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
		
		Student student = new Student();
		
		student.setFirstName(firstName);
		student.setLastName(lastName);
		student.setEmail(email);
		student.setContactNo(contactNo);
		//student.setDob(dob);
	

		try {
			
			StudentDao studentDao = new StudentDao(); 
	
			int result = studentDao.insertStudentDetails(student);
	
			if (result == 1) {
				System.out.println("Row inserted successfully");
			}
			
			ResultSet rs = studentDao.fetchStudentDetails();
			
			//to generate a webpage through servlet
			
			//1.create a PrintWriter object
			
			PrintWriter out = response.getWriter();
			
			response.setContentType("text/html");
			
			out.println("<html><head><title>Student Details</title></head>");
			out.println("<body>");
			out.println("<form action = studentDetails.jsp method = post>");
			out.println("<input type=text name=fName value=Lahari><br>");
			out.println("<input type=text name=lName value=Koppaka><br>");
			out.println("<input type=hidden name=email value=lahari24@gmail.com><br>");
			out.println("<input type=submit value=submit><br>");
			out.println("</form></body></html>");
			
			
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}
		
		session.setAttribute("studentDetails", student);
		
		//response.sendRedirect("studentDetails.jsp?fName="+firstName +"&Student="+student);

		response.sendRedirect("studentDetails.jsp");
		
	}


}
