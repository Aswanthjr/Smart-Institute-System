/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package loginui;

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
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javax.swing.JOptionPane;

/**
 *
 * @author admin
 */
public class LoginController implements Initializable {
    @FXML
    private Label lbllogin;
    @FXML
    private TextField txtUser;
    @FXML
    private PasswordField txtPass;
    @FXML
    private Button btnLogin;
    @FXML
    private Hyperlink hypCreateAccount;
    
    private Connection con;
    private Statement st;
    private PreparedStatement pst;
    private ResultSet rs;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
       
    }    
       
    private boolean isValidPassword(String password)
    {
        String regex = "^(?=.[0-9])(?=.[!@#$%^&*]).{3,10}$";
        return password.matches(regex);
    }
       
    @FXML
    private void btnLoginClicked(ActionEvent event) throws SQLException {
        
       String user = txtUser.getText();
       String pass = txtPass.getText();

       if(user.isEmpty() || user == null || user.trim().isEmpty())
       {
           JOptionPane.showMessageDialog(null, "Enter Your Username");
           txtUser.requestFocus();
           return;
       }
       
       if(pass.isEmpty() || pass == null || pass.trim().isEmpty())
       {
           JOptionPane.showMessageDialog(null, "Enter Your Password");
           if(!isValidPassword(pass))
           {
               Alert alert = new Alert(Alert.AlertType.ERROR);
               alert.setContentText("Invalid Input");
               alert.showAndWait();
               return;
           }
       }
       

       String sql = "select * from Studentlogin where username=? and pass=?";
       con = dbConnect.connect();
       pst = con.prepareStatement(sql);
       
       pst.setString(1, user);
       pst.setString(2, pass);
       
       rs = pst.executeQuery();
       
       if(rs.next())
       {
//           Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
//           alert.setContentText("Login Sucessfull");
//           alert.showAndWait();
            JOptionPane.showMessageDialog(null, "Successfully Login","EduBoost Message", JOptionPane.INFORMATION_MESSAGE);
            
            btnLogin.getScene().getWindow().hide();
           try {
               Stage stage = new Stage();
               Parent root = FXMLLoader.load(getClass().getResource("/Dashboard/Dashboard.fxml"));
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

    @FXML
    private void hypCreateAccountClicked(ActionEvent event) {
        
           
           try {
               Stage stage = new Stage();
               Parent root = FXMLLoader.load(getClass().getResource("/Register/Register.fxml"));
               Scene scene = new Scene(root);
               stage.setScene(scene);
               stage.show();
               
               
               
           } catch (IOException ex) {
               Logger.getLogger(LoginController.class.getName()).log(Level.SEVERE, null, ex);
           }
           
    }
    
}
