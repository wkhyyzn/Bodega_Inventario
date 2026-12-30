import java.util.ArrayList;

public interface ProductoRepository {

    boolean agregar(Producto producto);
    boolean eliminar(Producto producto);
    Producto buscarPorCodigo(int codigo);
    ArrayList<Producto> listar();
}
