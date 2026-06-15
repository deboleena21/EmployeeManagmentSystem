package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import util.DBConnection;

@WebServlet("/updateEmployee")
public class UpdateEmployeeServlet
extends HttpServlet {

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int id =
                Integer.parseInt(
                request.getParameter("id"));

            String name =
                request.getParameter("name");

            String email =
                request.getParameter("email");

            String department =
                request.getParameter("department");

            double salary =
                Double.parseDouble(
                request.getParameter("salary"));

            Connection con =
                DBConnection.getConnection();

            String sql =
            "UPDATE employee SET name=?, email=?, department=?, salary=? WHERE id=?";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, department);
            ps.setDouble(4, salary);
            ps.setInt(5, id);

            ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("viewEmployees");
    }
}
