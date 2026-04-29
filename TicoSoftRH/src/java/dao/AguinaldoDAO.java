/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import Database.conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AguinaldoDAO {

    public List<Double> getSalarios(
            int idEmpleado,
            int anio
    ) {
        try {
            List<Double> list = new ArrayList<>();
            conexion db = new conexion();
            Connection conn;
            conn = db.conectar();

            PreparedStatement pstat = conn.prepareStatement( "SELECT salario_bruto FROM Salarios WHERE id_empleado = ?;");

            pstat.setInt(1, idEmpleado);            
            ResultSet rs = pstat.executeQuery();
            
            while 
                (rs.next()) {list.add(rs.getDouble("salario_bruto"));}

            return list;

        } catch (SQLException ex) {

            return null;
        }
    }
}