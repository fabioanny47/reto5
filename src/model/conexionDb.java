
package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class conexionDb  implements properties {
    
     public static Connection getConnection() {
        // conectar
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(
                    properties.dbURL,properties.username,properties.password);
            if (conn != null) {
             
                return conn;
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return conn;
    }
    
     public void notificar(){
        // conectar
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(
                    properties.dbURL,properties.username,properties.password);
            if (conn != null) {
                JOptionPane.showMessageDialog(null,"conexion con base de datos funciona",
                    "Conexion exitosa",JOptionPane.INFORMATION_MESSAGE);
          
            }
        } catch (SQLException ex) {
             JOptionPane.showMessageDialog(null,"Hubo un error al conaectarse\n"+
                     "a la base de datos",
                    "ERROR",JOptionPane.ERROR_MESSAGE
             );
            ex.printStackTrace();
        }
   
     
     }
 }
