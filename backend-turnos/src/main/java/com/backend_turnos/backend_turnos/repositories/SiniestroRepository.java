package com.backend_turnos.backend_turnos.repositories;

import com.backend_turnos.backend_turnos.model.entities.SiniestroEntity;
import com.backend_turnos.backend_turnos.enums.Estado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface SiniestroRepository extends JpaRepository<SiniestroEntity,Long> {
    List<SiniestroEntity> findByEstado(Estado estado);
    List<SiniestroEntity> findByEstadoAndFechaBetween(Estado estado, LocalDate inicio, LocalDate fin);
    List<SiniestroEntity> findByEstadoAndFechaYear(int year);
}