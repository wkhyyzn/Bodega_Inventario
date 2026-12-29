import java.util.Locale;

public class Producto {
    private final int codigo;
    private String nombre;
    private double precio;
    private int stock;

    public Producto(int codigo, String nombre, double precio, int stock) {
        validarCodigo(codigo);
        this.codigo = codigo;
        validarNombre(nombre);
        this.nombre = nombre;
        validarPrecio(precio);
        this.precio = precio;
        validarStock(stock);
        this.stock = stock;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        validarNombre(nombre);
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        validarPrecio(precio);
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        validarStock(stock);
        this.stock = stock;
    }

    private void validarCodigo(int codigo) {
        if (codigo <= 0) throw new IllegalArgumentException("El codigo debe ser mayor a 0: " + codigo);
    }

    private void validarPrecio(double precio) {
        if (precio <= 0) throw new IllegalArgumentException("El precio debe ser mayor a 0: " + precio);
    }

    private void validarNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("El nombre no puede estar vacío");
    }

    private void validarStock(int stock) {
        if (stock < 0) throw new IllegalArgumentException("El stock no puede ser negativo: " + stock);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "[%d] %s - S/ %.2f (stock: %d)", codigo, nombre, precio, stock);
    }

    public boolean hayStock() {
        return stock > 0;
    }

    public boolean stockBajo() {
        return stock < 5;
    }

    public void reponerStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a reponer debe ser mayor a 0");
        }
        this.stock = cantidad + getStock();
    }

    public void descontarStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }
        if (cantidad > getStock()) {
            throw new StockInsuficienteException("Stock insuficiente. Disponible: " + getStock());
        }
        this.stock = getStock() - cantidad;
    }
}

