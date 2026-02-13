package uce.edu.web.paquetes.application.Representation;

import java.time.LocalDate;

public class VehiculoRepresentation {

    public Integer id;
    public String marca;
    public String modelo;
    public String chasis;
    public LocalDate fechaMatricula;
    public LocalDate fechaFabricacion;
    
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public String getChasis() {
        return chasis;
    }
    public void setChasis(String chasis) {
        this.chasis = chasis;
    }
    public LocalDate getFechaMatricula() {
        return fechaMatricula;
    }
    public void setFechaMatricula(LocalDate fechaMatricula) {
        this.fechaMatricula = fechaMatricula;
    }
    public LocalDate getFechaFabricacion() {
        return fechaFabricacion;
    }
    public void setFechaFabricacion(LocalDate fechaFabricacion) {
        this.fechaFabricacion = fechaFabricacion;
    }
    
}
