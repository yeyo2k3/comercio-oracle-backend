/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.comercio.comercioapp.mapper;

import com.comercio.comercioapp.data.Comerciante;
import com.comercio.comercioapp.data.Estado;
import com.comercio.comercioapp.data.Usuario;
import com.comercio.comercioapp.dto.request.ComercianteRequestDto;
import com.comercio.comercioapp.dto.request.ComerciantesContentResponseDto;
import com.comercio.comercioapp.dto.request.EstadoDto;
import com.comercio.comercioapp.dto.response.ComercianteResponseDto;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

/**
 *
 * @author yeyo
 */
@Component
public class ComercianteMapper {
    
    private static final String DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
    
    public ComercianteResponseDto comercianteToComercianteDTO(Comerciante comerciante) {
        if (comerciante == null) {
            return null;
        }

        ComercianteResponseDto comercianteDTO = new ComercianteResponseDto();
        comercianteDTO.setId(comerciante.getId());
        comercianteDTO.setNombre(comerciante.getNombre());
        comercianteDTO.setFecha_registro(parseFechaStr(comerciante.getFecha_registro())); // Asumiendo que la fecha es LocalDateTime
        comercianteDTO.setTelefono(comerciante.getTelefono());
        comercianteDTO.setMunicipio(comerciante.getMunicipio());
        comercianteDTO.setUltimo_usuario(comerciante.getUsuario_actualiza()!=null?comerciante.getUsuario_actualiza().getNombre():null);
        comercianteDTO.setEmail(comerciante.getEmail());
        comercianteDTO.setEstado(new EstadoDto(comerciante.getEstado().getId(),comerciante.getEstado().getNombre()));
        comercianteDTO.setEstablecimientos(comerciante.getEstablecimientos().size());
        return comercianteDTO;
    }

    public Comerciante comercianteDtoToComerciante(ComercianteRequestDto comercianteDto){
        Comerciante comerciante = new Comerciante();        
        comerciante.setNombre(comercianteDto.getNombre());
        comerciante.setEmail(comercianteDto.getEmail());
        comerciante.setFecha_registro(parseFecha(comercianteDto.getFecha_registro()));
        try{
             Estado estado= new Estado();
             estado.setId(comercianteDto.getEstado().getId());
             estado.setNombre(comercianteDto.getEstado().getNombre());
            comerciante.setEstado(estado);
        }catch(IllegalArgumentException iae){
            iae.printStackTrace();
        }
       
        comerciante.setMunicipio(comercianteDto.getMunicipio());
        comerciante.setTelefono(comercianteDto.getTelefono());
        
        return comerciante;
    }

    public ComerciantesContentResponseDto comercianteListToComercianteDtoList(Page<Comerciante> comercianteList){
        List<ComercianteResponseDto> result= new ArrayList();
        for(Comerciante c:comercianteList){
            result.add(comercianteToComercianteDTO(c));
        }
        ComerciantesContentResponseDto comerciantesContentResponseDto= new ComerciantesContentResponseDto();
        comerciantesContentResponseDto.setComerciantes(result);
        comerciantesContentResponseDto.setSize(comercianteList.getSize());
        comerciantesContentResponseDto.setNumber(comercianteList.getNumber());
        comerciantesContentResponseDto.setTotalElements(comercianteList.getTotalElements());
        comerciantesContentResponseDto.setTotalPages(comercianteList.getTotalPages());
        return comerciantesContentResponseDto;
    }
    
    private LocalDateTime parseFecha(String fechaString) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_FORMAT);
            return LocalDateTime.parse(fechaString, formatter);
        } catch (DateTimeParseException e) {            
            throw new IllegalArgumentException("La fecha proporcionada no tiene el formato correcto");
        }
    }
    
    private String parseFechaStr(LocalDateTime fecha) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_FORMAT);
            return fecha.format(formatter);
        } catch (DateTimeParseException e) {            
            throw new IllegalArgumentException("La fecha proporcionada no tiene el formato correcto");
        }
    }
    
    
}
