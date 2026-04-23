
public class Cliente {

    private String nombre;
    private int prioridad;
    private ListaProductos carrito;
    private Ubicacion ubicacion;

    public Cliente(String nombre, int prioridad, Ubicacion ubicacion) {
        this.nombre    = nombre;
        this.prioridad = prioridad;
        this.ubicacion = ubicacion;
        carrito = new ListaProductos();
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public ListaProductos getCarrito() {
        return carrito;
    }

    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
    }

    @Override
    public String toString() {
        return "Cliente: " + nombre +
                " | Prioridad: " + prioridad +
                " | Ubicación: " + (ubicacion != null ? ubicacion.getNombre() : "N/A");
    }
}