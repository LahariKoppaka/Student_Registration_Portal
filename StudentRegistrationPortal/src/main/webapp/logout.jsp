<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Logout</title>
</head>
<body>
	<%@ include file ="Menu.jsp" %><br>
	<%
		session.invalidate();
		response.sendRedirect("index.jsp");
	%>
</body>
</html>