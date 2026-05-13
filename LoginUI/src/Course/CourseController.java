/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Course;

import DBUtil.dbConnect;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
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

public class CourseController implements Initializable {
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
    private Button btnAddCourse;
    @FXML
    private TableView<CourseModel> table;
    @FXML
    private TableColumn<CourseModel, Integer> colID;
    @FXML
    private TableColumn<CourseModel, String> colName;
    @FXML
    private TableColumn<CourseModel, Integer> colDuration;
    @FXML
    private TableColumn<CourseModel, Double> colFee;
    @FXML
    private TableColumn<CourseModel, String> colStatus;
    
   
    CourseDAO dao = new CourseDAO();
    @FXML
    private Button btnUpdate;
    @FXML
    private Button btnDelete;
    
    private Connection con;
    private PreparedStatement pst;
    private Statement st;
    private ResultSet rs;
    
    
    public void loadData() throws SQLException
    {
      table.setItems(dao.getAllCourses());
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
    private void btnAddCourseClicked(ActionEvent event) throws IOException, SQLException {
               Stage stage = new Stage();
               Parent root = FXMLLoader.load(getClass().getResource("AddCourse.fxml"));
               Scene scene = new Scene(root);
               stage.setScene(scene);
               stage.setTitle("Add Course");
               stage.showAndWait();
               loadData();
    }
    
    @FXML
    private void fntBackClicked(MouseEvent event) throws IOException {
               Stage stage = new Stage();
               Parent root = FXMLLoader.load(getClass().getResource("Course.fxml"));
               Scene scene = new Scene(root);
               stage.setScene(scene);
               stage.show();
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colID.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colDuration.setCellValueFactory(new PropertyValueFactory<>("duration"));
        colFee.setCellValueFactory(new PropertyValueFactory<>("fee"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        try {
            loadData();
        } catch (SQLException ex) {
            Logger.getLogger(CourseController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }    

    @FXML
    private void tableOnClicked(MouseEvent event) {

    CourseModel c = table.getSelectionModel().getSelectedItem();
    if(c == null) return;


    colID.setText(c.getCourseId());
    colName.setText(c.getName());
//    Integer.parseInt(colDuration.getText(c.getDuration()));
    colFee.setText(String.valueOf(c.getFee()));
    colStatus.setText(c.getStatus());

    }

    @FXML
    private void btnUpdateOnClicked(ActionEvent event) throws SQLException {
        
      
}

    @FXML
    private void btnDeleteOnClicked(ActionEvent event) {
    }
    
}
