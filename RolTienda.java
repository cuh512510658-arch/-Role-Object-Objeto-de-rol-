package mx.refacciones.roles;

/** Interfaz común para todos los roles que puede asumir una persona. */
public interface RolTienda {
    String obtenerNombre();
    void ejecutar();
}
