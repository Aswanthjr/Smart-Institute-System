/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DBUtil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author admin
 */
public class dbConnect {
    
    public static final String url = "jdbc:mysql://localhost:3306/finalstudent";
    public static final String user = "root";
    public static final String pass = "ASWA2005";
    
    public static Connection connect()
    {
        try {
            return DriverManager.getConnection(url,user,pass);
        } catch (SQLException ex) {
            Logger.getLogger(dbConnect.class.getName()).log(Level.SEVERE, null, ex);
            
        }
        return null;
    }
}
