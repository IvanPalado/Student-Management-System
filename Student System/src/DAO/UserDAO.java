package DAO;

import model.User;
import database.DBConnection;
import java.sql.*;

public class UserDAO {

    public boolean addUser(User u) throws SQLException {

        String sql = "INSERT INTO USER_TBL "
                + "(FIRST_NAME, LAST_NAME, PASSWORD, USER_NAME) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, u.getFirsName());
            pst.setString(2, u.getLastName());
            pst.setString(3, u.getPassword());
            pst.setString(4, u.getUserName());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

   
    public User loginUser(String username, String password) throws SQLException {

        String sql = "SELECT * FROM USER_TBL "
                + "WHERE USER_NAME = ? AND PASSWORD = ?";

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, username);
            pst.setString(2, password);

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {
                    return new User(
                            rs.getString("FIRST_NAME"),
                            rs.getString("LAST_NAME"),
                            rs.getString("PASSWORD"),
                            rs.getString("USER_NAME")
                    );
                }
            }
        }

        return null;
    }

}
