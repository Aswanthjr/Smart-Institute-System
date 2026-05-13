/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Register;

import DBUtil.dbConnect;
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
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javax.swing.JOptionPane;
import loginui.LoginController;

/**
 * FXML Controller class
 *
 * @author admin
 */
public class RegisterController implements Initializable {
    @FXML
    private Label lblRegister;
    @FXML
    private TextField txtUser;
    @FXML
    private PasswordField txtPass;
    @FXML
    private Button btnRegister;
    @FXML
    private TextField txtEmail;

    private Connection con;
    private Statement st;
    private PreparedStatement pst;
    private ResultSet rs;
    
    
    @FXML
    private void btnRegisterClicked(ActionEvent event) throws SQLException {
        
       String user = txtUser.getText();
       String pass = txtPass.getText();
       String email = txtEmail.getText();

       if(email.isEmpty() || email == null || email.trim().isEmpty())
       {
           JOptionPane.showMessageDialog(null, "Enter Your Email");
           txtEmail.requestFocus();
       }
        if(!email.endsWith("@gmail.com"))
        {
           Alert alert = new Alert(Alert.AlertType.ERROR);
           alert.setContentText("@gmail.com Must be included");
           alert.showAndWait();
           txtEmail.requestFocus();
           return;
        }
        
       if(user.isEmpty() || user == null || user.trim().isEmpty())
       {
           JOptionPane.showMessageDialog(null, "Enter Your Username");
           txtUser.requestFocus();
           return;
       }
       
       if(pass.isEmpty() || pass == null || pass.trim().isEmpty())
       {
           JOptionPane.showMessageDialog(null, "Enter Your Password");
           txtPass.requestFocus();
           return;
       }
       if(pass.length() < 5 || pass.length() > 20){
               Alert alert = new Alert(Alert.AlertType.ERROR);
               alert.setContentText("Password Must be 4-20");
               alert.showAndWait();
               return;
       }
       if(!pass.matches(".*\\d.*") || pass.matches(".*[!@#$%^&*()].*"))
           {
               Alert alert = new Alert(Alert.AlertType.ERROR);
               alert.setContentText("Must have Capital,small,Symbols(@#$%&^*))");
               alert.showAndWait();
               return;
           }
       
       
       String sql = "insert into studentlogin(username,pass,email) values(?,?,?)";
       con = dbConnect.connect();
       pst = con.prepareStatement(sql);
      
       pst.setString(1, user);
       pst.setString(2, pass);
       pst.setString(3, email);
       
       int rs = pst.executeUpdate();
       
       if(rs>0){
           System.out.println("Student registered Successfully");
           
//           Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
//           alert.setContentText("Login Sucessfull");
//           alert.showAndWait();
        JOptionPane.showMessageDialog(null, "Successfully Login","EduBoost Message", JOptionPane.INFORMATION_MESSAGE);

           btnRegister.getScene().getWindow().hide();
           
           try {
               Stage stage = new Stage();
               Parent root = FXMLLoader.load(getClass().getResource("/loginui/Login.fxml"));
               Scene scene = new Scene(root);
               stage.setScene(scene);
               stage.show();
               

               
           } catch (IOException ex) {
               Logger.getLogger(LoginController.class.getName()).log(Level.SEVERE, null, ex);
           }
       }
       else
       {
           Alert alert = new Alert(Alert.AlertType.ERROR);
           alert.setContentText("Invalid Credentials");
           alert.showAndWait();
       }
       
       
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        
   }
    
}
