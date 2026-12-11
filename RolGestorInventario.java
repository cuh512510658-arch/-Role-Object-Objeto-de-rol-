package mx.refacciones.roles;

import mx.refacciones.servicio.ServicioTienda;

/** Rol opcional que permite registrar existencias de refacciones. */
public class RolGestorInventario implements RolTienda {
    private final ServicioTienda servicio;
    private final String codigoRefaccion;
    private final int cantidad;

    public RolGestorInventario(ServicioTienda servicio, String codigoRefaccion, int cantidad) {
        this.servicio = servicio;
        this.codigoRefaccion = codigoRefaccion;
        this.cantidad = cantidad;
    }

    @Override
    public String obtenerNombre() {
        return "Gestor de inventario";
    }

    @Override
    public void ejecutar() {
        servicio.registrarExistencias(codigoRefaccion, cantidad);
    }
}
