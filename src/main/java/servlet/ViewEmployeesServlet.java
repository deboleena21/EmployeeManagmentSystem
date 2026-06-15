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

@WebServlet("/viewEmployees")
public class ViewEmployeesServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        EmployeeDAO dao = new EmployeeDAO();

        List<Employee> employees = dao.getAllEmployees();

        System.out.println("Employees Found: " + employees.size());

        request.setAttribute("employees", employees);

        request.getRequestDispatcher("viewEmployees.jsp")
               .forward(request, response);
    }
}
