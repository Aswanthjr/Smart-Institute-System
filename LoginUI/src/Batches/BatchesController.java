    /*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Batches;

import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;


public class BatchesController implements Initializable {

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
    private Button btnAddBatch;
    @FXML
    private TableView<BatchModel> table;
    @FXML
    private TableColumn<BatchModel, String> colBatch;
    @FXML
    private TableColumn<BatchModel, String> colCourse;
    @FXML
    private TableColumn<BatchModel,LocalDate> colStart;
    @FXML
    private TableColumn<BatchModel, String> colTime;
    @FXML
    private TableColumn<BatchModel, String> colFaculty;
    @FXML
    private TableColumn<BatchModel, String> colStatus;
    
    BatchDao dao = new BatchDao();
    
    public void loadTable() throws SQLException 
    {
       table.setItems(dao.getAllBatches());
    }   
    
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
    
    @FXML
    private void btnAddBatchClicked(ActionEvent event) throws IOException {
               Stage stage = new Stage();
               Parent root = FXMLLoader.load(getClass().getResource("AddBatches.fxml"));
               Scene scene = new Scene(root);
               stage.setScene(scene);
               stage.show();
    }
   
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        try {
            colBatch.setCellValueFactory(new PropertyValueFactory<>("batchCode"));
            colCourse.setCellValueFactory(new PropertyValueFactory<>("courseId"));
            colStart.setCellValueFactory(new PropertyValueFactory<>("startDate"));
            colTime.setCellValueFactory(new PropertyValueFactory<>("classTime"));
            colFaculty.setCellValueFactory(new PropertyValueFactory<>("faculty"));
            colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
            
            
            loadTable();
        } catch (SQLException ex) {
            Logger.getLogger(BatchesController.class.getName()).log(Level.SEVERE, null, ex);
        }

}

     
    
}
