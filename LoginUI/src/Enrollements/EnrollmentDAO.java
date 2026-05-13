/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Enrollements;
import DBUtil.dbConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author admin
 */
class EnrollmentDAO {
    
    
       public boolean insertEnrollment(String studentId, String courseId,
                                    double fee, String payment){

//        String sql = "INSERT INTO enrollments(student_id,course_id,fee,payment_mode,enroll_date) VALUES(?,?,?,?,NOW())";
//
//        try(Connection con = dbConnect.connect();
//            PreparedStatement ps = con.prepareStatement(sql)){
//
//            ps.setString(1, studentId);
//            ps.setString(2, courseId);
//            ps.setDouble(3, fee);
//            ps.setString(4, payment);
//
//            return ps.executeUpdate()>0;
//        }catch(Exception e){
//            e.printStackTrace();
//        }
//        return false;
           try {

//        String studentId = cmbStudent.getValue();
//        String batchCode = cmbBatch.getValue();
//        double fee = Double.parseDouble(lblFee.getText());

        Connection con = dbConnect.connect();

        String sql = "INSERT INTO enrollments (student_id,course_id,paid_amount,balance) VALUES (?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, studentId);
        ps.setString(2, courseId);
        ps.setDouble(3, 0);      // paid amount
        ps.setDouble(4, fee);    // remaining balance

        ps.executeUpdate();

        System.out.println("Student Enrolled");

    } catch (Exception e) {
        e.printStackTrace();
    }
           return false;
    }
       
       public boolean updatePayment(int enrollmentId, double amount) {

    try {

        Connection con = dbConnect.connect();

        String sql = "UPDATE enrollments SET paid_amount = paid_amount + ?, balance = balance - ? WHERE enrollment_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setDouble(1, amount);
        ps.setDouble(2, amount);
        ps.setInt(3, enrollmentId);

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
    }

    return false;
}

    public double loadCourseFee(String courseId){
        
        double fee = 0;

        String sql = "SELECT fee FROM courses WHERE course_id=?";
        try(Connection con = dbConnect.connect();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setString(1, courseId);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next())
            {
                fee = rs.getDouble("fee");
            }

        }catch(Exception e){
            e.printStackTrace();
        }
        return fee;
    }
    
}
