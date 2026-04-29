/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.List;

/**
 *
 * @author dagd0
 */
public class CalculoAguinaldo {

    public double promedio (List<Double> salarios) {

        if (salarios == null || salarios.isEmpty()) {

            return 0;
        }

        double suma = 0;

        for (Double salario : salarios) 
        { suma = suma + salario; }

        return suma / salarios.size();
    }
}