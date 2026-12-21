import java.util.Locale;

public class Venta {
    private final Producto producto;
    private final int cantidad;
    private final double total;

    public Venta(Producto producto, int cantidad) {
        validarProducto(producto);
        this.producto = producto;
        validarCantidad(cantidad);
        this.cantidad = cantidad;
        this.total = producto.getPrecio() * cantidad;;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return String.format(Locale.US,"%s x %d = S/ %.2f", producto.getNombre(), cantidad, total);
    }

    private void validarProducto(Producto producto){
        if (producto == null) throw new IllegalArgumentException("Producto invalido");
    }

    private void validarCantidad(int cantidad){
        if (cantidad <= 0)throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
    }

}
