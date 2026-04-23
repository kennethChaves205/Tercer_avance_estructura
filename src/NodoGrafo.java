
public class NodoGrafo {

    Ubicacion ubicacion;
    Arista listaAristas;   // lista enlazada de aristas salientes
    NodoGrafo siguiente;   // siguiente vértice en el grafo

    public NodoGrafo(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
        this.listaAristas = null;
        this.siguiente = null;
    }
}