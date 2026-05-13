/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Batches;

import Course.CourseDAO;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;


public class AddBatchesController implements Initializable {
    @FXML
    private ComboBox<String> cmbCourse;
    @FXML
    private ComboBox<String> cmbDays;
    @FXML
    private Button btnSave;
    @FXML
    private TextField txtBatchCode;
    @FXML
    private DatePicker dpStart;
    @FXML
    private DatePicker dpEnd;
    @FXML
    private ComboBox<String> cmbTime;
    @FXML
    private ComboBox<String> cmbMode;
    
    @FXML
    private ComboBox<Integer> cmbDuration;
    
    @FXML
    private ComboBox<String> cmbFaculty;
    
    @FXML
    private TextField txtMax;
    
    @FXML
    private ComboBox<String> cmbStatus;
    @FXML
    private Button btnClear;
    @FXML
    private Button btnCancel;
    
    

    BatchDao dao = new BatchDao();
    
    public void comboFilling() throws SQLException{
        
        cmbCourse.setItems(new CourseDAO().getAllCourseIds());
        
        cmbDays.getItems().addAll("Weekdays","Weekend","Daily");

        cmbTime.getItems().addAll(
                "07:00 - 08:30",
                "09:00 - 10:30",
                "11:00 - 12:30",
                "02:00 - 03:30",
                "04:00 - 05:30",
                "06:00 - 07:30"
        );

        cmbMode.getItems().addAll("Online","Offline","Hybrid");
        
        cmbStatus.getItems().addAll("Active","Inactive");

        cmbDuration.getItems().addAll(1,2,3,4,6,12);

        cmbStatus.setValue("Active");
        
        cmbFaculty.getItems().addAll("Aswanth","Vasanth","Varshini");
        
        cmbDuration.setOnAction(e -> calculateEndDate());
        
        dpStart.setOnAction(e -> calculateEndDate());
        
    }
    
    private void calculateEndDate() {
        if(dpStart.getValue()==null || cmbDuration.getValue() == null){
            return;
        }
        dpEnd.setValue(dpStart.getValue().plusMonths(cmbDuration.getValue()));
    }



    @FXML
    private void btnSaveOnClicked(ActionEvent event) throws SQLException {
            boolean ok = dao.insertBatch(
            txtBatchCode.getText(),
            cmbCourse.getValue(),
            dpStart.getValue(),
            dpEnd.getValue(),
            cmbDays.getValue(),
            cmbTime.getValue(),
            cmbMode.getValue(),
            cmbDuration.getValue(),
            cmbFaculty.getValue(),
            Integer.parseInt(txtMax.getText()),
            cmbStatus.getValue());
            
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Batch Added Successfully");
            alert.showAndWait();
            
    }

    @FXML
    private void btnClearOnClicked(ActionEvent event) {
        
        txtBatchCode.clear();
        txtMax.clear();
        cmbCourse.setValue(null);
        cmbDays.setValue(null);
        cmbTime.setValue(null);
        cmbMode.setValue(null);
        cmbDuration.setValue(null);
        cmbFaculty.setValue(null);
        cmbStatus.setValue(null);
        dpStart.setValue(null);
        dpEnd.setValue(null);
        
    }

    @FXML
    private void btnCancelOnClicked(ActionEvent event) {
    }
  
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            comboFilling();
        } catch (SQLException ex) {
            Logger.getLogger(AddBatchesController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
   
    
}
