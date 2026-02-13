package uce.edu.web.paquetes.domain;

import java.time.LocalDate;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculo")
@SequenceGenerator(name = "seq_vehi", sequenceName = "seq_vehi", allocationSize = 1)
public class Vehiculo extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_vehi")
    public Integer id;
    public String marca;
    public String modelo;
    public String chasis;
    public LocalDate fechaMatricula;
    public LocalDate fechaFabricacion;
}
