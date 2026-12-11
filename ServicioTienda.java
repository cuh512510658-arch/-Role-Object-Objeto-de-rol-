package mx.refacciones.servicio;

import java.util.HashMap;
import java.util.Map;

/** Servicio sencillo de negocio para demostrar las operaciones de cada rol. */
public class ServicioTienda {
    private final Map<String, Integer> existencias = new HashMap<>();

    public ServicioTienda() {
        existencias.put("BUJ-001", 10);
        existencias.put("FIL-002", 3);
    }

    public void realizarCompra(String codigo, int cantidad) {
        validarCantidad(cantidad);
        int disponibles = existencias.getOrDefault(codigo, 0);
        if (disponibles < cantidad) {
            System.out.println("Compra no realizada: existencias insuficientes para " + codigo + ".");
            return;
        }
        existencias.put(codigo, disponibles - cantidad);
        System.out.println("Compra realizada: " + cantidad + " unidad(es) de " + codigo + ".");
        System.out.println("Existencias restantes: " + existencias.get(codigo));
    }

    public void registrarExistencias(String codigo, int cantidad) {
        validarCantidad(cantidad);
        int nuevasExistencias = existencias.getOrDefault(codigo, 0) + cantidad;
        existencias.put(codigo, nuevasExistencias);
        System.out.println("Inventario actualizado: +" + cantidad + " unidad(es) de " + codigo + ".");
        System.out.println("Existencias actuales: " + nuevasExistencias);
    }

    private void validarCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
    }
}
