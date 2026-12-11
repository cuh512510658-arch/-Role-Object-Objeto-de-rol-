package mx.refacciones;

import mx.refacciones.entidad.UsuarioTienda;
import mx.refacciones.roles.RolComprador;
import mx.refacciones.roles.RolGestorInventario;
import mx.refacciones.servicio.ServicioTienda;

public class Aplicacion {
    public static void main(String[] args) {
        ServicioTienda servicio = new ServicioTienda();

        // La entidad conserva una identidad única aunque cambien sus roles.
        UsuarioTienda usuario = new UsuarioTienda("USR-001", "Alex");

        usuario.agregarRol(new RolComprador(servicio, "BUJ-001", 2));
        usuario.agregarRol(new RolGestorInventario(servicio, "FIL-002", 5));

        System.out.println("=== PATRÓN ROLE OBJECT ===");
        System.out.println("Persona: " + usuario.getNombre());
        System.out.println("Identificador: " + usuario.getIdentificador());
        System.out.println("Roles activos: " + usuario.obtenerNombresRoles());
        System.out.println();

        RolComprador rolComprador = usuario.obtenerRol(RolComprador.class);
        rolComprador.ejecutar();

        RolGestorInventario rolInventario = usuario.obtenerRol(RolGestorInventario.class);
        rolInventario.ejecutar();

        System.out.println();
        System.out.println("=== CONSULTA FINAL ===");
        System.out.println("La persona sigue siendo: " + usuario.getIdentificador()
                + " - " + usuario.getNombre());
        System.out.println("¿Tiene rol comprador? " + usuario.tieneRol(RolComprador.class));
        System.out.println("¿Tiene rol gestor de inventario? "
                + usuario.tieneRol(RolGestorInventario.class));
    }
}
