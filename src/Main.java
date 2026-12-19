import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {

        InventarioService inventario = new InventarioService();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("===== BODEGA =====");
            System.out.println("1. Agregar producto");
            System.out.println("2. Buscar producto");
            System.out.println("3. Salir");
            System.out.println("Elige una opción:");

            try {
                opcion = sc.nextInt();
            } catch (InputMismatchException e) {
                opcion = -1;
                sc.nextLine();
            }

            switch (opcion) {
                case 1:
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
                        System.out.println("Ingrese un numero de producto valido!");
                        sc.nextLine();
                    }
                    break;
                case 2:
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
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Error: La opcion debe ser un numero (1/3)");

            }


        } while (opcion != 3);
        System.out.println("Cerrando programa..");
    }
}