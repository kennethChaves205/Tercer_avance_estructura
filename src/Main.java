import java.util.Scanner;

public class Main {

    private static Tienda  tienda  = new Tienda();
    private static Scanner sc      = new Scanner(System.in);


    // main


    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║        SISTEMA DE VENTAS EN LÍNEA               ║");
        System.out.println("║        Ubicación de la tienda: " +
                padRight(tienda.getUbicacion().getNombre(), 17) + "║");
        System.out.println("╚══════════════════════════════════════════════════╝");

        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1  -> agregarProducto();
                case 2  -> tienda.getInventario().mostrarInventario();
                case 3  -> agregarCliente();
                case 4  -> atenderCliente();
                case 5  -> tienda.getColaClientes().mostrarCola();
                case 6  -> agregarVertice();
                case 7  -> agregarArista();
                case 8  -> tienda.getMapa().mostrarMapa();
                case 0  -> System.out.println("\nSaliendo del sistema. ¡Hasta luego!\n");
                default -> System.out.println("\n[!] Opción no válida.\n");
            }

        } while (opcion != 0);

        sc.close();
    }


    // Menú

    private static void mostrarMenu() {
        System.out.println("\n┌──────────────────────────────────────────────────┐");
        System.out.println("│                   MENÚ PRINCIPAL                │");
        System.out.println("├──────────────────────────────────────────────────┤");
        System.out.println("│  INVENTARIO                                      │");
        System.out.println("│  1. Agregar producto al inventario               │");
        System.out.println("│  2. Mostrar inventario                           │");
        System.out.println("├──────────────────────────────────────────────────┤");
        System.out.println("│  CLIENTES                                        │");
        System.out.println("│  3. Agregar cliente a la cola                    │");
        System.out.println("│  4. Atender siguiente cliente                    │");
        System.out.println("│  5. Ver cola de clientes                         │");
        System.out.println("├──────────────────────────────────────────────────┤");
        System.out.println("│  MAPA DE ENTREGAS                                │");
        System.out.println("│  6. Agregar ubicación (vértice)                  │");
        System.out.println("│  7. Agregar conexión entre ubicaciones (arista)  │");
        System.out.println("│  8. Mostrar mapa de ubicaciones                  │");
        System.out.println("├──────────────────────────────────────────────────┤");
        System.out.println("│  0. Salir                                        │");
        System.out.println("└──────────────────────────────────────────────────┘");
    }


    // Opción 1 — Agregar producto


    private static void agregarProducto() {
        System.out.println("\n── Agregar producto ──");
        System.out.print("Nombre del producto : ");
        String nombre = sc.nextLine();

        double precio = leerDouble("Precio              : ");

        System.out.print("Categoría           : ");
        String categoria = sc.nextLine();

        System.out.print("Fecha de vencimiento: ");
        String fecha = sc.nextLine();

        int cantidad = leerEntero("Cantidad            : ");

        Producto p = new Producto(nombre, precio, categoria, fecha, cantidad);
        tienda.getInventario().insertar(p);
        System.out.println("[✓] Producto '" + nombre + "' agregado al inventario.\n");
    }


    // Opción 3 — Agregar cliente


    private static void agregarCliente() {
        System.out.println("\n── Registrar cliente ──");
        System.out.print("Nombre del cliente  : ");
        String nombre = sc.nextLine();

        int prioridad = leerEntero("Prioridad (1-3)     : ");

        System.out.print("Ubicación del cliente (nombre): ");
        String nombreUbic = sc.nextLine();

        Ubicacion ubicacion = new Ubicacion(nombreUbic);
        Cliente cliente = new Cliente(nombre, prioridad, ubicacion);

        // Carrito
        String continuar;
        do {
            System.out.print("Producto para el carrito (nombre): ");
            String nombreProd = sc.nextLine();

            Producto prod = tienda.getInventario().buscar(nombreProd);
            if (prod != null) {
                cliente.getCarrito().insertarFinal(prod);
                System.out.println("  [✓] '" + nombreProd + "' agregado al carrito.");
            } else {
                System.out.println("  [!] Producto no encontrado en el inventario.");
            }

            System.out.print("¿Agregar otro producto? (s/n): ");
            continuar = sc.nextLine();
        } while (continuar.equalsIgnoreCase("s"));

        tienda.getColaClientes().insertar(cliente);
        System.out.println("[✓] Cliente '" + nombre + "' agregado a la cola.\n");
    }


    // Opción 4 — Atender siguiente cliente

    private static void atenderCliente() {
        System.out.println("\n── Atender siguiente cliente ──");

        Cliente siguiente = tienda.getColaClientes()
                .atender(tienda.getUbicacion().getNombre());

        if (siguiente == null) {
            if (tienda.getColaClientes().estaVacia()) {
                System.out.println("No hay clientes en la cola.");
            }
            // El mensaje de desconexión ya fue impreso por ColaClientes
            return;
        }

        System.out.println("\n╔══════════════════════════════════════════════════╗");
        System.out.println("║               ATENDIENDO CLIENTE                ║");
        System.out.println("╠══════════════════════════════════════════════════╣");
        System.out.printf ("║  Cliente   : %-35s║%n", siguiente.getNombre());
        System.out.printf ("║  Prioridad : %-35d║%n", siguiente.getPrioridad());
        System.out.printf ("║  Ubicación : %-35s║%n", siguiente.getUbicacion().getNombre());
        System.out.println("╚══════════════════════════════════════════════════╝");

        System.out.println("\n── Carrito ──");
        siguiente.getCarrito().mostrarLista();

        System.out.println("\n── Factura ──");
        siguiente.getCarrito().imprimirReporteCostos();

        // Camino óptimo con Dijkstra
        String origen  = tienda.getUbicacion().getNombre();
        String destino = siguiente.getUbicacion().getNombre();

        ResultadoDijkstra resultado = tienda.getMapa().dijkstra(origen, destino);

        if (resultado != null) {
            resultado.imprimir();
        } else {
            System.out.println("\n[!] No se encontró un camino entre '" +
                    origen + "' y '" + destino + "'.\n");
        }
    }


    // Opción 6 — Agregar vértice al grafo


    private static void agregarVertice() {
        System.out.println("\n── Agregar ubicación al mapa ──");
        System.out.print("Nombre de la nueva ubicación: ");
        String nombre = sc.nextLine();

        boolean ok = tienda.getMapa().agregarVertice(new Ubicacion(nombre));
        if (ok) {
            System.out.println("[✓] Ubicación '" + nombre + "' agregada al mapa.\n");
        }
    }


    // Opción 7 — Agregar arista al grafo


    private static void agregarArista() {
        System.out.println("\n── Agregar conexión entre ubicaciones ──");
        tienda.getMapa().mostrarMapa();

        System.out.print("Ubicación origen : ");
        String origen = sc.nextLine();

        System.out.print("Ubicación destino: ");
        String destino = sc.nextLine();

        double distancia = leerDouble("Distancia (km)   : ");

        boolean ok = tienda.getMapa().agregarArista(origen, destino, distancia);
        if (ok) {
            System.out.println("[✓] Conexión '" + origen + "' ↔ '" +
                    destino + "' (" + distancia + " km) agregada.\n");
        }
    }


    // Utilidades de lectura con validación

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[!] Ingrese un número entero válido.");
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[!] Ingrese un número válido.");
            }
        }
    }

    private static String padRight(String s, int n) {
        return String.format("%-" + n + "s", s);
    }
}