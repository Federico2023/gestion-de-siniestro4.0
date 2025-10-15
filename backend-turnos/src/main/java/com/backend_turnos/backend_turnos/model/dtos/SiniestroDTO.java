package com.backend_turnos.backend_turnos.model.dtos;

import com.backend_turnos.backend_turnos.enums.Estado;
import java.time.LocalDate;
import java.util.List;

// agregar los @Getter, @Setter, @Builder todo de lombok
// cambiar los nombres a ingles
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
    // agregar fecha de resolucion, entiendo que la fecha que
    // tenes es de ingreso del siniestro
    public List<String> imagenes;
}