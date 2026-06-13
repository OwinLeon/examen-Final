package app;

import java.util.Scanner;
import model.Categoria;
import model.Producto;

public class GestorInventario {

    private Inventario inventario;
    private Scanner scanner;
    // Categorías fijas predefinidas del supermercado
    private Categoria[] categorias;
   // aca estas en constructor 
    public GestorInventario() {
        inventario = new Inventario();
        scanner = new Scanner(System.in);
        inicializarCategorias(); 
        cargarDatosDePrueba(); // Datos base opcionales para no empezar desde cero
    }

    private void inicializarCategorias() {
        categorias = new Categoria[4];
        categorias[0] = new Categoria(1, "Lácteos y Quesos");
        categorias[1] = new Categoria(2, "Carnes y Embutidos");
        categorias[2] = new Categoria(3, "Frutas y Verduras");
        categorias[3] = new Categoria(4, "Aseo y Limpieza");
    }

    private void cargarDatosDePrueba() {
        inventario.agregarProducto(new Producto(101, "Leche Entera 1L", 3500.0, 20, categorias[0]));
        inventario.agregarProducto(new Producto(102, "Jamón Premium", 8500.0, 15, categorias[1]));
        inventario.agregarProducto(new Producto(103, "Manzana Roja xU", 1200.0, 50, categorias[2]));
    }

    public void iniciar() {
        int opcion;

        // Bucle do-while interactivo
        do {
            System.out.println("\n=================================");
            System.out.println("   SISTEMA DE SUPERMERCADO       ");
            System.out.println("=================================");
            System.out.println("1. Agregar producto");
            System.out.println("2. Buscar producto");
            System.out.println("3. Eliminar producto");
            System.out.println("4. Listar productos");
            System.out.println("5. Actualizar stock");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpieza del búfer del Scanner importante para mezclar números y textos

            Utilidades.limpiarConsola();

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
                    System.out.println("Gracias por usar el software del Supermercado. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }

        } while (opcion != 0);
    }

private void agregarProducto() {
    System.out.println("--- AGREGAR NUEVO PRODUCTO ---");
    
    System.out.print("¿Desea asignar un ID manual? (1: Sí / 2: Generar Aleatorio): ");
    int tipoId = scanner.nextInt();
    
    int id;
    // Condicional básico e ideal para principiantes
    if (tipoId == 1) {
        System.out.print("Ingrese ID numérico: ");
        id = scanner.nextInt();
    } else {
        id = Utilidades.generarIdAleatorio();
        System.out.println("ID asignado automáticamente por el sistema: " + id);
    }
    scanner.nextLine(); // Limpiar el búfer del Scanner

    System.out.print("Nombre del producto: ");
    String nombre = scanner.nextLine();

    System.out.print("Precio (ej. 3500.50): ");
    double precio = scanner.nextDouble();

    System.out.print("Cantidad en stock inicial: ");
    int cantidad = scanner.nextInt();

    // Mostrar menú básico de categorías disponibles
    System.out.println("\nSeleccione la Categoría:");
    for (int i = 0; i < categorias.length; i++) {
        System.out.println((i + 1) + ". " + categorias[i].getNombre());
    }
    System.out.print("Selección: ");
    int catSeleccionada = scanner.nextInt();
    
    // Validación condicional simple de rango
    Categoria categoriaAsignada;
    if (catSeleccionada >= 1 && catSeleccionada <= categorias.length) {
        categoriaAsignada = categorias[catSeleccionada - 1];
    } else {
        System.out.println("Selección inválida. Se asignará la primera por defecto.");
        categoriaAsignada = categorias[0];
    }

    Producto nuevoProducto = new Producto(id, nombre, precio, cantidad, categoriaAsignada);
    inventario.agregarProducto(nuevoProducto);

    System.out.println("\n¡Producto \"" + nombre + "\" agregado con éxito!");
}

    private void buscarProducto() {
        System.out.print("Ingrese el ID del producto a buscar: ");
        int id = scanner.nextInt();

        Producto p = inventario.buscarProducto(id);

        if (p != null) {
            System.out.println("\n[Producto Encontrado]");
            System.out.println(p);
        } else {
            System.out.println("\nError: Producto no encontrado con el ID: " + id);
        }
    }

    private void eliminarProducto() {
        System.out.print("Ingrese el ID del producto a eliminar: ");
        int id = scanner.nextInt();

        if (inventario.eliminarProducto(id)) {
            System.out.println("\nEl producto fue eliminado correctamente.");
        } else {
            System.out.println("\nError: No se pudo eliminar. El producto no existe.");
        }
    }

    private void actualizarStock() {
        System.out.print("Ingrese el ID del producto para modificar stock: ");
        int id = scanner.nextInt();

        Producto p = inventario.buscarProducto(id);

        if (p != null) {
            System.out.println("Stock actual: " + p.getCantidad());
            System.out.print("Ingrese la nueva cantidad: ");
            int nuevaCantidad = scanner.nextInt();

            inventario.actualizarStock(id, nuevaCantidad);
            System.out.println("\nStock actualizado de forma exitosa.");
        } else {
            System.out.println("\nError: El producto especificado no existe.");
        }
    }
}