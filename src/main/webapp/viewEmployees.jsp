<%@ page import="java.util.List" %>
<%@ page import="model.Employee" %>

<html>
<head>
<title>View Employees</title>
</head>
<body>

<h2>Employee List</h2>

<a href="sortByName">Sort By Name</a>

<br><br>

<table border="1">
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Email</th>
    <th>Department</th>
    <th>Salary</th>
    <th>Action</th>
</tr>

<%
List<Employee> employees =
    (List<Employee>) request.getAttribute("employees");

if(employees != null && !employees.isEmpty()) {

    for(Employee e : employees) {
%>

<tr>
    <td><%= e.getId() %></td>
    <td><%= e.getName() %></td>
    <td><%= e.getEmail() %></td>
    <td><%= e.getDepartment() %></td>
    <td><%= e.getSalary() %></td>
   <td>
    <a href="editEmployee.jsp?id=<%= e.getId() %>">Edit</a>
    |
    <a href="deleteEmployee?id=<%= e.getId() %>">Delete</a>
	</td>
</tr>

<%
    }

} else {
%>

<tr>
    <td colspan="5">No Employees Found</td>
</tr>

<%
}
%>

</table>

</body>
</html>

