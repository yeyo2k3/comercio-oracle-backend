/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercio.comercioapp.dto.response;

/**
 *
 * @author yeyo
 */
public class ReporteComercianteDto {

    private int id;
    private String nombre;
    private String municipio;
    private String telefono;
    private String email;
    private String fecha_registro;
    private String estado;
    private long establecimientos;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFecha_registro() {
        return fecha_registro;
    }

    public void setFecha_registro(String fecha_registro) {
        this.fecha_registro = fecha_registro;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public long getEstablecimientos() {
        return establecimientos;
    }

    public void setEstablecimientos(long establecimientos) {
        this.establecimientos = establecimientos;
    }

    public long getNumero_empleados() {
        return numero_empleados;
    }

    public void setNumero_empleados(long numero_empleados) {
        this.numero_empleados = numero_empleados;
    }

    public double getTotal_ingresos() {
        return total_ingresos;
    }

    public void setTotal_ingresos(double total_ingresos) {
        this.total_ingresos = total_ingresos;
    }
    private long numero_empleados;
    private double total_ingresos;
}
