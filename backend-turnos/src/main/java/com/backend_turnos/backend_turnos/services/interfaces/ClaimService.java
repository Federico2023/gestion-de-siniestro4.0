package com.backend_turnos.backend_turnos.services.interfaces;

import com.backend_turnos.backend_turnos.model.dtos.SiniestroDTO;
import com.backend_turnos.backend_turnos.enums.Estado;
import java.util.List;

public interface ClaimService {
    List<SiniestroDTO> listar();
    SiniestroDTO obtener(Long codigo);
    SiniestroDTO crear(SiniestroDTO dto);
    SiniestroDTO actualizar(Long codigo, SiniestroDTO dto);
    void eliminar(Long codigo);
    List<SiniestroDTO> porEstado(Estado estado);

}