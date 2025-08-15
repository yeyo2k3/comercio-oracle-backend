/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercio.comercioapp.dto.response;

import com.comercio.comercioapp.dto.request.EstadoDto;

/**
 *
 * @author yeyo
 */
public class ComercianteResponseDto {

    private Long id;

    private String nombre;

    private String municipio;

    private String telefono;

    private String email;
    
    private String fecha_registro;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public EstadoDto getEstado() {
        return estado;
    }

    public void setEstado(EstadoDto estado) {
        this.estado = estado;
    }

    public String getUltimo_usuario() {
        return ultimo_usuario;
    }

    public void setUltimo_usuario(String ultimo_usuario) {
        this.ultimo_usuario = ultimo_usuario;
    }

    private EstadoDto estado;

    private Integer establecimientos;

    private String ultimo_usuario;

    public Integer getEstablecimientos() {
        return establecimientos;
    }

    public void setEstablecimientos(Integer establecimientos) {
        this.establecimientos = establecimientos;
    }
}
