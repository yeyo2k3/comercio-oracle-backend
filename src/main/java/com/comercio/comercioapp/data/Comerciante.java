/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercio.comercioapp.data;


import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author yeyo
 */
@Entity
public class Comerciante extends Base {

    @Column(name = "municipio")
    private String municipio;

    @Column(name = "telefono")
    private String telefono;

    @Column(name = "email")
    private String email;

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

    public LocalDateTime getFecha_registro() {
        return fecha_registro;
    }

    public void setFecha_registro(LocalDateTime fecha_registro) {
        this.fecha_registro = fecha_registro;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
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

    @Column(name = "fecha_registro")
    private LocalDateTime fecha_registro;

    @ManyToOne(optional = true)
    @JoinColumn(name = "estado")
    private Estado estado;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fecha_actualizacion;

    @ManyToOne(optional = true)
    @JoinColumn(name = "usuario_actualiza", referencedColumnName = "id")
    private Usuario usuario_actualiza;

    @OneToMany(mappedBy = "comerciante", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Establecimiento> establecimientos;

    public List<Establecimiento> getEstablecimientos() {
        return establecimientos;
    }

    public void setEstablecimientos(List<Establecimiento> establecimientos) {
        this.establecimientos = establecimientos;
    }
}
