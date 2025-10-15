package com.backend_turnos.backend_turnos.controllers;

import com.backend_turnos.backend_turnos.model.dtos.SiniestroDTO;

import java.util.List;

@RestController
public class ReporterController {


    @GetMapping("/mensual")
    public List<SiniestroDTO> mensual(@RequestParam int mes, @RequestParam int anio) {
        return service.informeMensual(mes, anio);
    }

    @GetMapping("/anual")
    public List<SiniestroDTO> anual(@RequestParam int anio) {
        return service.informeAnual(anio);
    }

    @GetMapping("/resueltos")
    public List<SiniestroDTO> resueltos() {
        return service.resueltos();
    }/////
}
