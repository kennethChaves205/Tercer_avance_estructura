
public class Arista {

    private Ubicacion destino;
    private double peso;
    private Arista siguiente;

    public Arista(Ubicacion destino, double peso) {
        this.destino = destino;
        this.peso = peso;
        this.siguiente = null;
    }

    public Ubicacion getDestino() {
        return destino;
    }

    public double getPeso() {
        return peso;
    }

    public Arista getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Arista siguiente) {
        this.siguiente = siguiente;
    }
}