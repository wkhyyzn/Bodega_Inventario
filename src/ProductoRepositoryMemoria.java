import java.util.ArrayList;

public class ProductoRepositoryMemoria  implements ProductoRepository{

    private final ArrayList<Producto> productos = new ArrayList<>();

    @Override
    public boolean agregar(Producto producto) {
        return productos.add(producto);
    }

    @Override
    public boolean eliminar(Producto producto) {
        return productos.remove(producto);
    }

    @Override
    public Producto buscarPorCodigo(int codigo) {
        for (Producto p : productos) {
            if (p.getCodigo() == codigo) {
                return p;
            }
        }
        return null;
    }

    @Override
    public ArrayList<Producto> listar() {
        return new ArrayList<>(productos);
    }
}
