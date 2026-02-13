package uce.edu.web.paquetes.interfaces;

//import jakarta.annotation.security.RolesAllowed;
import jakarta.ws.rs.Produces;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import uce.edu.web.paquetes.application.VehiculoService;
import uce.edu.web.paquetes.application.Representation.VehiculoRepresentation;

@Path("/vehiculos")
public class VehiculoResource {

    @Inject
    VehiculoService vehiculoService;

    // http://localhost:8081/vehiculo/api/v1.0/vehiculos
    @POST
    @Path("")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    // @RolesAllowed({"admin"})
    public Response guardarVehiculo(VehiculoRepresentation representation) {
        vehiculoService.crearVehiculo(representation);
        return Response.status(Response.Status.CREATED).entity(representation).build();

    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    // @RolesAllowed({"admin"})
    public Response obtenerVehiculoPorId(@PathParam("id") Integer id) {
        return Response.ok(vehiculoService.obtenerVehiculoPorId(id)).build();
    }

    @GET
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    // @RolesAllowed({"admin"})
    public Response obtenerTodosLosVehiculos() {
        return Response.ok(vehiculoService.obtenerTodosLosVehiculos()).build();
    }

    @DELETE
    @Path("/{id}")
    // @RolesAllowed({"admin"})
    public Response eliminarVehiculo(@PathParam("id") Integer id) {
        vehiculoService.eliminarVehiculo(id);
        return Response.noContent().build();
    }
}
