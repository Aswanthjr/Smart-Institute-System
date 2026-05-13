/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Reports;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import DBUtil.dbConnect;

/**
 *
 * @author admin
 */
public class RegisterDao {
    
    public ObservableList<Report> getReportData() {

    ObservableList<Report> list = FXCollections.observableArrayList();

    String sql = "SELECT s.student_id, s.name as student_name, c.name as course_name, s.phone, 'Active' as status "
               + "FROM students s "
               + "JOIN enrollments e ON s.student_id = e.student_id "
               + "JOIN courses c ON e.course_id = c.course_id";

    try (Connection con = dbConnect.connect();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            list.add(new Report(
                    rs.getString("student_id"),
                    rs.getString("student_name"),
                    rs.getString("course_name"),
                    rs.getString("phone"),
                    rs.getString("status")
            ));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
    
}
