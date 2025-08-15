/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercio.comercioapp.controller;

import com.comercio.comercioapp.service.MunicipioService;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author yeyo
 */
@RestController
@RequestMapping("/api")
public class MunicipiosController {
    
    @Autowired
    private MunicipioService municipioService;
    
    @GetMapping("/municipios")
    public ResponseEntity<List<String>> obtenerMunicipios (){        
        List<String> list=municipioService.getAllMunicipios().stream().map(x-> x.getNombre()).collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }
}
