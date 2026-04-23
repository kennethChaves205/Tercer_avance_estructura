public class ArbolProductos {

    private NodoArbolProducto raiz;

    public ArbolProductos() {
        raiz = null;
    }

    public void insertar(Producto producto) {
        raiz = insertarRec(raiz, producto);
    }

    private NodoArbolProducto insertarRec(NodoArbolProducto actual, Producto producto) {

        if (actual == null) {
            return new NodoArbolProducto(producto);
        }

        if (producto.getNombre().compareTo(actual.producto.getNombre()) < 0) {
            actual.izquierdo = insertarRec(actual.izquierdo, producto);
        } else {
            actual.derecho = insertarRec(actual.derecho, producto);
        }

        return actual;
    }

    public Producto buscar(String nombre) {
        return buscarRec(raiz, nombre);
    }

    private Producto buscarRec(NodoArbolProducto actual, String nombre) {

        if (actual == null) {
            return null;
        }

        if (nombre.equals(actual.producto.getNombre())) {
            return actual.producto;
        }

        if (nombre.compareTo(actual.producto.getNombre()) < 0) {
            return buscarRec(actual.izquierdo, nombre);
        } else {
            return buscarRec(actual.derecho, nombre);
        }
    }

    public void mostrarInventario() {
        mostrarRec(raiz);
    }

    private void mostrarRec(NodoArbolProducto nodo) {

        if (nodo != null) {

            mostrarRec(nodo.izquierdo);

            System.out.println(nodo.producto);

            mostrarRec(nodo.derecho);
        }
    }
}