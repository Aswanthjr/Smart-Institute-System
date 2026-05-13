/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Reports;

import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;


public class ReportsController implements Initializable {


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
    private TableView<Report> table;
    @FXML
    private TableColumn<Report, String> colStudentId;
    @FXML
    private TableColumn<Report, String> colStudentName;
    @FXML
    private TableColumn<Report, String> colCourse;
    @FXML
    private TableColumn<Report, String> colNumber;
    @FXML
    private TableColumn<Report, String> colStatus;
    @FXML
    private Button btnGenerateReport;
    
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
        
    colStudentId.setCellValueFactory(new PropertyValueFactory<>("studentId"));
    colStudentName.setCellValueFactory(new PropertyValueFactory<>("studentName"));
    colCourse.setCellValueFactory(new PropertyValueFactory<>("course"));
    colNumber.setCellValueFactory(new PropertyValueFactory<>("number"));
    colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        
    }    
    
    RegisterDao dao = new RegisterDao();

    @FXML
    private void btnGenerateReportOnClicked(ActionEvent event) {
        
         table.setItems(dao.getReportData());
        
    }
    
    
    
}
