package mx.refacciones.entidad;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;
import mx.refacciones.roles.RolTienda;

/** Entidad base: conserva la identidad y administra roles opcionales. */
public class UsuarioTienda {
    private final String identificador;
    private final String nombre;
    private final Map<Class<? extends RolTienda>, RolTienda> roles;

    public UsuarioTienda(String identificador, String nombre) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.roles = new LinkedHashMap<>();
    }

    public void agregarRol(RolTienda rol) {
        if (rol == null) {
            throw new IllegalArgumentException("No se puede agregar un rol vacío.");
        }
        roles.put(rol.getClass(), rol);
        System.out.println("Rol agregado: " + rol.obtenerNombre());
    }

    public void quitarRol(Class<? extends RolTienda> tipoRol) {
        RolTienda eliminado = roles.remove(tipoRol);
        if (eliminado != null) {
            System.out.println("Rol retirado: " + eliminado.obtenerNombre());
        }
    }

    public boolean tieneRol(Class<? extends RolTienda> tipoRol) {
        return roles.containsKey(tipoRol);
    }

    public <T extends RolTienda> T obtenerRol(Class<T> tipoRol) {
        RolTienda rol = roles.get(tipoRol);
        if (rol == null) {
            throw new IllegalStateException("La persona no tiene activo el rol solicitado.");
        }
        return tipoRol.cast(rol);
    }

    public Collection<RolTienda> obtenerRoles() {
        return roles.values();
    }

    public String obtenerNombresRoles() {
        return roles.values().stream()
                .map(RolTienda::obtenerNombre)
                .collect(Collectors.joining(", "));
    }

    public String getIdentificador() { return identificador; }
    public String getNombre() { return nombre; }
}
