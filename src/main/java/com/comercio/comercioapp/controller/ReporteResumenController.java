/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercio.comercioapp.controller;

import com.comercio.comercioapp.dto.response.ReporteComercianteDto;
import com.comercio.comercioapp.service.ComercianteService;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author yeyo
 */
@RestController
@RequestMapping("/api/reportes/comerciantes")
public class ReporteResumenController {

    @Autowired
    private ComercianteService reporteService;

    @GetMapping(value = "/resumen", produces = "text/csv")
    public void exportarCsv(HttpServletResponse response) throws IOException {
        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=reporte_comerciantes.csv");
        final String separator = "|";
        List<ReporteComercianteDto> datos = reporteService.obtenerReporte();
        try (PrintWriter writer = response.getWriter()) {
            StringBuilder sbtab = new StringBuilder();
            sbtab.append("Nombre").append(separator)
                    .append("Municipio").append(separator)
                    .append("Telefono").append(separator)
                    .append("Email").append(separator)
                    .append("Fecha_registro").append(separator)
                    .append("Estado").append(separator)
                    .append("Establecimientos").append(separator)
                    .append("Empleados").append(separator)
                    .append("Total_Ingresos").append(separator);
            for (ReporteComercianteDto dto : datos) {
                StringBuilder sb = new StringBuilder();                
                        sb.append(dto.getNombre()).append(separator)
                        .append(dto.getMunicipio()).append(separator)
                        .append(dto.getTelefono()).append(separator)
                        .append(dto.getEmail()).append(separator)
                        .append(dto.getFecha_registro()).append(separator)
                        .append(dto.getEstado()).append(separator)
                        .append(dto.getEstablecimientos()).append(separator)
                        .append(dto.getNumero_empleados()).append(separator)
                        .append(String.format("%.2f", dto.getTotal_ingresos()));

                writer.println(sb.toString());
            }

        }
    }
}
