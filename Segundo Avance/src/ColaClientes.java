
public class ColaClientes {

    private NodoCliente frente;
    private GrafoMapa   mapa;      // referencia al grafo para registrar ubicaciones

    public ColaClientes(GrafoMapa mapa) {
        this.frente = null;
        this.mapa   = mapa;
    }


    // insertar — agrega el cliente en orden de prioridad y registra su ubicación


    public void insertar(Cliente cliente) {

        // Registrar la ubicación del cliente en el grafo si no existe
        if (cliente.getUbicacion() != null &&
                !mapa.existeUbicacion(cliente.getUbicacion().getNombre())) {

            mapa.agregarVertice(cliente.getUbicacion());
            System.out.println("[i] Ubicación '" + cliente.getUbicacion().getNombre() +
                    "' registrada automáticamente en el mapa.");
            System.out.println("[!] Recuerde agregar aristas para conectar esta ubicación.");
        }

        NodoCliente nuevo = new NodoCliente(cliente);

        if (frente == null || cliente.getPrioridad() > frente.cliente.getPrioridad()) {
            nuevo.siguiente = frente;
            frente = nuevo;
            return;
        }

        NodoCliente actual = frente;
        while (actual.siguiente != null &&
                actual.siguiente.cliente.getPrioridad() >= cliente.getPrioridad()) {
            actual = actual.siguiente;
        }

        nuevo.siguiente = actual.siguiente;
        actual.siguiente = nuevo;
    }


    // atender — extrae el cliente de mayor prioridad
    //           Verifica que su ubicación esté conectada a la Tienda.
    //           Si no lo está, rechaza la atención y lo descarta de la cola.


    public Cliente atender(String nombreUbicacionTienda) {

        if (frente == null) return null;

        Cliente cliente = frente.cliente;

        // Verificar conectividad
        if (cliente.getUbicacion() == null) {
            System.out.println("[!] El cliente '" + cliente.getNombre() +
                    "' no tiene ubicación registrada. No se puede procesar.");
            frente = frente.siguiente;
            return null;
        }

        String ubicCliente = cliente.getUbicacion().getNombre();
        boolean conectado  = mapa.estaConectado(nombreUbicacionTienda, ubicCliente);

        if (!conectado) {
            System.out.println("╔══════════════════════════════════════════════════╗");
            System.out.println("║  [!] ATENCIÓN NO POSIBLE                        ║");
            System.out.printf ("║  El cliente '%-34s'  ║%n", cliente.getNombre());
            System.out.printf ("║  tiene la ubicación '%-28s'  ║%n", ubicCliente);
            System.out.println("║  DESCONECTADA del resto del mapa.               ║");
            System.out.println("║  Agregue aristas para conectarla antes          ║");
            System.out.println("║  de intentar atenderlo nuevamente.              ║");
            System.out.println("╚══════════════════════════════════════════════════╝");
            // Se deja en la cola para que el operador conecte la ubicación
            return null;
        }

        frente = frente.siguiente;
        return cliente;
    }

    public boolean estaVacia() {
        return frente == null;
    }


    // mostrarCola — lista los clientes pendientes


    public void mostrarCola() {
        if (estaVacia()) {
            System.out.println("La cola de clientes está vacía.");
            return;
        }
        System.out.println("\n── Cola de clientes (mayor a menor prioridad) ──");
        NodoCliente actual = frente;
        int pos = 1;
        while (actual != null) {
            System.out.println("  " + pos + ". " + actual.cliente);
            actual = actual.siguiente;
            pos++;
        }
        System.out.println();
    }
}