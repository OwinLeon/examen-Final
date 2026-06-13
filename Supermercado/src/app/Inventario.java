package app;

import java.util.ArrayList;
import model.Producto;

public class Inventario {

    private ArrayList<Producto> productos;

    public Inventario() {
        productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public Producto buscarProducto(int id) {
        // Bucle for-each básico para recorrer la lista
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public boolean eliminarProducto(int id) {
        Producto p = buscarProducto(id);
        if (p != null) {
            productos.remove(p);
            return true; // Se eliminó con éxito
        }
        return false; // No se encontró
    }

    public void listarProductos() {
        // Uso de condicional para verificar si está vacío
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados en el supermercado.");
            return;
        }

        System.out.println("\n--- LISTA DE PRODUCTOS ---");
        for (Producto p : productos) {
            System.out.println(p);
        }
    }

    public void actualizarStock(int id, int cantidad) {
        Producto p = buscarProducto(id);
        if (p != null) {
            p.setCantidad(cantidad);
        }
    }
}