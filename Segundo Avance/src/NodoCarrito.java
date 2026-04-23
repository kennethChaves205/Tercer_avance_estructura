public class NodoCarrito {

    private Producto producto;
    private NodoCarrito siguiente;

    public NodoCarrito(Producto producto) {
        this.producto = producto;
        this.siguiente = null;
    }

    public Producto getProducto() {
        return producto;
    }

    public NodoCarrito getSiguiente() {
        return siguiente;
    }

    public void setSiguiente (NodoCarrito siguiente) {
        this.siguiente = siguiente;
    }
}


