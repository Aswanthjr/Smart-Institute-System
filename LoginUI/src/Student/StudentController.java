/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Student;

import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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


public class StudentController implements Initializable {
    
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
    private Button btnAddStudent;
    @FXML
    private TableView<Student> tblStudents;
    @FXML
    private TableColumn<Student, String> colId;
    @FXML
    private TableColumn<Student, String> colName;
    @FXML
    private TableColumn<Student, String> colMobile;
    @FXML
    private TableColumn<Student, String> colCourse;
    @FXML
    private TableColumn<Student, String> colBatch;
    @FXML
    private TableColumn<Student, LocalDate> colJoin;
    
    
    private ObservableList<Student> studentList = FXCollections.observableArrayList();
    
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
        
        colId.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colMobile.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colCourse.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        colBatch.setCellValueFactory(new PropertyValueFactory<>("batchCode"));
        colJoin.setCellValueFactory(new PropertyValueFactory<>("joinDate"));

        try {
            loadTable();
        } catch (SQLException ex) {
            Logger.getLogger(StudentController.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }    
    
    StudentDao dao = new StudentDao();
    
    private void loadTable() throws SQLException{

    studentList.clear();
    studentList.addAll(dao.getAllStudents());
    tblStudents.setItems(studentList);
}
    
    @FXML
    private void btnAddStudentClicked(ActionEvent event) throws IOException {
               Stage stage = new Stage();
               Parent root = FXMLLoader.load(getClass().getResource("AddStudent.fxml"));
               Scene scene = new Scene(root);
               stage.setScene(scene);
               stage.show();
    }
    
}
