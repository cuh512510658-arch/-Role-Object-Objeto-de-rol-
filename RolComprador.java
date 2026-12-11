package mx.refacciones.roles;

import mx.refacciones.servicio.ServicioTienda;

/** Rol opcional que permite realizar compras en la tienda. */
public class RolComprador implements RolTienda {
    private final ServicioTienda servicio;
    private final String codigoRefaccion;
    private final int cantidad;

    public RolComprador(ServicioTienda servicio, String codigoRefaccion, int cantidad) {
        this.servicio = servicio;
        this.codigoRefaccion = codigoRefaccion;
        this.cantidad = cantidad;
    }

    @Override
    public String obtenerNombre() {
        return "Comprador";
    }

    @Override
    public void ejecutar() {
        servicio.realizarCompra(codigoRefaccion, cantidad);
    }
}
