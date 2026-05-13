/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Course;

import DBUtil.dbConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


/**
 *
 * @author admin
 */
public class CourseDAO {
    

    private Connection con;
    private PreparedStatement pst;
    private Statement st;
    private ResultSet rs;
    
    
    public boolean insertCourse(String id,String name,String Category,int duration,
            int batch,String mode,String level,String status,
            double fee,double discount,int installment,double finalAmount) throws SQLException{

        String sql = "insert into courses(course_id,name,category,duration,batch_size,class_mode,level,status,fee,discount,installment,final_amount)values(?,?,?,?,?,?,?,?,?,?,?,?)";
        
        con = dbConnect.connect();
        pst = con.prepareStatement(sql);
        pst.setString(1, id);
        pst.setString(2, name);
        pst.setString(3, Category);
        pst.setInt(4, duration);
        pst.setInt(5, batch);
        pst.setString(6, mode);
        pst.setString(7, level);
        pst.setString(8, status);
        pst.setDouble(9, fee);
        pst.setDouble(10, discount);
        pst.setInt(11, installment);
        pst.setDouble(12, finalAmount);
        
        
        return pst.executeUpdate()>0;
    }
    

    public ObservableList<CourseModel> getAllCourses() throws SQLException{
        
        ObservableList<CourseModel> list = FXCollections.observableArrayList();
        
        String sql = "Select * from courses";
        con = dbConnect.connect();
        st = con.createStatement();
        rs = st.executeQuery(sql);
        
        while(rs.next())
        {
            list.add(new CourseModel(
            rs.getInt("id"),
            rs.getString("course_id"),
            rs.getString("Category"),
            rs.getInt("duration"),
            rs.getDouble("fee"),
            rs.getString("status")));
        }
        return list;   
    }
    
    public ObservableList<String> getAllCourseIds() throws SQLException{
        
        ObservableList<String> list = FXCollections.observableArrayList();
        
        con = dbConnect.connect();
        st = con.createStatement();
        rs = st.executeQuery("Select course_id from courses where status='Active'");
        
        while(rs.next())
        {
            list.add(rs.getString("course_id"));
        }
        return list;   
    }
    
//    public boolean updateCourses(CourseModel c) throws SQLException{
//       
//        String sql = "update courses set name=?,category=?,duration=?,batch_size=?,class_mode=?,level=?,status=?,fee=?,discount=?,installment=?,final_amount=? where course_id=?";
//        con = dbConnect.connect();
//        pst = con.prepareStatement(sql);
//        
//        pst.setString(1, c.getCourseId());
//        pst.setString(2, c.getName());
//        pst.setString(3, c.getCategory());
//        pst.setInt(4, c.getDuration());
//        pst.setInt(5, c.getBatchSize());
//        pst.setString(6, c.getClassMode());
//        pst.setString(7, c.getLevel());
//        pst.setString(8, c.getStatus());
//        pst.setDouble(9, c.getFee());
//        pst.setDouble(10, c.getDiscount());
//        pst.setInt(11, c.getInstallment());
//        pst.setDouble(12, c.getFinalAmount());
//        
//        return pst.executeUpdate()>0;
//        
//    }
//    
//    public boolean deleteCourse(String courseId) throws SQLException {
//
//    String sql = "DELETE FROM courses WHERE course_id=?";
//
//        con = dbConnect.connect();
//        pst = con.prepareStatement(sql);
//
//        pst.setString(1, courseId);
//        return pst.executeUpdate() > 0;
//    }
    
    
    
}
