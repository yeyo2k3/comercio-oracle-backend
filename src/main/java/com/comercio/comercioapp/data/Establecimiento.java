/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercio.comercioapp.data;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.time.LocalDateTime;


/**
 *
 * @author yeyo
 */
@Entity
public class Establecimiento extends Base {

    @Column(name = "ingresos")
    private double ingresos;

    @Column(name = "numero_empleados")
    private int empleados;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_representante", referencedColumnName = "id", nullable = false)
    private Comerciante comerciante;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fecha_actualizacion;

    public double getIngresos() {
        return ingresos;
    }

    public void setIngresos(double ingresos) {
        this.ingresos = ingresos;
    }

    public int getEmpleados() {
        return empleados;
    }

    public void setEmpleados(int empleados) {
        this.empleados = empleados;
    }

    public Comerciante getComerciante() {
        return comerciante;
    }

    public void setComerciante(Comerciante comerciante) {
        this.comerciante = comerciante;
    }

    public LocalDateTime getFecha_actualizacion() {
        return fecha_actualizacion;
    }

    public void setFecha_actualizacion(LocalDateTime fecha_actualizacion) {
        this.fecha_actualizacion = fecha_actualizacion;
    }

    public Usuario getUsuario_actualiza() {
        return usuario_actualiza;
    }

    public void setUsuario_actualiza(Usuario usuario_actualiza) {
        this.usuario_actualiza = usuario_actualiza;
    }

    @ManyToOne(optional = true)
    @JoinColumn(name = "usuario_actualiza", referencedColumnName = "id")
    private Usuario usuario_actualiza;
}
