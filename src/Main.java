import java.util.Scanner;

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
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Ingrese codigo del producto: ");
                    int codigo = sc.nextInt();
                    System.out.println("Ingrese nombre del producto: ");
                    String nombre = sc.next();
                    System.out.println("Ingrese precio del producto: ");
                    double precio = sc.nextDouble();
                    System.out.println("Ingrese stock del producto: ");
                    int stock = sc.nextInt();

                    if (inventario.agregar(new Producto(codigo, nombre, precio, stock))) {
                        System.out.println("Se agrego el producto!");
                    } else System.out.println("Ya existe un producto con ese codigo");
                    break;
                case 2:
                    System.out.println("Ingrese el codigo a buscar: ");
                    codigo = sc.nextInt();
                    if (inventario.existe(codigo)){
                        System.out.println(inventario.buscarPorCodigo(codigo).toString());
                    }else System.out.println("No se encontró un producto con ese código");
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Opcion invalida!");
            }


        } while (opcion != 3);
        System.out.println("Cerrando programa..");
    }
}