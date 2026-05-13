/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Student;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import DBUtil.dbConnect;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 *
 * @author admin
 */
public class StudentDao {
    
     public boolean insertStudent(Student s) throws SQLException {

        String sql = "INSERT INTO students(student_id,name,gender,dob,age,phone,whatsapp,email,address,qualification,college,department,passing_year,course_id,batch_code,join_date)VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

            Connection con = dbConnect.connect();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, s.getStudentId());
            ps.setString(2, s.getName());
            ps.setString(3, s.getGender());
            ps.setDate(4, Date.valueOf(s.getDob()));
            ps.setInt(5, s.getAge());
            ps.setString(6, s.getPhone());
            ps.setString(7, s.getWhatsapp());
            ps.setString(8, s.getEmail());
            ps.setString(9, s.getAddress());
            ps.setString(10, s.getQualification());
            ps.setString(11, s.getCollege());
            ps.setString(12, s.getDepartment());
            ps.setInt(13, s.getPassingYear());
            ps.setString(14, s.getCourseId());
            ps.setString(15, s.getBatchCode());
            ps.setDate(16, Date.valueOf(s.getJoinDate()));

            return ps.executeUpdate() > 0;

    }
     
    public List<Student> getAllStudents() throws SQLException{

    List<Student> list = new ArrayList<>();

    String sql = "SELECT * FROM students";

        Connection con = dbConnect.connect();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while(rs.next()){

            list.add(new Student(
                    rs.getString("student_id"),
                    rs.getString("name"),
                    rs.getString("gender"),
                    rs.getDate("dob").toLocalDate(),
                    rs.getInt("age"),
                    rs.getString("phone"),
                    rs.getString("whatsapp"),
                    rs.getString("email"),
                    rs.getString("address"),
                    rs.getString("qualification"),
                    rs.getString("college"),
                    rs.getString("department"),
                    rs.getInt("passing_year"),
                    rs.getString("course_id"),
                    rs.getString("batch_code"),
                    rs.getDate("join_date").toLocalDate()
            ));
        }
    return list;
}
    
     public ObservableList<String> getAllStudentids() throws SQLException {

        ObservableList<String> list = FXCollections.observableArrayList();

        String sql = "SELECT student_id from students";

             Connection con = dbConnect.connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                 list.add(rs.getString("student_id"));
            }

        return list;
    }
            
     
}
