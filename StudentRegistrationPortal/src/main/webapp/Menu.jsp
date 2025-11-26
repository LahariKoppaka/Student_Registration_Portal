<%@page import="com.model.Student"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Menu</title>
</head>
<body background="images/OIP.jpg">
<%Student stuDetail = (Student) session.getAttribute("stuDetails");

%>

<nav>
		<a href="index.jsp" style="padding:20px;"><b><i> Home </i></b></a>   
		<a href="Register.jsp" style="padding:20px;"><b><i>Register</i></b> </a>
		<%if(stuDetail!=null){
			String stuRole = stuDetail.getRole();
			if(stuRole.equals("Admin")){%>
		<a href="FetchStudentDetailServlet" style="padding:20px;"><b><i>View Student Details</i></b></a>
		<%}
		}%>
		
		<a href="login.jsp" style="padding:20px;"><b><i>Login</i></b></a>
		<a href="logout.jsp" style="padding:20px;"><b><i>Logout</i></b> </a>
</nav>

</body>
</html>