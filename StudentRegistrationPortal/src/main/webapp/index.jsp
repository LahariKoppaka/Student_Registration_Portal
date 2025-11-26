<%@page import="com.model.Student"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home</title>
</head>
<body background="images/OIP.jpg">
<!--  <img alt="Image Not Found" src="images/bg.jpeg" width=500px height=300px>-->
<%@ include file ="Menu.jsp" %><br>
<%
	String successMsg = (String) session.getAttribute("successMsg");
	//String errorMsg = (String) session.getAttribute("errorMsg");
	String stuCred1 = (String) session.getAttribute("stuCred1");
	String stuCred2 = (String) session.getAttribute("stuCred2");
	Student stuDetails = (Student) session.getAttribute("stuDetails");

	session.removeAttribute("stuCred1");
	session.removeAttribute("stuCred2");
	if(stuDetails!=null){
		if (successMsg == "RegistrationSuccess") { 
		%>
		<h2>Registration Successfully done.</h2>

		<h3>
			UserName :<%=stuCred1%></h3>
		<h3>
			Password :<%=stuCred2%></h3>

		<h2>Please use these details for logging in.</h2>

	<%  } %>
		<h3>Welcome <%=stuDetails.getFirstName()%></h3>
		<h4><i><u>Profile Detail:</u></i></h4>
		<form action = "UpdateStudentServlet" method="post">
		<table>
			<tr>
				<td>RollNo:</td>
				<td><input type=text name=rollno value=<%=stuDetails.getRollno()%> readonly="readonly" ></td>
			</tr>
			<tr>
				<td>FirstName:</td>
				<td><input type=text name=fName value=<%=stuDetails.getFirstName() %>></td>
			</tr>
			<tr>
				<td>LastName:</td>
				<td><input type=text name=lName value=<%=stuDetails.getLastName()%>></td>
			</tr>
			<tr>
				<td>Gender:</td>
				<td><input type=text name=gender value=<%=stuDetails.getGender() %>></td>
			</tr>
			<tr>
				<td>ContactNo:</td>
				<td><input type=text name=contactNo value=<%=stuDetails.getContactNo() %>></td>
			</tr>
			<tr>
				<td>Email:</td>
				<td><input type=text name=email value=<%=stuDetails.getEmail()%>></td>
			</tr>
			<tr>
				<td>DOB:</td>
				<td><input type=text name=dob value=<%= stuDetails.getDob()%>></td>
			</tr>
			<tr>
				<td>Academy:</td>
				<td><input type=text name=academy value=<%=stuDetails.getAcademy()%>></td>
			</tr>
			<tr>
				<td>Qualification:</td>
				<td><input type=text name=qualification value=<%=stuDetails.getQualification()%>></td>
			</tr>
			<tr>
				<td>Skills:</td>
				<td><input type=text name=skills value="<%=stuDetails.getSkills()%>"></td>
			</tr>
			<tr>
				<td colspan="11" align="center" ><input type =submit value=update></td>
			</tr>
		</table>
		<input type=hidden name=role value=<%=stuDetails.getRole() %>>
		</form>
	<%}else{
	 if (successMsg == "RegistrationSuccess") {
		 
	%>
	<h2>Registration Successfully done.</h2>

	<h3>
		UserName :<%=stuCred1%></h3>
	<h3>
		Password :<%=stuCred2%></h3>

	<h2>Please use these details for logging in.</h2>

	<% } else { %>
	<h2>Welcome to Student Registration.</h2>
	<h2>Please login/register to proceed</h2>
	<% } 
	}%>
</body>
</html>