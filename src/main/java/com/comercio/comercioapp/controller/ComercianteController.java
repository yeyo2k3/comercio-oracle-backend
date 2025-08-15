/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercio.comercioapp.controller;

import com.comercio.comercioapp.dto.request.ComercianteRequestDto;
import com.comercio.comercioapp.dto.request.ComerciantesContentResponseDto;
import com.comercio.comercioapp.dto.response.ComercianteResponseDto;
import com.comercio.comercioapp.mapper.ComercianteMapper;
import com.comercio.comercioapp.service.ComercianteService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author yeyo
 */
@RestController
@RequestMapping("/api/admin")
public class ComercianteController {
    
    
    private final ComercianteService comercianteService;
        
    
    @Autowired
    public ComercianteController(ComercianteService comercianteService,ComercianteMapper comercianteMapper) {
        this.comercianteService= comercianteService;
    }
    
    @GetMapping("/comerciante")
    public ResponseEntity<ComerciantesContentResponseDto> getAllComerciantes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size){
        System.out.println("page "+page );

        System.out.println("size "+size );
        return ResponseEntity.ok(comercianteService.getAllComerciante(page, size));
    }
    
    @GetMapping("/comerciante/{id}")
    public ResponseEntity<ComercianteResponseDto> getComerciante(@PathVariable Long id){
        ComercianteResponseDto cDto= comercianteService.getComerciante(id);        
        return cDto!=null?ResponseEntity.ok(cDto):ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    }
    
    @PostMapping("/comerciante")
    public ResponseEntity<ComercianteResponseDto> saveComerciante(@RequestBody ComercianteRequestDto comercianteDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(comercianteService.saveComerciante(comercianteDto));
    }
    
    @PutMapping("/comerciante/{id}")
    public ResponseEntity<ComercianteResponseDto> updateComerciante(@PathVariable Long id, @RequestBody ComercianteRequestDto comercianteDto){        
        return ResponseEntity.status(HttpStatus.OK).body(comercianteService.updateComerciante(id, comercianteDto));
    }
    
    @PatchMapping("/comerciante/{id}")
    public ResponseEntity<ComercianteResponseDto> patchComerciante(@PathVariable Long id, @RequestParam Long idEstado){
        ComercianteResponseDto c= comercianteService.patchComerciante(id, idEstado);
        return c!=null?ResponseEntity.ok(c):ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
    
    @DeleteMapping("/comerciante/{id}")
    public ResponseEntity<?> deleteComerciante(@PathVariable Long id){
        return comercianteService.delete(id)?ResponseEntity.ok("Comerciante Eliminado"):ResponseEntity.status(HttpStatus.NOT_FOUND).body("Comerciante no encontrado");
    }
}
