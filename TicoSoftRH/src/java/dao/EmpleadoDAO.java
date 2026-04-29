/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import Database.conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Empleado;
import java.sql.SQLException;

/**
 *
 * @author dagd0
 */
public class EmpleadoDAO {
    
    public List<Empleado> getAllEmpleados(){
    
        try {
            List<Empleado> list = new ArrayList<>();
            conexion db = new conexion();
            Connection conn = db.getConnection();
            
            PreparedStatement pstat
                = conn.prepareStatement("SELECT * FROM Empleados;");
            
            ResultSet rs = pstat.executeQuery();
            
        while (rs.next()) {
                Empleado emp = new Empleado();
                emp.setIdEmpleado(rs.getInt("id_empleado"));
                emp.setCedula(rs.getString("cedula"));
                emp.setNombre(rs.getString("nombre"));
                emp.setApellido(rs.getString("apellido"));
                emp.setFechaIngreso(rs.getString("fecha_ingreso"));
                emp.setEstado(rs.getString("estado"));
                list.add(emp);                
            return list;
            }

            return null;
        } catch (SQLException ex) {
            return null;
        }
    }
}
