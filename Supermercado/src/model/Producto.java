package model;

public class Producto {

    private int id;
    private String nombre;
    private double precio;
    private int cantidad;
    private Categoria categoria;

    public Producto(int id, String nombre, double precio, int cantidad, Categoria categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.categoria = categoria;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "ID: " + id +
               " | Nombre: " + nombre +
               " | Categoría: " + categoria.getNombre() +
               " | Precio: $" + precio +
               " | Cantidad: " + cantidad;
    }
}