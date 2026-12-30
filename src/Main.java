import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {

        InventarioService inventario = new InventarioService(new ProductoRepositoryMemoria());
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("===== BODEGA =====");
            System.out.println("1. Agregar producto");
            System.out.println("2. Buscar producto");
            System.out.println("3. Listar productos");
            System.out.println("4. Eliminar producto");
            System.out.println("5. Reponer stock de producto");
            System.out.println("6. Vender producto");
            System.out.println("7. Listar ventas");
            System.out.println("8. Salir");
            System.out.println("Elige una opción:");

            try {
                opcion = sc.nextInt();
            } catch (InputMismatchException e) {
                opcion = -1;
                sc.nextLine();
            }

            switch (opcion) {
                case 1:
                    agregarProducto(sc, inventario);
                    break;
                case 2:
                    buscarProducto(sc, inventario);
                    break;
                case 3:
                    listarProductos(inventario);
                    break;
                case 4:
                    eliminarProducto(sc, inventario);
                    break;
                case 5:
                    reponerStock(sc, inventario);
                    break;
                case 6:
                    venderProducto(sc, inventario);
                    break;
                case 7:
                    reporteVentas(inventario);
                    break;
                case 8:
                    break;
                default:
                    System.out.println("Error: La opcion debe ser un numero (1/8)");

            }


        } while (opcion != 8);
        System.out.println("Cerrando programa..");
    }

    private static void agregarProducto(Scanner sc, InventarioService inventario) {
        try {
            System.out.println("Ingrese codigo del producto: ");
            int codigo = sc.nextInt();
            sc.nextLine();
            System.out.println("Ingrese nombre del producto: ");
            String nombre = sc.nextLine();
            System.out.println("Ingrese precio del producto: ");
            double precio = sc.nextDouble();
            System.out.println("Ingrese stock del producto: ");
            int stock = sc.nextInt();

            if (inventario.agregar(new Producto(codigo, nombre, precio, stock))) {
                System.out.println("Se agrego el producto!");
            } else System.out.println("Ya existe un producto con ese codigo");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error: el código, el precio y el stock deben ser números");
            sc.nextLine();
        }
    }

    private static void buscarProducto(Scanner sc, InventarioService inventario) {
        try {
            System.out.println("Ingrese el codigo a buscar: ");
            int codigo = sc.nextInt();
            if (inventario.existe(codigo)) {
                System.out.println(inventario.buscarPorCodigo(codigo).toString());
            } else System.out.println("No se encontró un producto con ese código");
        } catch (InputMismatchException e) {
            System.out.println("Error: El código debe ser un número!");
            sc.nextLine();
        }
    }

    private static void listarProductos(InventarioService inventario) {
        ArrayList<Producto> listaProductos = inventario.listar();
        if (listaProductos.isEmpty()) {
            System.out.println("No hay productos registrados!");
        } else {
            System.out.println("===== INVENTARIO =====");
            for (Producto p : listaProductos) {
                System.out.println(p);
            }
            System.out.println("Total: " + listaProductos.size() + " productos");
        }
    }

    private static void eliminarProducto(Scanner sc, InventarioService inventario) {
        try {
            System.out.println("Ingrese el codigo del producto a eliminar: ");
            int codigo = sc.nextInt();
            if (inventario.eliminar(codigo)) {
                System.out.println("Se elimino el producto");
            } else System.out.println("No se encontró un producto con ese código");
        } catch (InputMismatchException e) {
            System.out.println("Error: El código debe ser un número!");
            sc.nextLine();
        }
    }

    private static void reponerStock(Scanner sc, InventarioService inventario) {
        try {
            System.out.println("Ingrese el codigo del producto a reponer stock: ");
            int codigo = sc.nextInt();
            System.out.println("Ingrese el stock a reponer: ");
            int cantidad = sc.nextInt();
            if (inventario.reponerStock(codigo, cantidad)) {
                System.out.println("Stock actualizado!");
                System.out.println(inventario.buscarPorCodigo(codigo).toString());
            } else System.out.println("No se encontró un producto con ese código");
        } catch (InputMismatchException e) {
            System.out.println("Error: El código y la cantidad deben ser números");
            sc.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void venderProducto(Scanner sc, InventarioService inventario) {
        try {
            System.out.println("Ingrese el codigo del producto a vender: ");
            int codigo = sc.nextInt();
            System.out.println("Ingrese la cantidad a vender: ");
            int cantidad = sc.nextInt();
            Venta venta = inventario.vender(codigo, cantidad);
            if (venta == null) {
                System.out.println("No se encontro producto con ese codigo");
            } else{
                System.out.println("Venta registrada: " + venta);
                Producto producto = venta.getProducto();
                if (producto.stockBajo()) {
                    System.out.println("Atención: quedan " + producto.getStock() + " unidades de " + producto.getNombre());
                }

            }

        } catch (InputMismatchException e) {
            System.out.println("Error: El código y la cantidad deben ser números");
            sc.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (StockInsuficienteException e){
            System.out.println("No se pudo vender: " + e.getMessage());
        }
    }

    private static void reporteVentas(InventarioService inventario){
        ArrayList<Venta> ventas = inventario.listarVentas();
        if (ventas.isEmpty()){
            System.out.println("No hay ventas registradas");
        }else{
            System.out.println("===== REPORTE DE VENTAS =====");
            for (Venta v : ventas){
                System.out.println(v);
            }
            System.out.println("Total de ventas: " + ventas.size());
            System.out.println(String.format(Locale.US, "Total vendido: S/ %.2f", inventario.calcularTotalVendido()));
        }
    }
}