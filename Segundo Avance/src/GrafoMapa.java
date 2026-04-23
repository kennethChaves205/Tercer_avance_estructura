import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class GrafoMapa {

    private NodoGrafo cabeza;   // primer vértice de la lista enlazada de vértices


    // Constructor — carga el mapa base de ubicaciones

    public GrafoMapa() {
        cabeza = null;
        cargarMapaBase();
    }


    // cargarMapaBase — vértices y aristas predefinidos al arrancar el programa

    private void cargarMapaBase() {
        // Vértices del mapa base
        agregarVertice(new Ubicacion("Tienda Central"));
        agregarVertice(new Ubicacion("Barrio Amon"));
        agregarVertice(new Ubicacion("Barrio Escalante"));
        agregarVertice(new Ubicacion("Curridabat"));
        agregarVertice(new Ubicacion("San Pedro"));
        agregarVertice(new Ubicacion("Desamparados"));
        agregarVertice(new Ubicacion("Hatillo"));
        agregarVertice(new Ubicacion("La Sabana"));

        // Aristas (distancias en km, bidireccionales)
        agregarArista("Tienda Central", "Barrio Amon",      1.2);
        agregarArista("Tienda Central", "Barrio Escalante", 1.8);
        agregarArista("Tienda Central", "La Sabana",        2.5);
        agregarArista("Tienda Central", "Hatillo",          3.0);
        agregarArista("Barrio Amon",    "San Pedro",        3.5);
        agregarArista("Barrio Escalante","San Pedro",       2.0);
        agregarArista("San Pedro",      "Curridabat",       4.0);
        agregarArista("San Pedro",      "Desamparados",     5.5);
        agregarArista("Curridabat",     "Desamparados",     3.8);
        agregarArista("Hatillo",        "Desamparados",     2.2);
        agregarArista("La Sabana",      "Hatillo",          2.8);
    }


    // agregarVertice — inserta una nueva ubicación si no existe ya


    public boolean agregarVertice(Ubicacion ubicacion) {
        if (buscarNodo(ubicacion.getNombre()) != null) {
            System.out.println("[!] La ubicación '" + ubicacion.getNombre() + "' ya existe.");
            return false;
        }
        NodoGrafo nuevo = new NodoGrafo(ubicacion);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        return true;
    }

    // agregarArista — conecta dos vértices existentes con un peso dado


    public boolean agregarArista(String nombreOrigen, String nombreDestino, double peso) {
        NodoGrafo nOrigen  = buscarNodo(nombreOrigen);
        NodoGrafo nDestino = buscarNodo(nombreDestino);

        if (nOrigen == null) {
            System.out.println("[!] Vértice origen '" + nombreOrigen + "' no existe.");
            return false;
        }
        if (nDestino == null) {
            System.out.println("[!] Vértice destino '" + nombreDestino + "' no existe.");
            return false;
        }

        // Grafo no dirigido → se agrega en ambas listas
        agregarAristaEnNodo(nOrigen,  nDestino.ubicacion,  peso);
        agregarAristaEnNodo(nDestino, nOrigen.ubicacion,   peso);
        return true;
    }

    private void agregarAristaEnNodo(NodoGrafo nodo, Ubicacion destino, double peso) {
        Arista nueva = new Arista(destino, peso);
        nueva.setSiguiente(nodo.listaAristas);
        nodo.listaAristas = nueva;
    }


    // buscarNodo — retorna el NodoGrafo con ese nombre, o null


    private NodoGrafo buscarNodo(String nombre) {
        NodoGrafo actual = cabeza;
        while (actual != null) {
            if (actual.ubicacion.getNombre().equalsIgnoreCase(nombre)) {
                return actual;
            }
            actual = actual.siguiente;
        }
        return null;
    }


    // existeUbicacion — comprueba si un nombre de vértice existe


    public boolean existeUbicacion(String nombre) {
        return buscarNodo(nombre) != null;
    }


    // estaConectado — BFS para verificar conectividad entre dos vértices
    // Retorna true si existe al menos un camino entre origen y destino.


    public boolean estaConectado(String nombreOrigen, String nombreDestino) {
        NodoGrafo nOrigen = buscarNodo(nombreOrigen);
        if (nOrigen == null) return false;

        // Lista de visitados (sin usar HashSet para mantener estructuras propias)
        ArrayList<String> visitados = new ArrayList<>();
        ArrayList<String> cola = new ArrayList<>();

        cola.add(nombreOrigen);
        visitados.add(nombreOrigen);

        while (!cola.isEmpty()) {
            String actual = cola.remove(0);

            if (actual.equalsIgnoreCase(nombreDestino)) return true;

            NodoGrafo nActual = buscarNodo(actual);
            if (nActual == null) continue;

            Arista arista = nActual.listaAristas;
            while (arista != null) {
                String vecino = arista.getDestino().getNombre();
                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    cola.add(vecino);
                }
                arista = arista.getSiguiente();
            }
        }
        return false;
    }

    public ResultadoDijkstra dijkstra(String nombreOrigen, String nombreDestino) {

        // Recolectar todos los vértices en un arreglo para indexarlos
        ArrayList<NodoGrafo> vertices = obtenerTodosLosVertices();
        int n = vertices.size();

        if (n == 0) return null;

        int idxOrigen  = indexOf(vertices, nombreOrigen);
        int idxDestino = indexOf(vertices, nombreDestino);

        if (idxOrigen == -1 || idxDestino == -1) return null;

        double[] distancia  = new double[n];
        int[]    previo     = new int[n];
        boolean[] visitado  = new boolean[n];

        for (int i = 0; i < n; i++) {
            distancia[i] = Double.MAX_VALUE;
            previo[i]    = -1;
        }
        distancia[idxOrigen] = 0.0;


        for (int iter = 0; iter < n; iter++) {


            int u = -1;
            double minDist = Double.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                if (!visitado[i] && distancia[i] < minDist) {
                    minDist = distancia[i];
                    u = i;
                }
            }

            if (u == -1) break;           // grafo desconectado
            visitado[u] = true;

            // Relajar aristas del vértice u
            Arista arista = vertices.get(u).listaAristas;
            while (arista != null) {
                int v = indexOf(vertices, arista.getDestino().getNombre());
                if (v != -1 && !visitado[v]) {
                    double nuevaDist = distancia[u] + arista.getPeso();
                    if (nuevaDist < distancia[v]) {
                        distancia[v] = nuevaDist;
                        previo[v]    = u;
                    }
                }
                arista = arista.getSiguiente();
            }
        }


        if (distancia[idxDestino] == Double.MAX_VALUE) return null;


        ArrayList<String> camino = new ArrayList<>();
        int actual = idxDestino;
        while (actual != -1) {
            camino.add(0, vertices.get(actual).ubicacion.getNombre());
            actual = previo[actual];
        }

        return new ResultadoDijkstra(camino, distancia[idxDestino]);
    }


    // Métodos auxiliares


    private ArrayList<NodoGrafo> obtenerTodosLosVertices() {
        ArrayList<NodoGrafo> lista = new ArrayList<>();
        NodoGrafo actual = cabeza;
        while (actual != null) {
            lista.add(actual);
            actual = actual.siguiente;
        }
        return lista;
    }

    private int indexOf(ArrayList<NodoGrafo> lista, String nombre) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).ubicacion.getNombre().equalsIgnoreCase(nombre)) return i;
        }
        return -1;
    }


    // mostrarMapa — imprime vértices y sus conexiones


    public void mostrarMapa() {
        System.out.println("\n╔══════════════════════════════════════════════════╗");
        System.out.println("║              MAPA DE UBICACIONES                ║");
        System.out.println("╠══════════════════════════════════════════════════╣");

        NodoGrafo actual = cabeza;
        if (actual == null) {
            System.out.println("║  (sin vértices)                                  ║");
        }
        while (actual != null) {
            System.out.println("║  [" + actual.ubicacion.getNombre() + "]");
            Arista a = actual.listaAristas;
            if (a == null) {
                System.out.println("║      (sin conexiones)");
            }
            while (a != null) {
                System.out.printf("║      --> %-25s  %.1f km%n",
                        a.getDestino().getNombre(), a.getPeso());
                a = a.getSiguiente();
            }
            actual = actual.siguiente;
        }
        System.out.println("╚══════════════════════════════════════════════════╝\n");
    }
}