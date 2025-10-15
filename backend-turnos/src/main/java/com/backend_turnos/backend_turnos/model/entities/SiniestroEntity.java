package com.backend_turnos.backend_turnos.model.entities;

import com.backend_turnos.backend_turnos.enums.Estado;
import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "siniestros")
@Getter
@Setter
@Builder
public class SiniestroEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    private String nombre;
    private String dni;
    private String localidad;
    private String sexo;
    private String codigoPostal;
    private String patente;
    private String modeloVehiculo;
    private Integer anioVehiculo;
    private String descripcion;

    @Enumerated(EnumType.STRING)
    private Estado estado;

    private LocalDate fecha;

    @ElementCollection
    private List<String> imagenes;

    // getters y setters (se quitan al poner el @Getter y el  @Setter)
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long c) { codigo = c; }
    public String getNombre() { return nombre; }
    public void setNombre(String n) { nombre = n; }
    public String getDni() { return dni; }
    public void setDni(String d) { dni = d; }
    public String getLocalidad() { return localidad; }
    public void setLocalidad(String l) { localidad = l; }
    public String getSexo() { return sexo; }
    public void setSexo(String s) { sexo = s; }
    public String getCodigoPostal() { return codigoPostal; }
    public void setCodigoPostal(String cp) { codigoPostal = cp; }
    public String getPatente() { return patente; }
    public void setPatente(String p) { patente = p; }
    public String getModeloVehiculo() { return modeloVehiculo; }
    public void setModeloVehiculo(String m) { modeloVehiculo = m; }
    public Integer getAnioVehiculo() { return anioVehiculo; }
    public void setAnioVehiculo(Integer a) { anioVehiculo = a; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String d) { descripcion = d; }
    public Estado getEstado() { return estado; }
    public void setEstado(Estado e) { estado = e; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate f) { fecha = f; }
    public List<String> getImagenes() { return imagenes; }
    public void setImagenes(List<String> i) { imagenes = i; }
}