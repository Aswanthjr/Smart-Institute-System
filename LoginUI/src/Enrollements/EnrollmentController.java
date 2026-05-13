/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Enrollements;
import Course.CourseDAO;
import Batches.BatchDao;
import Student.StudentDao;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;



public class EnrollmentController implements Initializable {

    @FXML
    private Button btnDashboard;
    @FXML
    private Button btnCourses;
    @FXML
    private Button btnBatches;
    @FXML
    private Button btnStudents;
    @FXML
    private Button btnEnrollments;
    @FXML
    private Button btnReports;
    @FXML
    private FontAwesomeIcon fntBack;
    @FXML
    private ComboBox<String> cmbStudent;
    @FXML
    private Button enrollStudent;
    @FXML
    private ComboBox<String> cmbBatch;
    @FXML
    private Label lblFee;
    @FXML
    private ComboBox<String> cmbPayment;
    
    
    EnrollmentDAO dao = new EnrollmentDAO();
    
    
    
    @FXML
    private void btnDashboardClicked(ActionEvent event) throws IOException {
               Stage stage = new Stage();
               Parent root = FXMLLoader.load(getClass().getResource("/Dashboard/Dashboard.fxml"));
               Scene scene = new Scene(root);
               stage.setScene(scene);
               stage.show();
    }
    
    @FXML
    private void btnCourseClicked(ActionEvent event) throws IOException {
               Stage stage = new Stage();
               Parent root = FXMLLoader.load(getClass().getResource("/Course/Course.fxml"));
               Scene scene = new Scene(root);
               stage.setScene(scene);
               stage.show();
    }
    
    @FXML
    private void btnBatchesClicked(ActionEvent event) throws IOException {
               Stage stage = new Stage();
               Parent root = FXMLLoader.load(getClass().getResource("/Batches/Batches.fxml"));
               Scene scene = new Scene(root);
               stage.setScene(scene);
               stage.show();
    }
    
    @FXML
    private void btnStudentsClicked(ActionEvent event) throws IOException {
               Stage stage = new Stage();
               Parent root = FXMLLoader.load(getClass().getResource("/Student/Student.fxml"));
               Scene scene = new Scene(root);
               stage.setScene(scene);
               stage.show();
    }
    
    @FXML
    private void btnEnrollmentsClicked(ActionEvent event) throws IOException {
               Stage stage = new Stage();
               Parent root = FXMLLoader.load(getClass().getResource("/Enrollements/Enrollment.fxml"));
               Scene scene = new Scene(root);
               stage.setScene(scene);
               stage.show();
    }
    
    @FXML
    private void btnReportsClicked(ActionEvent event) throws IOException {
               Stage stage = new Stage();
               Parent root = FXMLLoader.load(getClass().getResource("/Reports/Reports.fxml"));
               Scene scene = new Scene(root);
               stage.setScene(scene);
               stage.show();
    }
    
    @FXML
    private void fntBackClicked(MouseEvent event) {
               System.exit(0);
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            cmbPayment.getItems().addAll("Cash","UPI","Card","Net Banking");
            
            loadStudents();
            loadBatches();
            
            cmbBatch.getSelectionModel().selectedItemProperty().addListener(
            (obs, oldVal, newVal) -> {
            if (newVal != null) {
                double fee = dao.loadCourseFee(newVal);
                lblFee.setText(String.valueOf(fee));
//                loadCourseFee(newVal);
            }
        }
    );
            
//            cmbBatch.setOnAction(e -> loadFee());
        } catch (SQLException ex) {
            Logger.getLogger(EnrollmentController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }    
    
     private void loadStudents() throws SQLException{
        cmbStudent.setItems(new StudentDao().getAllStudentids());
    }

    private void loadBatches() throws SQLException{
//        cmbBatch.setItems(new BatchDao().getAllBatchesids());
        cmbBatch.setItems(new CourseDAO().getAllCourseIds());
    }

//    private void loadFee(){
//        if(cmbBatch.getValue()!=null){
//            lblFee.setText(String.valueOf(
//                dao.getBatchFee(cmbBatch.getValue())
//            ));
//        }



    
      private void loadCourseFee(String courseId) {
        try {
        double fee = dao.loadCourseFee(courseId);
        lblFee.setText(String.valueOf(fee));
    } catch (Exception e) {
        e.printStackTrace();
    }
}


    @FXML
    private void enrollStudent(ActionEvent event) { 
        if(cmbStudent.getValue()==null || cmbBatch.getValue()==null || cmbPayment.getValue()==null){
            alert("Fill all fields");
            return;
        }
        
        boolean ok = dao.insertEnrollment(
                cmbStudent.getValue(),
                cmbBatch.getValue(),
                Double.parseDouble(lblFee.getText()),
                cmbPayment.getValue()
        );

        if(ok){
            alert("Enrollment Successful");
        }
        
    }

    private void alert(String msg){
        new Alert(Alert.AlertType.INFORMATION,msg).show();
    }
    
    EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

//        enrollmentDAO.updatePayment(1, 20000);
    
    }
