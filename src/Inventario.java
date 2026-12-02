import java.util.Arrays;
// Guarda los productos en un arreglo mientras el programa está abierto.
public class Inventario {
    private Producto[] productos = new Producto[0];
    // Copia los productos anteriores con Arrays.copy0f y deja un espacio para el nuevo.
    public void registrar(Producto producto) {

        productos = Arrays.copyOf(productos, productos.length + 1);
        productos[productos.length - 1] = producto;
    }

    public int getTotalProductos() {
        return productos.length;
    }
    // Devuelve el producto de la posición indicada por indice.
    public Producto getProducto(int indice) {
        return productos[indice];
    }
}