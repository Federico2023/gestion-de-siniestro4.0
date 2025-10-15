package com.backend_turnos.backend_turnos.model.mappers;

import com.backend_turnos.backend_turnos.model.dtos.SiniestroDTO;
import com.backend_turnos.backend_turnos.model.entities.SiniestroEntity;

public class SiniestroMapper {
    public static SiniestroDTO toDto(SiniestroEntity entity) {

        return SiniestroDTO.builder()
                .codigo(entity.getCodigo())
                .nombre(entity.getNombre())
                .dni()
                .localidad()
                .build();

        // todo lo de abajo se reemplaza con el builder
        SiniestroDTO d = new SiniestroDTO();
        d.codigo         = e.getCodigo();
        d.nombre         = e.getNombre();
        d.dni            = e.getDni();
        d.localidad      = e.getLocalidad();
        d.sexo           = e.getSexo();
        d.codigoPostal   = e.getCodigoPostal();
        d.patente        = e.getPatente();
        d.modeloVehiculo = e.getModeloVehiculo();
        d.anioVehiculo   = e.getAnioVehiculo();
        d.descripcion    = e.getDescripcion();
        d.estado         = e.getEstado();
        d.fecha          = e.getFecha();
        d.imagenes       = e.getImagenes();
        return d;
    }
    public static SiniestroEntity toEntity(SiniestroDTO d) {
        SiniestroEntity e = new SiniestroEntity();
        e.setCodigo(d.codigo);
        e.setNombre(d.nombre);
        e.setDni(d.dni);
        e.setLocalidad(d.localidad);
        e.setSexo(d.sexo);
        e.setCodigoPostal(d.codigoPostal);
        e.setPatente(d.patente);
        e.setModeloVehiculo(d.modeloVehiculo);
        e.setAnioVehiculo(d.anioVehiculo);
        e.setDescripcion(d.descripcion);
        e.setEstado(d.estado);
        e.setFecha(d.fecha);
        e.setImagenes(d.imagenes);
        return e;
    }
}