<%@ page import="java.sql.*" %>
<%@ page import="util.DBConnection" %>

<%
int id = Integer.parseInt(request.getParameter("id"));

Connection con = DBConnection.getConnection();

PreparedStatement ps =
    con.prepareStatement(
    "SELECT * FROM employee WHERE id=?");

ps.setInt(1, id);

ResultSet rs = ps.executeQuery();

if(rs.next()){
%>

<html>
<body>

<h2>Edit Employee</h2>

<form action="updateEmployee" method="post">

<input type="hidden"
       name="id"
       value="<%=rs.getInt("id")%>">

Name:
<input type="text"
       name="name"
       value="<%=rs.getString("name")%>">

<br><br>

Email:
<input type="text"
       name="email"
       value="<%=rs.getString("email")%>">

<br><br>

Department:
<input type="text"
       name="department"
       value="<%=rs.getString("department")%>">

<br><br>

Salary:
<input type="text"
       name="salary"
       value="<%=rs.getDouble("salary")%>">

<br><br>

<input type="submit"
       value="Update Employee">

</form>

</body>
</html>

<%
}
%>

