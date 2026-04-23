import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static ArbolBMas arbol;

    public static void main(String[] args) {
        System.out.println("=== Simulador de Arbol B+ ===");
        System.out.print("Ingrese el orden del arbol (minimo 3): ");
        int orden = scanner.nextInt();
        if(orden < 3) {
            System.out.println("Orden invalido. Se usara orden 3.");
            orden = 3;
        }
        arbol = new ArbolBMas(orden);
        menu();
    }

    private static void menu() {
        int opcion = -1;
        while(opcion != 0) {
            System.out.println("\n--- MENU ARBOL B+ ---");
            System.out.println("1. Insertar elemento");
            System.out.println("2. Buscar elemento");
            System.out.println("3. Eliminar elemento");
            System.out.println("4. Recorrido por rango");
            System.out.println("5. Imprimir arbol");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch(opcion) {
                case 1:
                    System.out.print("Clave (entero): ");
                    int clave = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Dato (texto): ");
                    String dato = scanner.nextLine();
                    arbol.insertar(clave, dato);
                    System.out.println("Elemento insertado.");
                    break;
                case 2:
                    System.out.print("Clave a buscar: ");
                    int claveBuscar = scanner.nextInt();
                    scanner.nextLine();
                    String resultado = arbol.buscar(claveBuscar);
                    if(resultado != null) {
                        System.out.println("Encontrado: " + resultado);
                    } else {
                        System.out.println("Clave no encontrada.");
                    }
                    break;
                case 3:
                    System.out.print("Clave a eliminar: ");
                    int claveEliminar = scanner.nextInt();
                    scanner.nextLine();
                    boolean ok = arbol.eliminar(claveEliminar);
                    System.out.println(ok ? "Elemento eliminado." : "Clave no encontrada.");
                    break;
                case 4:
                    System.out.print("Clave de inicio: ");
                    int inicio = scanner.nextInt();
                    System.out.print("Cantidad de elementos (n): ");
                    int n = scanner.nextInt();
                    scanner.nextLine();
                    arbol.recorrerRango(inicio, n);
                    break;
                case 5:
                    arbol.imprimirArbol();
                    break;
                case 0:
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        }
    }
}
