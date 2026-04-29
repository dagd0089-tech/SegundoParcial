/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author dagd0
 */
public class conexion {
    
    Connection conn;
    
    public conexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/TicoSoftRH", "root", "123456");
        } catch (ClassNotFoundException | SQLException ex) {            
            System.getLogger(conexion.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);            
        }
    }
    
    public Connection getConnection(){
        return conn;
    }
       
    public void Close() {
        try {
            conn.close();
        } catch (SQLException ex) {
            System.getLogger(conexion.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public ResultSet GetQuery(String select__from_Cars) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

   public Connection conectar() {
    return conn;
}
}
