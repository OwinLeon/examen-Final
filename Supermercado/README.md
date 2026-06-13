src/
│
├── app/
│   ├── Main.java
│   ├── Inventario.java
│   ├── GestorInventario.java
│   └── Utilidades.java
│
└── model/
    ├── Producto.java
    └── Categoria.java

package model;

public class Producto {

    private int id;
    private String nombre;
    private double precio;
    private int cantidad;

    public Producto(int id, String nombre, double precio, int cantidad) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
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

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "ID: " + id +
               " | Nombre: " + nombre +
               " | Precio: $" + precio +
               " | Cantidad: " + cantidad;
    }
}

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
            return true;
        }

        return false;
    }

    public void listarProductos() {

        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }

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

package app;

import java.util.Scanner;
import model.Producto;

public class GestorInventario {

    private Inventario inventario;
    private Scanner scanner;

    public GestorInventario() {
        inventario = new Inventario();
        scanner = new Scanner(System.in);
    }

    public void iniciar() {

        int opcion;

        do {

            System.out.println("\n===== INVENTARIO =====");
            System.out.println("1. Agregar producto");
            System.out.println("2. Buscar producto");
            System.out.println("3. Eliminar producto");
            System.out.println("4. Listar productos");
            System.out.println("5. Actualizar stock");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            opcion = scanner.nextInt();

            switch (opcion) {

                case 1:
                    agregarProducto();
                    break;

                case 2:
                    buscarProducto();
                    break;

                case 3:
                    eliminarProducto();
                    break;

                case 4:
                    inventario.listarProductos();
                    break;

                case 5:
                    actualizarStock();
                    break;

                case 0:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }

    private void agregarProducto() {

        System.out.print("ID: ");
        int id = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Precio: ");
        double precio = scanner.nextDouble();

        System.out.print("Cantidad: ");
        int cantidad = scanner.nextInt();

        Producto producto =
                new Producto(id, nombre, precio, cantidad);

        inventario.agregarProducto(producto);

        System.out.println("Producto agregado.");
    }

    private void buscarProducto() {

        System.out.print("Ingrese ID: ");
        int id = scanner.nextInt();

        Producto p = inventario.buscarProducto(id);

        if (p != null) {
            System.out.println(p);
        } else {
            System.out.println("Producto no encontrado.");
        }
    }

    private void eliminarProducto() {

        System.out.print("Ingrese ID: ");
        int id = scanner.nextInt();

        if (inventario.eliminarProducto(id)) {
            System.out.println("Producto eliminado.");
        } else {
            System.out.println("Producto no existe.");
        }
    }

    private void actualizarStock() {

        System.out.print("ID producto: ");
        int id = scanner.nextInt();

        System.out.print("Nueva cantidad: ");
        int cantidad = scanner.nextInt();

        inventario.actualizarStock(id, cantidad);

        System.out.println("Stock actualizado.");
    }
}

package app;

public class Main {

    public static void main(String[] args) {

        GestorInventario gestor =
                new GestorInventario();

        gestor.iniciar();
    }
}

package model;

public class Producto {

    private int id;
    private String nombre;
    private double precio;
    private int cantidad;
    private Categoria categoria;

    public Producto(int id, String nombre, double precio,
                    int cantidad, Categoria categoria) {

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
               " | Categoria: " + categoria.getNombre() +
               " | Precio: $" + precio +
               " | Cantidad: " + cantidad;
    }
}

package model;

public class Categoria {

    private int id;
    private String nombre;

    public Categoria(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}