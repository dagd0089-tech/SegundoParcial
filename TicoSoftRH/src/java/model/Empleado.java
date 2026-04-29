/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author dagd0
 */
public class Empleado {
    
    private int idEmpleado;
    private String cedula;
    private String nombre;
    private String apellido;
    private String fechaIngreso;
    private String estado;

    public Empleado() {

    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int _idEmpleado) {
        this.idEmpleado = _idEmpleado;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String _cedula) {
        this.cedula = _cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String _nombre) {
        this.nombre = _nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String _apellido) {
        this.apellido = _apellido;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(String _fechaIngreso) {
        this.fechaIngreso = _fechaIngreso;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String _estado) {
        this.estado = _estado;
    }

}