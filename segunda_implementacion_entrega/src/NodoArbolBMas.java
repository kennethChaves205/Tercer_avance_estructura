import java.util.ArrayList;
import java.util.List;

public class NodoArbolBMas {

    // Atributos.
    private boolean esHoja;
    private List<Integer> llaves;
    private List<NodoArbolBMas> hijos; // Vacía si es una hoja.
    private ArrayList<String> datos;   // Debe ser null si es un nodo interno.
    private NodoArbolBMas siguiente;   // Debe ser null si es un nodo interno.

    // Métodos.
    // Constructor.
    public NodoArbolBMas(boolean esHoja) {
        this.esHoja = esHoja;
        this.llaves = new ArrayList<>();
        this.hijos = new ArrayList<>();
        this.datos = esHoja ? new ArrayList<>() : null;
        this.siguiente = null;
    }

    // Getters.
    public boolean esHoja() {
        return esHoja;
    }

    public List<Integer> getLlaves() {
        return llaves;
    }

    public List<NodoArbolBMas> getHijos() {
        return hijos;
    }

    public ArrayList<String> getDatos() {
        return datos;
    }

    public NodoArbolBMas getSiguiente() {
        return siguiente;
    }

    // Setters.
    public void setLlaves(List<Integer> llaves) {
        this.llaves = llaves;
    }

    public void setHijos(List<NodoArbolBMas> hijos) {
        this.hijos = hijos;
    }

    public void setDatos(ArrayList<String> datos) {
        this.datos = datos;
    }

    public void setSiguiente(NodoArbolBMas siguiente) {
        this.siguiente = siguiente;
    }
}
