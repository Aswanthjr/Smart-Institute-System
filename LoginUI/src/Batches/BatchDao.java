/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Batches;
import DBUtil.dbConnect;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 *
 * @author admin
 */
public class BatchDao {
    
    public boolean insertBatch(String code, String course, LocalDate start,
            LocalDate end, String days, String time, String mode, int dur,
            String faculty, int max, String status) throws SQLException {

        String sql = "insert into batches(batch_code, course_id, start_date, end_date, class_days,class_time, class_mode, batch_duration, faculty, max_students, status)values (?,?,?,?,?,?,?,?,?,?,?)";

             Connection con = dbConnect.connect();
             PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, code);
            ps.setString(2, course);
            ps.setDate(3, Date.valueOf(start));
            ps.setDate(4, Date.valueOf(end));
            ps.setString(5, days);
            ps.setString(6, time);
            ps.setString(7, mode);
            ps.setInt(8, dur);
            ps.setString(9, faculty);
            ps.setInt(10, max);
            ps.setString(11, status);

            return ps.executeUpdate() > 0;
    }


    public ObservableList<BatchModel> getAllBatches() throws SQLException {

        ObservableList<BatchModel> list = FXCollections.observableArrayList();

        String sql = "Select * from batches";

             Connection con = dbConnect.connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                list.add(new BatchModel(
                        rs.getInt("id"),
                        rs.getString("batch_code"),
                        rs.getString("course_id"),
                        rs.getDate("start_date").toLocalDate(),
                        rs.getString("class_time"),
                        rs.getString("faculty"),
                        rs.getString("status")
                ));

            }

        return list;
    }
    
    public ObservableList<String> getAllBatchesids() throws SQLException {

        ObservableList<String> list = FXCollections.observableArrayList();

        String sql = "SELECT batch_code FROM batches where status='Active'";

             Connection con = dbConnect.connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                 list.add(rs.getString("batch_code"));
            }

        return list;
    }

    
}
