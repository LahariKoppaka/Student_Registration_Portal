<%@page import="java.util.ArrayList"%>
<%@page import="com.model.Student"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Details</title>
</head>
<body bgcolor="pink">
<%@ include file ="Menu.jsp" %>
<%ArrayList<Student> studentlist = (ArrayList<Student>)session.getAttribute("studentlist");
if(studentlist!=null){ %>

	<table bgcolor="black" border="1" >
		<tr bgcolor="lightblue">
			<th>Roll No</th>
			<th>FirstName</th>
			<th>LastName</th>
			<th>Gender</th>
			<th>Email</th>
			<th>Contact No</th>
			<th>DOB</th>
			<th>Academy</th>
			<th>Qualification</th>
			<th>Skills</th>
			<th>Update</th>
		</tr>
	
<% for(Student stud : studentlist){ %>
<form action = "UpdateStudentServlet" method="post">
		<tr bgcolor="yellow">
			<td><input type=text name=rollno readonly="readonly" value=<%=stud.getRollno()%>></td>
			<td><input type=text name=fName value=<%=stud.getFirstName()%>></td>
			<td><input type=text name=lName value=<%=stud.getLastName()%>></td>
			<td><input type=text name=gender value=<%=stud.getGender()%>></td>
			<td><input type=text name=email value=<%=stud.getEmail()%>></td>
			<td><input type=text name=contactNo value=<%=stud.getContactNo()%>></td>
			<td><input type=text name=dob value=<%= stud.getDob()%>></td>
			<td><input type=text name=academy value=<%=stud.getAcademy()%>></td>
			<td><input type=text name=qualification value=<%=stud.getQualification()%>></td>
			<td><input type=text name=skills value=<%=stud.getSkills()%>></td>
			<!--  <td><input type=radio name=updaterecord value=stud.getRollno()</td> -->
			<td ><input type=submit value=update></td>
		</tr>
</form>		
<% } %><!--  <tr>
			<td colspan="11" align="center" ><input type =submit value=update></td>
	</tr>-->
</table><br>
<br>
<!-- <center><input type =submit value=update></center> -->
<% } else{  %>
<h3>Student details not available</h3>
<%} %>

</body>
</html>