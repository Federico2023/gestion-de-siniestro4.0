package com.backend_turnos.backend_turnos.services.impl;

import com.backend_turnos.backend_turnos.model.dtos.SiniestroDTO;
import com.backend_turnos.backend_turnos.services.interfaces.ReporterService;

import java.util.List;

public class ReporterServiceImpl implements ReporterService {


    @Override
    // en vez esperar el state en null para no filtrar por estado, algo mas
    // profesional es usar un Optional<EstadoEnum>
    public List<SiniestroDTO> informeMensual(EstadoEnum state, int month, int year) {

        if (state == null) // traer todos los sinietros segun el mes y año pasados

        return List.of();
    }

    @Override
    public List<SiniestroDTO> informeAnual(EstadoEnum state, int year) {
        return List.of();
    }

    @Override
    // no va este metodo si agrego el EstadoEnum en los dos metodos anteriores
    public List<SiniestroDTO> resueltos() {
        return List.of();
    }
}
