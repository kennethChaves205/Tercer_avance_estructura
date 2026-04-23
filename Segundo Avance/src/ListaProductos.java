public class ListaProductos {

    /**
     * Estructura de datos: Lista Enlazada Simple.
     * Gestiona la colección de productos y genera reportes de costos.
     */

    private NodoProducto primero;

    // Constructor: inicia la lista vacía
    public ListaProductos() {
        primero = null;
    }

    public NodoProducto getPrimero() {
        return primero;
    }

    public void setPrimero(NodoProducto nuevoPrimero) {
        primero = nuevoPrimero;
    }

    private boolean estaVacia() {
        return primero == null;
    }

    // Inserta un nuevo producto al inicio de la lista
    public void insertarInicio(Producto producto) {
        NodoProducto nodoInsertar = new NodoProducto(producto);
        nodoInsertar.setSiguiente(primero);
        setPrimero(nodoInsertar);
    }

    // Inserta un nuevo producto al final de la lista
    public void insertarFinal(Producto producto) {

        NodoProducto nodoInsertar = new NodoProducto(producto);

        if (estaVacia()) {
            setPrimero(nodoInsertar);
            return;
        }

        NodoProducto temp = primero;

        while (temp.getSiguiente() != null) {
            temp = temp.getSiguiente();
        }

        temp.setSiguiente(nodoInsertar);
    }

    // Busca un producto por nombre dentro de la lista
    public NodoProducto buscar(String nombre) {

        if (estaVacia()) {
            System.out.println("La lista esta vacia");
            return null;
        }

        NodoProducto temp = primero;

        while (temp != null && !temp.getProducto().getNombre().equals(nombre)) {
            temp = temp.getSiguiente();
        }

        if (temp == null) {
            System.out.println("El producto no se encontro en la lista");
        } else {
            System.out.println("El producto se encontro en la lista");
        }

        return temp;
    }

    // Elimina un producto según su nombre
    public NodoProducto eliminar(String nombre) {

        if (estaVacia()) {
            System.out.println("La lista esta vacia");
            return null;
        }

        NodoProducto temp = primero;
        NodoProducto anteriorTemp = null;

        // Se localiza el nodo a eliminar
        while (temp != null && !temp.getProducto().getNombre().equals(nombre)) {
            anteriorTemp = temp;
            temp = temp.getSiguiente();
        }

        if (temp == null) {
            System.out.println("El producto no se encontro en la lista");
            return null;
        }

        // Ajuste de referencias según la posición del nodo
        if (anteriorTemp == null) {
            primero = temp.getSiguiente();
        } else {
            anteriorTemp.setSiguiente(temp.getSiguiente());
        }

        System.out.println("El producto se elimino correctamente");
        return temp;
    }

    // Muestra todos los productos almacenados en la lista
    public void mostrarLista() {

        if (estaVacia()) {
            System.out.println("La lista esta vacia");
            return;
        }

        NodoProducto temp = primero;

        while (temp != null) {
            System.out.println(temp);
            temp = temp.getSiguiente();
        }
    }

    // Recorre la lista y calcula el costo total por producto y el acumulado general
    public void imprimirReporteCostos() {

        if (estaVacia()) {
            System.out.println("La lista esta vacia");
            return;
        }

        NodoProducto temp = primero;
        double totalGeneral = 0;

        while (temp != null) {

            double costoProducto = temp.getProducto().calcularCostoTotal();

            System.out.println("Producto: " + temp.getProducto().getNombre());
            System.out.println("Costo total: " + costoProducto);
            System.out.println("-------------------------");

            totalGeneral = totalGeneral + costoProducto;

            temp = temp.getSiguiente();
        }

        System.out.println("Costo total acumulado del inventario: " + totalGeneral);
    }

    // Modifica los datos de un producto existente
    public boolean modificar(String nombreBuscar, String nuevoNombre, double nuevoPrecio,
                             String nuevaCategoria, String nuevaFecha, int nuevaCantidad) {

        if (estaVacia()) {
            System.out.println("La lista esta vacia");
            return false;
        }

        NodoProducto temp = primero;

        while (temp != null && !temp.getProducto().getNombre().equals(nombreBuscar)) {
            temp = temp.getSiguiente();
        }

        if (temp == null) {
            System.out.println("El producto no se encontro en la lista");
            return false;
        }

        temp.getProducto().setNombre(nuevoNombre);
        temp.getProducto().setPrecio(nuevoPrecio);
        temp.getProducto().setCategoria(nuevaCategoria);
        temp.getProducto().setFechaVencimiento(nuevaFecha);
        temp.getProducto().setCantidad(nuevaCantidad);

        System.out.println("Producto modificado correctamente");
        System.out.println(temp);

        return true;
    }

    // Agrega una nueva ruta de imagen al producto indicado
    public boolean agregarImagenProducto(String nombre, String rutaImagen) {

        NodoProducto nodo = buscar(nombre);

        if (nodo != null) {
            nodo.getProducto().agregarImagen(rutaImagen);
            System.out.println("Imagen agregada correctamente");
            return true;
        }

        return false;
    }
}