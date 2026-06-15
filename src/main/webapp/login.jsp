<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Login</title>
</head>
<body>

<h2>Employee Login</h2>

<form action="login" method="post">

Username:
<input type="text" name="username" required>
<br><br>

Password:
<input type="password" name="password" required>
<br><br>

<input type="submit" value="Login">

</form>

<%
if(request.getParameter("error") != null){
%>
<p style="color:red;">
Invalid Username or Password
</p>
<%
}
%>

</body>
</html>
