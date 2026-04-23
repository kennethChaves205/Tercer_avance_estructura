import java.util.ArrayList;


public class ResultadoDijkstra {

    private ArrayList<String> camino;
    private double distanciaTotal;

    public ResultadoDijkstra(ArrayList<String> camino, double distanciaTotal) {
        this.camino = camino;
        this.distanciaTotal = distanciaTotal;
    }

    public ArrayList<String> getCamino() {
        return camino;
    }

    public double getDistanciaTotal() {
        return distanciaTotal;
    }


    public void imprimir() {
        System.out.println("\n┌─────────────────────────────────────────────────┐");
        System.out.println("│          CAMINO ÓPTIMO DE ENTREGA               │");
        System.out.println("├─────────────────────────────────────────────────┤");
        System.out.print("│  Ruta: ");
        for (int i = 0; i < camino.size(); i++) {
            System.out.print(camino.get(i));
            if (i < camino.size() - 1) System.out.print(" → ");
        }
        System.out.println();
        System.out.printf("│  Distancia total: %.2f km%n", distanciaTotal);
        System.out.println("└─────────────────────────────────────────────────┘\n");
    }
}