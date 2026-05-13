package Student;


import Batches.BatchDao;
import Course.CourseDAO;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Period;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class AddStudentController implements Initializable{

    @FXML
    private TextField txtId;

    @FXML
    private ComboBox<String> cmbGender;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtAge;

    @FXML
    private ComboBox<String> cmbQualification;

    @FXML
    private Button saveStudent;

    @FXML
    private Button clear;

    @FXML
    private Button btnCancel;

    @FXML
    private TextField txtPhone;

    @FXML
    private TextField txtWhatsapp;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextArea txtAddress;

    @FXML
    private TextField txtCollege;

    @FXML
    private TextField txtDept;

    @FXML
    private ComboBox<String> cmbCourse;

    @FXML
    private ComboBox<String> cmbBatch;

    @FXML
    private DatePicker dpJoin;

    @FXML
    private TextField txtYear;

    @FXML
    private DatePicker dpDob;


    StudentDao dao = new StudentDao();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        try {
            cmbGender.getItems().addAll("Male","Female","Other");
            cmbQualification.getItems().addAll("SSLC","HSC","Diploma","UG","PG");
            
            cmbCourse.setItems(new CourseDAO().getAllCourseIds());
            cmbBatch.setItems(new BatchDao().getAllBatchesids());
            
            dpDob.setOnAction(e -> calculateAge());
        } catch (SQLException ex) {
            Logger.getLogger(AddStudentController.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    private void calculateAge(){
        if(dpDob.getValue() == null) return;
        int age = Period.between(dpDob.getValue(), LocalDate.now()).getYears();
        txtAge.setText(String.valueOf(age));
    }

    @FXML
    private void saveStudent() throws SQLException{

        Student s = new Student(
            txtId.getText(),
            txtName.getText(),
            cmbGender.getValue(),
            dpDob.getValue(),
            Integer.parseInt(txtAge.getText()),
            txtPhone.getText(),
            txtWhatsapp.getText(),
            txtEmail.getText(),
            txtAddress.getText(),
            cmbQualification.getValue(),
            txtCollege.getText(),
            txtDept.getText(),
            Integer.parseInt(txtYear.getText()),
            cmbCourse.getValue(),
            cmbBatch.getValue(),
            dpJoin.getValue()
        );

        if(dao.insertStudent(s)){
            alert("Student Added Successfully");
            clear();
        }
    }

    @FXML
    private void clear(){
        txtId.clear();
        txtName.clear();
        txtAge.clear();
        txtPhone.clear();
        txtWhatsapp.clear();
        txtEmail.clear();
        txtCollege.clear();
        txtDept.clear();
        txtYear.clear();
        txtAddress.clear();
        cmbGender.setValue(null);
        cmbQualification.setValue(null);
        cmbCourse.setValue(null);
        cmbBatch.setValue(null);
        dpDob.setValue(null);
        dpJoin.setValue(null);
    }

    private void alert(String msg){
        new Alert(Alert.AlertType.INFORMATION,msg).show();
    }

    @FXML
    void btnCancelOnClicked(ActionEvent event) {

    }

    @FXML
    void btnClearOnClicked(ActionEvent event) {

    }

    @FXML
    void btnSaveStudentOnClicked(ActionEvent event) {

    }




}
