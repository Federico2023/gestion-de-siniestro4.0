package com.backend_turnos.backend_turnos.controllers;

import com.backend_turnos.backend_turnos.model.dtos.SiniestroDTO;
import com.backend_turnos.backend_turnos.services.interfaces.SiniestroService;
import com.backend_turnos.backend_turnos.utils.Estado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/siniestros")
public class SiniestroController {
    @Autowired private SiniestroService service;

    @GetMapping
    public List<SiniestroDTO> all() { return service.listar(); }

    @GetMapping("/{codigo}")
    public SiniestroDTO get(@PathVariable Long codigo) {
        return service.obtener(codigo);
    }

    @PostMapping
    public SiniestroDTO create(@RequestBody SiniestroDTO dto) {
        return service.crear(dto);
    }

    @PutMapping("/{codigo}")
    public SiniestroDTO update(@PathVariable Long codigo, @RequestBody SiniestroDTO dto) {
        return service.actualizar(codigo, dto);
    }

    @DeleteMapping("/{codigo}")
    public void delete(@PathVariable Long codigo) {
        service.eliminar(codigo);
    }

    @GetMapping("/estado/{estado}")
    public List<SiniestroDTO> byEstado(@PathVariable Estado estado) {
        return service.porEstado(estado);
    }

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