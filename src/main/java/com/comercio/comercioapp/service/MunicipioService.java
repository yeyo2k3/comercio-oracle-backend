/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercio.comercioapp.service;

import com.comercio.comercioapp.data.Municipio;
import com.comercio.comercioapp.repository.MunicipioRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author yeyo
 */
@Service
public class MunicipioService {
    
    @Autowired
    private MunicipioRepository municipioRepository;
    
    public List<Municipio> getAllMunicipios(){
        return municipioRepository.findAll();
    }
}
