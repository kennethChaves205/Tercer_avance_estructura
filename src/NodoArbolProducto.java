public class NodoArbolProducto {

    Producto producto;
    NodoArbolProducto izquierdo;
    NodoArbolProducto derecho;

    public NodoArbolProducto(Producto producto) {
        this.producto = producto;
        izquierdo = null;
        derecho = null;
    }

    public Producto getProducto() {
        return producto;
    }
}