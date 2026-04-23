public class Tienda {

    private ArbolProductos inventario;
    private ColaClientes colaClientes;
    private GrafoMapa mapa;
    private Ubicacion ubicacion;

    public Tienda() {
        mapa = new GrafoMapa();
        inventario = new ArbolProductos();
        colaClientes = new ColaClientes(mapa);
        ubicacion = new Ubicacion("Tienda Central");
    }

    public ArbolProductos getInventario() {
        return inventario;
    }

    public ColaClientes getColaClientes() {
        return colaClientes;
    }

    public GrafoMapa getMapa() {
        return mapa;
    }

    public Ubicacion getUbicacion() {
        return ubicacion;
    }
}