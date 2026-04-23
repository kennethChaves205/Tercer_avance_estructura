import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static MinHeap monticulo = new MinHeap();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = -1;

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║        MONTÍCULO MÍNIMO — MinHeap        ║");
        System.out.println("╚══════════════════════════════════════════╝");

        while (opcion != 0) {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> insertar();
                case 2 -> eliminarMin();
                case 3 -> peek();
                case 4 -> heapify();
                case 5 -> monticulo.mostrar();
                case 0 -> System.out.println("\nSaliendo del programa. ¡Hasta luego!\n");
                default -> System.out.println("\n[!] Opción no válida. Intente de nuevo.\n");
            }
        }
    }

    // -------------------------------------------------------------------------
    // Menú principal
    // -------------------------------------------------------------------------

    private static void mostrarMenu() {
        System.out.println("┌──────────────────────────────────────────┐");
        System.out.println("│                  MENÚ                    │");
        System.out.println("├──────────────────────────────────────────┤");
        System.out.println("│  1. Insertar elemento                    │");
        System.out.println("│  2. Eliminar mínimo (eliminarMin)        │");
        System.out.println("│  3. Ver mínimo sin eliminar (peek)       │");
        System.out.println("│  4. Convertir arreglo a montículo        │");
        System.out.println("│     (heapify)                            │");
        System.out.println("│  5. Mostrar montículo                    │");
        System.out.println("│  0. Salir                                │");
        System.out.println("└──────────────────────────────────────────┘");
    }

    // -------------------------------------------------------------------------
    // Operaciones del menú
    // -------------------------------------------------------------------------

    private static void insertar() {
        int llave = leerEntero("Ingrese el valor a insertar: ");
        monticulo.insertar(llave);
        System.out.println("\n[✓] Elemento " + llave + " insertado correctamente.");
        monticulo.mostrar();
    }

    private static void eliminarMin() {
        try {
            int min = monticulo.eliminarMin();
            System.out.println("\n[✓] Mínimo eliminado: " + min);
            monticulo.mostrar();
        } catch (RuntimeException e) {
            System.out.println("\n[!] " + e.getMessage() + "\n");
        }
    }

    private static void peek() {
        try {
            int min = monticulo.peek();
            System.out.println("\n[✓] Mínimo actual (raíz): " + min + "\n");
        } catch (RuntimeException e) {
            System.out.println("\n[!] " + e.getMessage() + "\n");
        }
    }

    private static void heapify() {
        int cantidad = leerEntero("¿Cuántos elementos desea ingresar en el arreglo? ");
        if (cantidad <= 0) {
            System.out.println("\n[!] Cantidad no válida.\n");
            return;
        }

        ArrayList<Integer> arreglo = new ArrayList<>();
        System.out.println("Ingrese los " + cantidad + " elementos:");

        for (int i = 0; i < cantidad; i++) {
            int val = leerEntero("  Elemento [" + (i + 1) + "]: ");
            arreglo.add(val);
        }

        monticulo.heapify(arreglo);
        System.out.println("\n[✓] Arreglo convertido a montículo válido.");
        monticulo.mostrar();
    }

    // -------------------------------------------------------------------------
    // Utilidad: leer entero con validación
    // -------------------------------------------------------------------------

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[!] Entrada inválida. Por favor ingrese un número entero.");
            }
        }
    }
}
