package com.controller;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.Servlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.model.Student;
import com.model.Dao.LoginDao;
import com.model.Dao.StudentDao;



/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class Login extends HttpServlet {
	

	/**
	 * @see HttpServlet#service(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();
		

		String username = request.getParameter("Uid");
		String password = request.getParameter("password");

		String pwdFromDB = "";
		String roleFromDB = "";
		
		try {
				ResultSet rs =null;
				LoginDao login = new LoginDao();
				StudentDao student = new StudentDao();
				Student stuDetails = new Student();
				
				rs = login.validateCredentials(username);
				
				if (rs != null) {
					while (rs.next()) {
						pwdFromDB = rs.getString("password");
						roleFromDB = rs.getString("role");
					}
				}
				
				if (password.equals(pwdFromDB)) {
					
					stuDetails = student.fetchStudentDetail(username);
					stuDetails.setRole(roleFromDB);
					session.setAttribute("stuDetails", stuDetails);
					session.setAttribute("successMsg", "LoginSuccess");
					response.sendRedirect("index.jsp");
					
				} else {
					session.setAttribute("errorMsg", "LoginError");
					response.sendRedirect("login.jsp");
				}
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	

}