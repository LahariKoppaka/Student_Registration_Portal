<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome</title>
</head>
<body background="images/OIP.jpg">
<%@ include file ="Menu.jsp" %>
	<form action="RegistrationServlet" method="post">
		<h1 style="background-color: lightblue; text-align: center;">Registration
			Form</h1>


		<div align="left">
			<table
				style="padding: 10px; color:black ; font-size: 20px;" border="1">

				<tr>
					<td style="padding: 20px;"> <label for="fName">First Name:</label> </td>
					<td><input type="text" name="fName" id="fName" required="required"></td>
				</tr>
				<tr>
					<td style="padding: 20px;">Last Name:</td>
					<td><input type="text" name="lName" id="lName"></td>
				</tr>
				<tr>
					<td style="padding: 20px;">Gender:</td>
					<td><input type="radio" name=gender id="gender" value="Male">Male
						<input type="radio" name=gender id="gender" value="Female">Female
					</td>
				</tr>
			  <tr>
					<td style="padding: 20px;">DOB:</td>
					<td><input type="date" name="dob" id="dob"></td>
				</tr> 

				<tr>
					<td style="padding: 20px;">Qualification:</td>
					<td><select name="qualification" id="qualification">
							<option value="Select">Select</option>
							<option value="B.Tech" >B.Tech</option>
							<option value="M.Tech">M.Tech</option>
							<option value="BSc">BSc</option>
							<option value="MSc">MSc</option>
					</select> <select name="course" id="course">
							<option value="Select">Select</option>
							<option value="CS">Computer Science</option>
							<option value="IT">Information
								Technology</option>
					</select></td>
				</tr>
				<tr>
					<td style="padding: 20px;">Skills :</td>
					<td><input type="checkbox" name=skills value=java> Java 
						<input type="checkbox" name=skills value=c> C 
						<input type="checkbox" name=skills value=c++> C++ 
						<input type="checkbox" name=skills value=python> Python
					</td>
				</tr>
				<tr>
					<td style="padding: 20px;">Email Id:</td>
					<td><input type="email" name="email" id="email"></td>
				</tr>
				<tr>
					<td style="padding: 20px;">Contact No:</td>
					<td><input type="number" name="contactNo" id="contactNo"></td>
				</tr>
				
				<tr>
					<td style="padding: 20px;">Academy :</td>
					<td><input type="text" name="academy" id="academy" value="FITA" readonly="readonly"></td>
				</tr>

				<tr>
					<td colspan="2" align="center" style="padding: 20px;">
					<input type="submit" value="Register" ></td>
				</tr>
			</table>
		</div>
	</form>
</body>
</html>