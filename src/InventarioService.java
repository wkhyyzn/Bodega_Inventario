import java.util.ArrayList;

public class InventarioService {

    private final ArrayList<Producto> productos = new ArrayList<>();

    private final ArrayList<Venta> ventas = new ArrayList<>();

    public Producto buscarPorCodigo(int codigo) {
        for (Producto p : productos) {
            if (p.getCodigo() == codigo) {
                return p;
            }
        }
        return null;
    }

    public boolean agregar(Producto producto) {
        if (existe(producto.getCodigo())) {
            return false;
        }
        productos.add(producto);
        return true;
    }

    public boolean existe(int codigo) {
        return buscarPorCodigo(codigo) != null;
    }

    public ArrayList<Producto> listar() {
        return new ArrayList<>(productos);
    }

    public boolean eliminar(int codigo){
        Producto producto = buscarPorCodigo(codigo);
        if (producto == null){
            return false;
        }
        productos.remove(producto);
        return true;
    }

    public boolean reponerStock(int codigo, int cantidad){
        Producto producto = buscarPorCodigo(codigo);
        if (producto == null){
            return false;
        }
        producto.reponerStock(cantidad);
        return true;
    }

    public Venta vender(int codigo, int cantidad) {
        Producto producto = buscarPorCodigo(codigo);
        if (producto == null) {
            return null;
        }
        producto.descontarStock(cantidad);
        Venta venta = new Venta(producto, cantidad);
        ventas.add(venta);
        return venta;
    }

    public ArrayList<Venta> listarVentas(){
        return new ArrayList<>(ventas);
    }

    public double calcularTotalVendido (){
        double suma = 0;
        for (Venta v : ventas){
            suma += v.getTotal();
        }
        return suma;
    }
}