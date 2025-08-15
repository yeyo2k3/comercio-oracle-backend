/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercio.comercioapp.repository;

import com.comercio.comercioapp.data.Comerciante;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 *
 * @author yeyo
 */
@Repository
public interface ComercianteRepository extends JpaRepository<Comerciante,Long>{
    
    @Query(value = "SELECT * FROM obtener_comerciantes_activos()", nativeQuery = true)
    List<Object[]> obtenerResumen();
}
