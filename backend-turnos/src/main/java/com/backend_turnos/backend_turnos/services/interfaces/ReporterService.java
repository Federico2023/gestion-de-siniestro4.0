package com.backend_turnos.backend_turnos.services.interfaces;

import com.backend_turnos.backend_turnos.model.dtos.SiniestroDTO;

import java.util.List;

public interface ReporterService {


    List<SiniestroDTO> informeMensual(int mes, int anio);
    List<SiniestroDTO> informeAnual(int anio);
    List<SiniestroDTO> resueltos();
}
