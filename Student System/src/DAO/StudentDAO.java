package DAO;


import model.Student;
import database.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // ADD STUDENT
    public boolean addStudent(Student s) throws SQLException {

        String sql = "INSERT INTO STUDENT_TBL "
                + "(student_id, lastname, firstname, middlename, address, contact_number, college) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, s.getStudentID());
            pst.setString(2, s.getLastName());
            pst.setString(3, s.getFirstName());
            pst.setString(4, s.getMiddleName());
            pst.setString(5, s.getAddress());
            pst.setString(6, s.getContactNumber());
            pst.setString(7, s.getCollege());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // DISPLAY STUDENTS
    public List<Student> getAllStudents() throws SQLException {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM STUDENT_TBL";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement pst = conn.prepareStatement(sql); ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Student s = new Student(
                        rs.getString("student_id"),
                        rs.getString("lastname"),
                        rs.getString("firstname"),
                        rs.getString("middlename"),
                        rs.getString("address"),
                        rs.getString("contact_number"),
                        rs.getString("college")
                );

                students.add(s);
            }
        }

        return students;
    }

    // UPDATE STUDENT
    public boolean updateStudent(Student s) throws SQLException {

        String sql = "UPDATE STUDENT_TBL SET "
                + "lastname = ?, "
                + "firstname = ?, "
                + "middlename = ?, "
                + "address = ?, "
                + "contact_number = ?, "
                + "college = ? "
                + "WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, s.getLastName());
            pst.setString(2, s.getFirstName());
            pst.setString(3, s.getMiddleName());
            pst.setString(4, s.getAddress());
            pst.setString(5, s.getContactNumber());
            pst.setString(6, s.getCollege());
            pst.setString(7, s.getStudentID());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE STUDENT
    public boolean deleteStudent(int student_id) throws SQLException {
        String sql = "DELETE FROM STUDENT_TBL WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, student_id);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
