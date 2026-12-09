//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Producto p = new Producto(1, "Arroz", -5, 3);
        p.setPrecio(-6);
        System.out.println(p.getPrecio());
    }
}