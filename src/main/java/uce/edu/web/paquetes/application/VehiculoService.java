package uce.edu.web.paquetes.application;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.web.paquetes.application.Representation.VehiculoRepresentation;
import uce.edu.web.paquetes.domain.Vehiculo;
import uce.edu.web.paquetes.infrestructure.VehiculoRepository;

@ApplicationScoped
public class VehiculoService {
    @Inject
    VehiculoRepository vehiculoRepository;

    private VehiculoRepresentation toRepresentation(Vehiculo vehiculo) {
        VehiculoRepresentation representation = new VehiculoRepresentation();
        representation.setId(vehiculo.id);
        representation.setMarca(vehiculo.marca);
        representation.setModelo(vehiculo.modelo);
        representation.setChasis(vehiculo.chasis);
        representation.setFechaMatricula(vehiculo.fechaMatricula);
        representation.setFechaFabricacion(vehiculo.fechaFabricacion);
        return representation;
    }

    private Vehiculo toVehiculo(VehiculoRepresentation representation) {
        Vehiculo vehiculo = new Vehiculo();
        vehiculo.id = representation.getId();
        vehiculo.marca = representation.getMarca();
        vehiculo.modelo = representation.getModelo();
        vehiculo.chasis = representation.getChasis();
        vehiculo.fechaMatricula = representation.getFechaMatricula();
        vehiculo.fechaFabricacion = representation.getFechaFabricacion();
        return vehiculo;
    }

    @Transactional
     public void crearVehiculo(VehiculoRepresentation representation) {
        vehiculoRepository.persist(this.toVehiculo(representation));
    }

    public VehiculoRepresentation obtenerVehiculoPorId(Integer id) {
        return this.toRepresentation(vehiculoRepository.findById(id.longValue()));
    }

    public List<VehiculoRepresentation> obtenerTodosLosVehiculos() {
        List<VehiculoRepresentation> vehiculos = new ArrayList<>();
        for (Vehiculo vehiculo : vehiculoRepository.listAll()) {
            vehiculos.add(this.toRepresentation(vehiculo));
        }
        return vehiculos;
    }

    @Transactional
    public void eliminarVehiculo(Integer id){
        vehiculoRepository.deleteById(id.longValue());
    }
}
