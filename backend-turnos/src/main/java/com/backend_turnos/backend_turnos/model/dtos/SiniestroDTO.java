package com.backend_turnos.backend_turnos.model.dtos;

import com.backend_turnos.backend_turnos.utils.Estado;
import java.time.LocalDate;
import java.util.List;

public class SiniestroDTO {
    public Long codigo;
    public String nombre;
    public String dni;
    public String localidad;
    public String sexo;
    public String codigoPostal;
    public String patente;
    public String modeloVehiculo;
    public Integer anioVehiculo;
    public String descripcion;
    public Estado estado;
    public LocalDate fecha;
    public List<String> imagenes;
}