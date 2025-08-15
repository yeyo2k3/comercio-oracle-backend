/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercio.comercioapp.mapper;

import com.comercio.comercioapp.data.Usuario;
import com.comercio.comercioapp.dto.UsuarioDto;
import org.mapstruct.Mapper;

/**
 *
 * @author yeyo
 */
@Mapper(componentModel="spring")
public interface UsuarioMapper {
    
    public abstract UsuarioDto usuarioToUsuarioDto(Usuario usuario);
}
