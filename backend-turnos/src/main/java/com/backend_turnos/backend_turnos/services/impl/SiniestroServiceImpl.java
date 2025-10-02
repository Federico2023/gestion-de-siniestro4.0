package com.backend_turnos.backend_turnos.services.impl;

import com.backend_turnos.backend_turnos.model.dtos.SiniestroDTO;
import com.backend_turnos.backend_turnos.model.entities.SiniestroEntity;
import com.backend_turnos.backend_turnos.model.mappers.SiniestroMapper;
import com.backend_turnos.backend_turnos.repositories.SiniestroRepository;
import com.backend_turnos.backend_turnos.services.interfaces.SiniestroService;
import com.backend_turnos.backend_turnos.utils.Estado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SiniestroServiceImpl implements SiniestroService {
    @Autowired private SiniestroRepository repo;

    public List<SiniestroDTO> listar() {
        return repo.findAll().stream().map(SiniestroMapper::toDto).collect(Collectors.toList());
    }

    public SiniestroDTO obtener(Long c) {
        return repo.findById(c).map(SiniestroMapper::toDto).orElse(null);
    }

    public SiniestroDTO crear(SiniestroDTO d) {
        d.fecha = LocalDate.now();
        SiniestroEntity e = repo.save(SiniestroMapper.toEntity(d));
        return SiniestroMapper::toDto.apply(e);
    }

    public SiniestroDTO actualizar(Long c, SiniestroDTO d) {
        d.codigo = c;
        SiniestroEntity e = repo.save(SiniestroMapper.toEntity(d));
        return SiniestroMapper::toDto.apply(e);
    }

    public void eliminar(Long c) { repo.deleteById(c); }

    public List<SiniestroDTO> porEstado(Estado est) {
        return repo.findByEstado(est).stream().map(SiniestroMapper::toDto).collect(Collectors.toList());
    }

    public List<SiniestroDTO> informeMensual(int mes, int anio) {
        YearMonth ym = YearMonth.of(anio, mes);
        LocalDate i = ym.atDay(1), f = ym.atEndOfMonth();
        return repo.findByEstadoAndFechaBetween(Estado.PENDIENTE, i, f)
                .stream().map(SiniestroMapper::toDto).collect(Collectors.toList());
    }

    public List<SiniestroDTO> informeAnual(int anio) {
        LocalDate inicio = LocalDate.of(anio,1,1);
        LocalDate fin    = LocalDate.of(anio,12,31);
        return repo.findByEstadoAndFechaBetween(Estado.PENDIENTE, inicio, fin)
                .stream().map(SiniestroMapper::toDto).collect(Collectors.toList());
    }

    public List<SiniestroDTO> resueltos() {
        return repo.findByEstado(Estado.RESUELTO)
                .stream().map(SiniestroMapper::toDto).collect(Collectors.toList());
    }
}