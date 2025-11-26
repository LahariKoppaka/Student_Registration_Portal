package com.controller;

import java.io.IOException;

import javax.servlet.Servlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ServletInfo
 */

@WebServlet(urlPatterns = "/ServletInfo", name = "ServletInfo")
public class ServletInfo extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public ServletInfo() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see Servlet#init(ServletConfig)
	 */

	/*
	 * From the client page(web page - designed using html/jsp), the request will
	 * come to Servlet page(as per the form action servlet name in html/jsp)
	 * 
	 * Once it reaches Servlet page: the order of invoking methods in Servlet
	 * 1.init() 2.service() doGet() doPost()
	 * 
	 * If init/service methods are not there in servlet, then as per the form
	 * action method - get /post
	 * doGet() or doPost() will be invoked directly
	 * 
	 * If init/service methods are there in servlet, then order of invoking methods in Servlet
	 * 1.init() 2.service() 
	 * after that doGet or doPost has to be invoked from service methods only.
	 * 
	 * 
	 */

	public void init(ServletConfig config) throws ServletException {
		
		System.out.println("in init");

		/*
		 * We can assign Servlet specific parameters in web.xml and it can be accessed through 
		 * this "config" parameter.
		 * 
		 * We can store the details within <servlet> </servlet> tag in web.xml
		 * Refer web.xml for the same
		 */
		System.out.println(config.getServletName());
		System.out.println("UserName from ServletConfig: "+ config.getInitParameter("username"));
		System.out.println("UserName from ServletConfig: "+ config.getInitParameter("password"));
		// Context parameter can be assigned in web.xml
		// check for the tag <context-param> in web.xml to get the Driver name used
		// in our project to connect to MySQL DB

		ServletContext context = config.getServletContext();

		// This is how we can fetch the value of context parameter assigned in web.xml.

		System.out.println("Driver Name from ServletContext :"+context.getInitParameter("dname"));

	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		int n1= Integer.parseInt(request.getParameter("num1"));
		System.out.println("Number1 :" +n1);
		int n2= Integer.parseInt(request.getParameter("num2"));
		System.out.println("Number1 :" +n2);
		int total = n1+n2;
		response.getWriter().append("Addition of the numbers : "+ total);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}