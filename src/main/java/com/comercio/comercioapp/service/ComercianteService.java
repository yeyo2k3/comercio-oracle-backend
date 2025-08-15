/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercio.comercioapp.service;

import com.comercio.comercioapp.data.Comerciante;
import com.comercio.comercioapp.data.Estado;
import com.comercio.comercioapp.data.Usuario;
import com.comercio.comercioapp.dto.request.ComercianteRequestDto;
import com.comercio.comercioapp.dto.request.ComerciantesContentResponseDto;
import com.comercio.comercioapp.dto.request.EstadoDto;
import com.comercio.comercioapp.dto.response.ComercianteResponseDto;
import com.comercio.comercioapp.dto.response.ReporteComercianteDto;
import com.comercio.comercioapp.mapper.ComercianteMapper;
import com.comercio.comercioapp.repository.ComercianteRepository;
import com.comercio.comercioapp.repository.EstadoRepository;
import com.comercio.comercioapp.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

/**
 *
 * @author yeyo
 */
@Service
public class ComercianteService {
    
    @Autowired
    private ComercianteRepository comercianteRepository;
    
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private EstadoRepository estadoRepository;
    
    @Autowired
    private final ComercianteMapper mapper;
    
    public ComercianteService(ComercianteMapper mapper) {
        this.mapper = mapper;
    }
    
    public ComercianteResponseDto getComerciante(Long id) {
        return mapper.comercianteToComercianteDTO(comercianteRepository.findById(id).orElse(null));
    }
    
    public ComerciantesContentResponseDto getAllComerciante(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return mapper.comercianteListToComercianteDtoList(comercianteRepository.findAll(pageable));
        
    }
    
    public ComercianteResponseDto saveComerciante(ComercianteRequestDto comerciante) {
        Usuario currentUser = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        
        Comerciante c = mapper.comercianteDtoToComerciante(comerciante);
        c.setFecha_actualizacion(LocalDateTime.now());
        c.setUsuario_actualiza(currentUser);
        return mapper.comercianteToComercianteDTO(comercianteRepository.save(c));
    }
    
    public ComercianteResponseDto updateComerciante(Long id, ComercianteRequestDto comerciante) {
        Usuario currentUser = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Comerciante c = mapper.comercianteDtoToComerciante(comerciante);
        if (comercianteRepository.findById(id).isPresent()) {
            c.setId(id);
        }
        c.setFecha_actualizacion(LocalDateTime.now());
        c.setUsuario_actualiza(currentUser);
        return mapper.comercianteToComercianteDTO(comercianteRepository.save(c));
    }
    
    public ComercianteResponseDto patchComerciante(Long id, Long status) {
        Usuario currentUser = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Optional<Comerciante> optComerciante = comercianteRepository.findById(id);
        if (optComerciante.isPresent()) {
            Comerciante c = optComerciante.get();
            c.setEstado(estadoRepository.getReferenceById(status));
            c.setFecha_actualizacion(LocalDateTime.now());
            c.setUsuario_actualiza(currentUser);
            return mapper.comercianteToComercianteDTO(comercianteRepository.save(c));
        }
        return null;
        
    }

    @Transactional
    public boolean delete(Long id) {
        Usuario currentUser = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Comerciante c = comercianteRepository.findById(id).orElse(null);
        if (c != null) {
            if (c.getEstado().getNombre().equals("ACTIVO")) {
                c.setEstado(estadoRepository.getReferenceById(2L));
                c.setFecha_actualizacion(LocalDateTime.now());
                c.setUsuario_actualiza(currentUser);
                return true;
            }
        }
        return false;
    }
    
    public List<ReporteComercianteDto> obtenerReporte() {
        List<Object[]> resultados = comercianteRepository.obtenerResumen();
        return resultados.stream().map(row -> {
            ReporteComercianteDto dto = new ReporteComercianteDto();  
            dto.setNombre((String) row[0]);
            dto.setMunicipio((String) row[1]);
            dto.setTelefono((String) row[2]);
            dto.setEmail((String) row[3]);
            dto.setFecha_registro(((Timestamp) row[4]).toString());
            dto.setEstado((String) row [5]);
            dto.setEstablecimientos((Long)row[6]);
            dto.setTotal_ingresos(((BigDecimal) row[7]).doubleValue());
            dto.setNumero_empleados((Long) row[8]);
            return dto;
        }).toList();
    }
    
}
