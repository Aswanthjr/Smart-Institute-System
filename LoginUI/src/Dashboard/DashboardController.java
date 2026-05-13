/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Dashboard;

import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
//import java.time.Duration;
import java.util.ResourceBundle;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.scene.control.Control;
import javafx.util.Duration;

public class DashboardController implements Initializable {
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
    private Button btnExit;
    @FXML
    private Label lblTotalCourses;
    @FXML
    private Label lblActiveBatches;
    @FXML
    private Label lblEnrolledStudents;
    @FXML
    private Label lblPendingFees;
    @FXML
    private TableView<Batch> tblUpcomingBatches;
    @FXML
    private TableColumn<Batch, String> colBatchCode;
    @FXML
    private TableColumn<Batch, String> colCourseName;
    @FXML
    private TableColumn<Batch, String> colStartDate;
    @FXML
    private TableColumn<Batch, String> colFaculty;
    @FXML
    private LineChart<String, Number> studentChart;
    @FXML
    private BarChart<String, Number> courseChart;
   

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
    private void btnExitClicked(ActionEvent event) {
                System.exit(0);
    }
    
    
    private void loadTotalCourses(){

        try{

            Connection con = DBUtil.dbConnect.connect();

            PreparedStatement ps =
                    con.prepareStatement("SELECT COUNT(*) FROM courses");

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                lblTotalCourses.setText(rs.getString(1));
            }

        }catch(Exception e){
            e.printStackTrace();
        }

    }
    
    private void loadActiveBatches(){

        try{

            Connection con = DBUtil.dbConnect.connect();

            PreparedStatement ps =
                    con.prepareStatement("SELECT COUNT(*) FROM batches WHERE status='ACTIVE'");

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                lblActiveBatches.setText(rs.getString(1));
            }

        }catch(Exception e){
            e.printStackTrace();
        }

    }
    
    private void loadTotalStudents(){

        try{

            Connection con = DBUtil.dbConnect.connect();

            PreparedStatement ps =
                    con.prepareStatement("SELECT COUNT(*) FROM students");

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                lblEnrolledStudents.setText(rs.getString(1));
            }

        }catch(Exception e){
            e.printStackTrace();
        }

    }
    
    private void loadPendingFees(){

        try{

            Connection con = DBUtil.dbConnect.connect();
            
            String sql = "SELECT fee from courses";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                lblPendingFees.setText(rs.getString(1));
            }

        }catch(Exception e){
            e.printStackTrace();
        }

    }
    
    private void loadUpcomingBatches(){

        ObservableList<Batch> list = FXCollections.observableArrayList();

        try{

            Connection con = DBUtil.dbConnect.connect();

            PreparedStatement ps = con.prepareStatement(

                   "SELECT b.batch_code, c.name, b.start_date, b.faculty FROM batches b JOIN courses c ON b.course_id = c.course_id WHERE start_date >= CURDATE() - INTERVAL 30 DAY"

            );

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                list.add(new Batch(

                        rs.getString("batch_code"),
                        rs.getString("name"),
                        rs.getString("start_date"),
                        rs.getString("faculty")

                ));

            }

            tblUpcomingBatches.setItems(list);

        }catch(Exception e){
            e.printStackTrace();
        }

    }
    
    private void loadStudentChart(){

        XYChart.Series<String,Number> series = new XYChart.Series<>();

        try{

            Connection con = DBUtil.dbConnect.connect();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT DATE(join_date) AS day, COUNT(*) AS total FROM students GROUP BY DATE(join_date);"

            );

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                series.getData().add(
                        new XYChart.Data<>(rs.getString(1), rs.getInt(2))
                );

            }

            studentChart.getData().add(series);

        }catch(Exception e){
            e.printStackTrace();
        }

    }
    
    private void loadCourseChart(){

        XYChart.Series<String,Number> series = new XYChart.Series<>();

        try{

            Connection con = DBUtil.dbConnect.connect();

            PreparedStatement ps = con.prepareStatement(
                    
                    "select name, count(*) from courses group by name"

            );

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                series.getData().add(
                        new XYChart.Data<>(rs.getString(1), rs.getInt(2))
                );

            }

            courseChart.getData().add(series);

        }catch(Exception e){
            e.printStackTrace();
        }

    }
    
    private void checkUpcomingBatch(){

        try{

            Connection con = DBUtil.dbConnect.connect();

            PreparedStatement ps = con.prepareStatement(

                    "SELECT batch_code FROM batches WHERE start_date = CURDATE()+1"

            );

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Upcoming Batch");
                alert.setHeaderText(null);
                alert.setContentText("Batch "+rs.getString(1)+" starts tomorrow!");

                alert.show();

            }

        }catch(Exception e){
            e.printStackTrace();
        }

    }
    
    private void startAutoRefresh(){

        Timeline timeline = new Timeline(

                new KeyFrame(Duration.seconds(10), e -> {

                    loadTotalCourses();
                    loadActiveBatches();
                    loadTotalStudents();
                    loadPendingFees();
                    loadUpcomingBatches();

                })

        );

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

    }
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        colBatchCode.setCellValueFactory(new PropertyValueFactory<>("batchCode"));
        colCourseName.setCellValueFactory(new PropertyValueFactory<>("courseName"));
        colStartDate.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        colFaculty.setCellValueFactory(new PropertyValueFactory<>("faculty"));

        loadTotalCourses();
        loadActiveBatches();
        loadTotalStudents();
        loadPendingFees();
        loadUpcomingBatches();

        loadStudentChart();
        loadCourseChart();

        checkUpcomingBatch();

        startAutoRefresh();
        
        
    }    


    
}
