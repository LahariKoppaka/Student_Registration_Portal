<%@page import="com.model.Student"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Details</title>
</head>
<body>
This is my JSP
<h1>Getting student details From Request(By default it will be null as Http request is not retained for every redirection )</h1>
<%
String firstName = request.getParameter("fName");%><br>
<% out.println("FirstName :"+ firstName);%>
<%String lastName = request.getParameter("lName");%><br>
<%out.println("LastName :"+ lastName);%>
<%String email = request.getParameter("email");%><br>
<%out.println("Email id :"+ email);%><br>
<h1>Getting student details From Session</h1>
<%Student student = (Student)session.getAttribute("studentDetails");%><br>
<%out.println("Email id :"+ student.getEmail());%><br>
<% out.println("FirstName :"+ student.getFirstName());%><br>
<%out.println("LastName :"+ student.getLastName());%><br>
<!-- Long contactNo = Long.parseLong(request.getParameter("contactNo")); %> -->  
<!--  out.println("ContactNo :"+ contactNo);%> -->



</body>
</html>