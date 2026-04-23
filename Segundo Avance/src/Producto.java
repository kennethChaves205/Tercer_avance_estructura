import java.util.ArrayList;

/**
 * Clase de entidad que representa un producto del inventario.
 * Almacena datos básicos y una lista de rutas de imágenes.
 */

public class Producto {

    // Atributos
    private String nombre;
    private double precio;
    private String categoria;
    private String fechaVencimiento;
    private int cantidad;
    private ArrayList<String> listaImagenes;

    // Constructor
    public Producto(String pNombre, double pPrecio, String pCategoria, String pFechaVencimiento, int pCantidad) {
        nombre = pNombre;
        precio = pPrecio;
        categoria = pCategoria;
        fechaVencimiento = pFechaVencimiento;
        cantidad = pCantidad;
        listaImagenes = new ArrayList<String>();
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public int getCantidad() {
        return cantidad;
    }

    public ArrayList<String> getListaImagenes() {
        return listaImagenes;
    }

    // Setters
    public void setNombre(String nuevoNombre) {
        nombre = nuevoNombre;
    }

    public void setPrecio(double nuevoPrecio) {
        precio = nuevoPrecio;
    }

    public void setCategoria(String nuevaCategoria) {
        categoria = nuevaCategoria;
    }

    public void setFechaVencimiento(String nuevaFecha) {
        fechaVencimiento = nuevaFecha;
    }

    public void setCantidad(int nuevaCantidad) {
        cantidad = nuevaCantidad;
    }

    public void agregarImagen(String rutaImagen) {
        listaImagenes.add(rutaImagen);
    }

    public double calcularCostoTotal() {
        return precio * cantidad;
    }

    public String toString() {

        String info = "\nNombre: " + nombre +
                "\nPrecio: " + precio +
                "\nCategoria: " + categoria +
                "\nCantidad: " + cantidad;

        if (fechaVencimiento != null) {
            info = info + "\nFecha de vencimiento: " + fechaVencimiento;
        }

        info = info + "\nImagenes: " + listaImagenes;

        return info;
    }
}