package DAO;

import database.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO {

    public List<Object[]> getAllRecords() throws SQLException {

        List<Object[]> records = new ArrayList<>();

        String sql = """
                     SELECT
                         stud.student_id,
                         stud.lastname,
                         stud.firstname,
                         stud.college,
                         sub.subject_code,
                         sub.descriptive_title,
                         sub.midterm_grade,
                         sub.finalterm_grade,
                         sub.final_grade,
                         sub.remarks
                     FROM student_tbl AS stud
                     LEFT JOIN subject_tbl AS sub
                     ON stud.student_id = sub.student_id
                     """;

        try (Connection conn = DBConnection.getConnection(); PreparedStatement pst = conn.prepareStatement(sql); ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                records.add(new Object[]{
                    rs.getInt("student_id"),
                    rs.getString("lastname"),
                    rs.getString("firstname"),
                    rs.getString("college"),
                    rs.getString("subject_code"),
                    rs.getString("descriptive_title"),
                    rs.getDouble("midterm_grade"),
                    rs.getDouble("finalterm_grade"),
                    rs.getDouble("final_grade"),
                    rs.getString("remarks")
                });
            }
        }

        return records;
    }
}
