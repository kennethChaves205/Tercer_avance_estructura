public class Carrito {
    private NodoCarrito primero;

    public  Carrito () {
        primero = null ;

    }
    public boolean estaVacio () {
        return primero == null;
    }

    public void agregarProducto (Producto producto) {
        NodoCarrito nuevo = new NodoCarrito(producto);

        if (estaVacio()) {
            primero = nuevo;
            return;
        }
        NodoCarrito temp = primero;

    }

    public void mostarCarrito() {
        
    }

    public double calcularTotal() {
        double total = 0;
        NodoCarrito temp = primero;

        while (temp != null) {
            total+= temp.getProducto().calcularCostoTotal();

            temp = temp.getSiguiente();
        }
        return total;
    }

    public void mostrarCarrito() {
    }
}
