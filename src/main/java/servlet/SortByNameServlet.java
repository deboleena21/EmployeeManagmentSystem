package servlet;

import java.io.IOException;
import java.util.List;

import dao.EmployeeDAO;
import model.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/sortByName")
public class SortByNameServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        EmployeeDAO dao = new EmployeeDAO();

        List<Employee> employees =
                dao.getEmployeesSortedByName();

        request.setAttribute(
                "employees", employees);

        request.getRequestDispatcher(
                "/viewEmployees.jsp")
                .forward(request, response);
    }
}
