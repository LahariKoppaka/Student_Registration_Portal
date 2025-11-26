package com.controller;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.model.Student;
import com.model.Dao.StudentDao;

/**
 * Servlet implementation class FetchStudentDetailServlet
 */
@WebServlet("/FetchStudentDetailServlet")
public class FetchStudentDetailServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	 doPost(request,response);
	}
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = request.getSession(true);
		ArrayList<Student> studentList = new ArrayList<Student>();
		
		try {
			
			StudentDao studentDao = new StudentDao(); 
	
			ResultSet rs = studentDao.fetchStudentDetails();
			
			
			if(rs!=null) {
				while(rs.next()) {
					Student std = new Student();
					
					std.setRollno(rs.getInt("rollno"));
					std.setFirstName(rs.getString("firstName"));
					std.setLastName(rs.getString("lastname"));
					std.setGender(rs.getString("gender"));
					std.setEmail(rs.getString("email"));
					std.setContactNo(rs.getLong("contactno"));
					std.setDob(rs.getDate("dob").toLocalDate());
					std.setAcademy(rs.getString("academy"));
					std.setQualification(rs.getString("qualification"));
					std.setSkills(rs.getString("skills"));
				
					studentList.add(std);
					
				}
			}
		
			
			
			
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}
		session.setAttribute("studentlist", studentList);

		response.sendRedirect("studentDetails.jsp");
		
	}
	

}
