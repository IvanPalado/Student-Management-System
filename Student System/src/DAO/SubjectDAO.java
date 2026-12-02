package DAO;


import database.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SubjectDAO {

    public boolean addSubject(
            String studentID,
            String subjectCode,
            String title,
            double midterm,
            double finalTerm,
            double finalGrade,
            String remarks) throws SQLException {

        String sql = "INSERT INTO SUBJECT_TBL "
                + "(student_id, subject_code, descriptive_title, "
                + "midterm_grade, finalterm_grade, final_grade, remarks) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, studentID);
            pst.setString(2, subjectCode);
            pst.setString(3, title);
            pst.setDouble(4, midterm);
            pst.setDouble(5, finalTerm);
            pst.setDouble(6, finalGrade);
            pst.setString(7, remarks);

            return pst.executeUpdate() > 0;
        }
    }

    public List<Object[]> getAllSubjects() throws SQLException {

        List<Object[]> subjects = new ArrayList<>();

        String sql = "SELECT * FROM SUBJECT_TBL ORDER BY student_id";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement pst = conn.prepareStatement(sql); ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                subjects.add(new Object[]{
                    rs.getString("student_id"),
                    rs.getString("subject_code"),
                    rs.getString("descriptive_title"),
                    rs.getDouble("midterm_grade"),
                    rs.getDouble("finalterm_grade"),
                    rs.getDouble("final_grade"),
                    rs.getString("remarks")
                });
            }
        }

        return subjects;
    }

    public boolean updateSubject(
            String studentID,
            String OldsubjectCode,
            String NewsubjectCode,
            String title,
            double midterm,
            double finalTerm,
            double finalGrade,
            String remarks) throws SQLException {

        String sql = "UPDATE SUBJECT_TBL SET "
                + "subject_code = ?, descriptive_title=?, midterm_grade=?, "
                + "finalterm_grade=?, final_grade=?, remarks=? "
                + "WHERE student_id=? AND subject_code=?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, NewsubjectCode);
            pst.setString(2, title);
            pst.setDouble(3, midterm);
            pst.setDouble(4, finalTerm);
            pst.setDouble(5, finalGrade);
            pst.setString(6, remarks);
            pst.setString(7, studentID);
            pst.setString(8, OldsubjectCode);

            return pst.executeUpdate() > 0;
        }
    }

    public boolean deleteSubject(String studentID, String subjectCode) throws SQLException {

        String sql = "DELETE FROM SUBJECT_TBL "
                + "WHERE student_id=? AND subject_code=?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, studentID);
            pst.setString(2, subjectCode);

            return pst.executeUpdate() > 0;
        }
    }
}
