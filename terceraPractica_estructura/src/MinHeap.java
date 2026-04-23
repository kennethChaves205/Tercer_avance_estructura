import java.util.ArrayList;

public class MinHeap {

    // Atributos
    private ArrayList<Integer> monticulo;

    // Constructor
    public MinHeap() {
        monticulo = new ArrayList<>();
    }

    // -------------------------------------------------------------------------
    // Métodos de acceso a índices
    // -------------------------------------------------------------------------

    private int indicePadre(int i) {
        return (i - 1) / 2;
    }

    private int indiceHijoIzquierdo(int i) {
        return 2 * i + 1;
    }

    private int indiceHijoDerecho(int i) {
        return 2 * i + 2;
    }

    private void intercambiar(int i, int j) {
        int temp = monticulo.get(i);
        monticulo.set(i, monticulo.get(j));
        monticulo.set(j, temp);
    }

    // -------------------------------------------------------------------------
    // upHeapify — sube el nodo hasta su posición correcta
    // -------------------------------------------------------------------------

    private void upHeapify(int i) {
        while (i > 0) {
            int padre = indicePadre(i);
            if (monticulo.get(i) < monticulo.get(padre)) {
                intercambiar(i, padre);
                i = padre;
            } else {
                break;
            }
        }
    }

    // -------------------------------------------------------------------------
    // downHeapify — baja el nodo hasta su posición correcta
    // -------------------------------------------------------------------------

    private void downHeapify(int i) {
        int tamanio = monticulo.size();
        while (true) {
            int hijoIzq = indiceHijoIzquierdo(i);
            int hijoDer = indiceHijoDerecho(i);
            int menor = i;

            if (hijoIzq < tamanio && monticulo.get(hijoIzq) < monticulo.get(menor)) {
                menor = hijoIzq;
            }
            if (hijoDer < tamanio && monticulo.get(hijoDer) < monticulo.get(menor)) {
                menor = hijoDer;
            }

            if (menor != i) {
                intercambiar(i, menor);
                i = menor;
            } else {
                break;
            }
        }
    }

    // -------------------------------------------------------------------------
    // insertar — agrega un elemento y restaura la propiedad del montículo
    // -------------------------------------------------------------------------

    public void insertar(int llave) {
        monticulo.add(llave);
        upHeapify(monticulo.size() - 1);
    }

    // -------------------------------------------------------------------------
    // eliminarMin — extrae y retorna la raíz (el mínimo)
    // -------------------------------------------------------------------------

    public int eliminarMin() {
        if (monticulo.isEmpty()) {
            throw new RuntimeException("El montículo está vacío.");
        }

        int min = monticulo.get(0);
        int ultimo = monticulo.remove(monticulo.size() - 1);

        if (!monticulo.isEmpty()) {
            monticulo.set(0, ultimo);
            downHeapify(0);
        }

        return min;
    }

    // -------------------------------------------------------------------------
    // peek — retorna la raíz sin eliminarla
    // -------------------------------------------------------------------------

    public int peek() {
        if (monticulo.isEmpty()) {
            throw new RuntimeException("El montículo está vacío.");
        }
        return monticulo.get(0);
    }

    // -------------------------------------------------------------------------
    // heapify — convierte un ArrayList desordenado en un montículo válido
    // -------------------------------------------------------------------------

    public void heapify(ArrayList<Integer> arreglo) {
        monticulo = new ArrayList<>(arreglo);
        // Se aplica downHeapify desde el último nodo interno hacia la raíz
        for (int i = (monticulo.size() / 2) - 1; i >= 0; i--) {
            downHeapify(i);
        }
    }

    // -------------------------------------------------------------------------
    // estaVacio — comprueba si el montículo está vacío
    // -------------------------------------------------------------------------

    public boolean estaVacio() {
        return monticulo.isEmpty();
    }

    // -------------------------------------------------------------------------
    // tamanio — retorna el número de elementos
    // -------------------------------------------------------------------------

    public int tamanio() {
        return monticulo.size();
    }

    // -------------------------------------------------------------------------
    // mostrar — imprime el contenido del montículo
    // -------------------------------------------------------------------------

    public void mostrar() {
        if (monticulo.isEmpty()) {
            System.out.println("El montículo está vacío.");
            return;
        }

        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║       Contenido del Montículo    ║");
        System.out.println("╠══════════════════════════════════╣");
        System.out.println("║  Índice  │  Valor  │  Padre      ║");
        System.out.println("╠══════════════════════════════════╣");

        for (int i = 0; i < monticulo.size(); i++) {
            String padre = (i == 0) ? "(raíz)" : String.valueOf(monticulo.get(indicePadre(i)));
            System.out.printf("║   [%2d]   │   %-5d │  %-8s  ║%n", i, monticulo.get(i), padre);
        }

        System.out.println("╚══════════════════════════════════╝");
        System.out.printf("  Mínimo actual (raíz): %d%n%n", monticulo.get(0));

        // Representación visual como árbol
        mostrarArbol();
    }

    // -------------------------------------------------------------------------
    // mostrarArbol — impresión visual del árbol por niveles
    // -------------------------------------------------------------------------

    private void mostrarArbol() {
        int tamanio = monticulo.size();
        if (tamanio == 0) return;

        System.out.println("  Representación en árbol:");
        int nivel = 0;
        int inicio = 0;

        while (inicio < tamanio) {
            int fin = Math.min(inicio + (int) Math.pow(2, nivel), tamanio);
            StringBuilder sb = new StringBuilder("  ");

            // Sangría según el nivel
            int espacios = (int) Math.pow(2, Math.max(0, 4 - nivel)) - 1;
            for (int s = 0; s < espacios; s++) sb.append("  ");

            for (int i = inicio; i < fin; i++) {
                sb.append(monticulo.get(i));
                if (i < fin - 1) {
                    int sep = (int) Math.pow(2, Math.max(0, 5 - nivel)) - 1;
                    for (int s = 0; s < sep; s++) sb.append("  ");
                }
            }
            System.out.println(sb);
            inicio = fin;
            nivel++;
        }
        System.out.println();
    }
}
