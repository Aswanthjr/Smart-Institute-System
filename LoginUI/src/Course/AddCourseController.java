
package Course;

import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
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
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;


public class AddCourseController implements Initializable {
    @FXML
    private TextField txtId;
    @FXML
    private ComboBox<String> cmbCategory;
    @FXML
    private TextField txtName;
    @FXML
    private ComboBox<Integer> cmbDuration;
    @FXML
    private ComboBox<String> cmbLevel;
    @FXML
    private TextField txtFee;
    @FXML
    private ComboBox<Double> cmbDiscount;
    @FXML
    private Label lblFinal;
    @FXML
    private ComboBox<Integer> cmbInstallment;
    @FXML
    private ComboBox<Integer> cmbBatch;
    @FXML
    private ComboBox<String> cmbMode;
    @FXML
    private ComboBox<String> cmbStatus;
    @FXML
    private Button btnSave;
    @FXML
    private Button btnClear;
    @FXML
    private Button btnCancel;
    
    CourseDAO dao = new CourseDAO();
    @FXML
    private FontAwesomeIcon fntBack;
    
    public void comboFilling()
    {
       cmbCategory.getItems().addAll("Java FullStack","UI/UX","Business Analyst","System Analyst");
       cmbMode.getItems().addAll("Online","Offline","Hybrid");
       cmbLevel.getItems().addAll("Begginer","Intermediate","Advanced");
       cmbStatus.getItems().addAll("Active","Inactive");
       cmbDuration.getItems().addAll(1,2,4);
       cmbBatch.getItems().addAll(10,15,20,25,30);
       cmbInstallment.getItems().addAll(1,2,3,4);
       cmbDiscount.getItems().addAll(0.0,5.0,10.0,15.0,20.0);
       cmbDiscount.setOnAction(e -> calculateFinal());
       txtFee.textProperty().addListener((o,a,b)-> calculateFinal());
       
    }
    
    void calculateFinal()
    {
        if(txtFee.getText().isEmpty() || cmbDiscount.getValue()==null)
        {
            return;
        }
        double fee = Double.parseDouble(txtFee.getText().trim());
        double dis = cmbDiscount.getValue();
        lblFinal.setText("$" +(fee-(fee*dis/100)));
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        comboFilling();

    }    

    @FXML
    private void btnSaveOnClicked(ActionEvent event) throws SQLException {
        
        if(dao.insertCourse(
                txtId.getText(),
                txtName.getText(),
                cmbCategory.getValue(),
                cmbDuration.getValue(),
                cmbBatch.getValue(),
                cmbMode.getValue(),
                cmbLevel.getValue(), 
                cmbStatus.getValue(),
                Double.parseDouble(txtFee.getText()),
                cmbDiscount.getValue(),
                cmbInstallment.getValue(),
                Double.parseDouble(lblFinal.getText().replace("$","").trim())))
                {
                    
                    alert("Inserted Successfully");
                
                }
    }

    @FXML
    private void btnClearClicked(ActionEvent event) {
        txtId.clear();
        txtName.clear();
        txtFee.clear();
        lblFinal.setText("");
    }
    
    void alert(String msg)
    {
        new Alert(Alert.AlertType.INFORMATION,msg).show();
    }

    @FXML
    private void btnCancelClicked(ActionEvent event) {
    }

    @FXML
    private void fntBackClicked(MouseEvent event) throws IOException {
               Stage stage = new Stage();
               Parent root = FXMLLoader.load(getClass().getResource("Course.fxml"));
               Scene scene = new Scene(root);
               stage.setScene(scene);
               stage.show();
    }
    
}
