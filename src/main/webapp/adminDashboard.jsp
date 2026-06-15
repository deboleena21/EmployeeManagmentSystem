<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
if(session.getAttribute("username") == null){
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>
</head>
<body>

<h1>Welcome Admin</h1>

<h2>Logged in as: <%= session.getAttribute("username") %></h2>

<h3>Employee Management System</h3>

<p>Login Successful!</p>

<a href="logout">Logout</a>

</body>
</html>

