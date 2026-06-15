package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.User;
import util.DBConnection;

public class UserDAO {

    public User validateUser(String username, String password) {

        User user = null;

        try {
            System.out.println("Username entered: " + username);
            System.out.println("Password entered: " + password);

            Connection con = DBConnection.getConnection();

            if(con == null) {
                System.out.println("Database connection failed!");
                return null;
            }

            String sql =
                "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                System.out.println("User Found");

                user = new User();

                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setRole(rs.getString("role"));

            } else {

                System.out.println("User Not Found");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return user;
    }
}
