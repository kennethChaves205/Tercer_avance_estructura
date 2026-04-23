public class NodoProducto {

    // Atributos
    private Producto producto;
    private NodoProducto siguiente;

    // Constructor
    public NodoProducto(Producto pProducto) {
        producto = pProducto;
        siguiente = null;
    }

    // Getters
    public Producto getProducto() {
        return producto;
    }

    public NodoProducto getSiguiente() {
        return siguiente;
    }

    // Setters
    public void setProducto(Producto nuevoProducto) {
        producto = nuevoProducto;
    }

    public void setSiguiente(NodoProducto nuevoSiguiente) {
        siguiente = nuevoSiguiente;
    }

    public String toString() {
        return producto.toString();
    }
}