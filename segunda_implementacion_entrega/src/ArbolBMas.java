import java.util.ArrayList;

public class ArbolBMas {

    // Atributos.
    private final int orden;
    private NodoArbolBMas raiz;

    // Métodos.
    // Constructor.
    public ArbolBMas(int orden) {
        this.orden = orden;
        raiz = new NodoArbolBMas(true);
    }

    // Inserción de una llave en el árbol B+.
    public void insertar(int llave, String dato) {
        if(this.raiz.getLlaves().size() == orden - 1) {
            NodoArbolBMas nuevaRaiz = new NodoArbolBMas(false);
            nuevaRaiz.getHijos().add(this.raiz);
            dividirHijo(nuevaRaiz, 0);
            this.raiz = nuevaRaiz;
        }
        insertarNoLleno(this.raiz, llave, dato);
    }

    // Inserción privada de una llave en un nodo que no está lleno.
    // Si el nodo no es una hoja, la inserción de una nueva llave puede implicar la división de uno de sus hijos.
    private void insertarNoLleno(NodoArbolBMas nodo, int llave, String dato) {
        int i = nodo.getLlaves().size() - 1;
        if(nodo.esHoja()) {
            while(i >= 0 && llave < nodo.getLlaves().get(i)) {
                i--;
            }
            nodo.getLlaves().add(i + 1, llave);
            nodo.getDatos().add(i + 1, dato);
        } else {
            while(i >= 0 && llave < nodo.getLlaves().get(i)) {
                i--;
            }
            i++;
            NodoArbolBMas hijo = nodo.getHijos().get(i);
            if(hijo.getLlaves().size() == orden - 1) {
                dividirHijo(nodo, i);
                if(llave > nodo.getLlaves().get(i)) {
                    i++;
                }
            }
            insertarNoLleno(nodo.getHijos().get(i), llave, dato);
        }
    }

    // Dividir un nodo que está lleno.
    private void dividirHijo(NodoArbolBMas padre, int indice) {
        NodoArbolBMas nodoLleno = padre.getHijos().get(indice);
        NodoArbolBMas nuevoNodo = new NodoArbolBMas(nodoLleno.esHoja());
        int mitad = orden / 2;

        if (nodoLleno.esHoja()) {
            // En nodos hoja, se mantiene la llave media en ambos lados.
            nuevoNodo.setLlaves(new ArrayList<>(nodoLleno.getLlaves().subList(mitad, nodoLleno.getLlaves().size())));
            nuevoNodo.setDatos(new ArrayList<>(nodoLleno.getDatos().subList(mitad, nodoLleno.getDatos().size())));
            nodoLleno.setLlaves(new ArrayList<>(nodoLleno.getLlaves().subList(0, mitad)));
            nodoLleno.setDatos(new ArrayList<>(nodoLleno.getDatos().subList(0, mitad)));

            // Enlazar hojas.
            nuevoNodo.setSiguiente(nodoLleno.getSiguiente());
            nodoLleno.setSiguiente(nuevoNodo);

            // El padre recibe como separador la primera llave del nuevo nodo.
            int llaveMedia = nuevoNodo.getLlaves().get(0);
            padre.getLlaves().add(indice, llaveMedia);
            padre.getHijos().add(indice + 1, nuevoNodo);
        } else {
            // En nodos internos, la llave media sube y se elimina del hijo.
            int claveMedia = nodoLleno.getLlaves().get(mitad);
            nuevoNodo.setLlaves(new ArrayList<>(nodoLleno.getLlaves().subList(mitad + 1, nodoLleno.getLlaves().size())));
            nodoLleno.setLlaves(new ArrayList<>(nodoLleno.getLlaves().subList(0, mitad)));

            // Mover los hijos del nodo dividido.
            nuevoNodo.setHijos(new ArrayList<>(nodoLleno.getHijos().subList(mitad + 1, nodoLleno.getHijos().size())));
            nodoLleno.setHijos(new ArrayList<>(nodoLleno.getHijos().subList(0, mitad + 1)));

            padre.getLlaves().add(indice, claveMedia);
            padre.getHijos().add(indice + 1, nuevoNodo);
        }
    }

    // Impresión del árbol como parte de la interfaz pública del árbol.
    public void imprimirArbol() {
        imprimirNodo(raiz, "", true);
    }

    // Impresión recursiva privada de los nodos a partir de uno inicial.
    private void imprimirNodo(NodoArbolBMas nodo, String indentacion, boolean esUltimo) {
        String extra = nodo.esHoja() ? " | datos: " + nodo.getDatos() : "";
        System.out.println(indentacion + "+- " + (nodo.esHoja() ? "Hoja" : "Interno") + " Nodo: " + nodo.getLlaves() + extra);
        indentacion += esUltimo ? "   " : "|  ";
        for(int i = 0; i < nodo.getHijos().size(); i++) {
            imprimirNodo(nodo.getHijos().get(i), indentacion, i == (nodo.getHijos().size() - 1));
        }
    }

    // Los métodos de búsqueda pueden retornar el dato en caso de que la búsqueda sea exitosa.
    // Búsqueda de un nodo como parte de la interfaz pública del árbol.
    public String buscar(int llave) {
        return buscarNodo(raiz, llave);
    }

    // Búsqueda recursiva privada de un nodo a partir de uno inicial.
    private String buscarNodo(NodoArbolBMas nodo, int llave) {
        int i = 0;
        while(i < nodo.getLlaves().size() && llave > nodo.getLlaves().get(i)) {
            i++;
        }
        if(nodo.esHoja()) {
            if(i < nodo.getLlaves().size() && llave == nodo.getLlaves().get(i)) {
                return nodo.getDatos().get(i);
            }
            return null;
        } else {
            return buscarNodo(nodo.getHijos().get(i), llave);
        }
    }

    // Eliminar. Eliminación sencilla que no implica fusión de los nodos.
    public boolean eliminar(int llave) {
        boolean eliminado = eliminarNodo(raiz, llave);
        // Si la raíz quedó sin llaves y tiene un hijo, ese hijo pasa a ser la nueva raíz.
        if(!raiz.esHoja() && raiz.getLlaves().isEmpty()) {
            raiz = raiz.getHijos().get(0);
        }
        return eliminado;
    }

    private boolean eliminarNodo(NodoArbolBMas nodo, int llave) {
        int i = 0;
        while(i < nodo.getLlaves().size() && llave > nodo.getLlaves().get(i)) {
            i++;
        }
        if(nodo.esHoja()) {
            if(i < nodo.getLlaves().size() && nodo.getLlaves().get(i) == llave) {
                nodo.getLlaves().remove(i);
                nodo.getDatos().remove(i);
                return true;
            }
            return false;
        } else {
            boolean llaveEnInterno = (i < nodo.getLlaves().size() && nodo.getLlaves().get(i) == llave);
            boolean eliminado = eliminarNodo(nodo.getHijos().get(llaveEnInterno ? i + 1 : i), llave);
            // Si la clave era separador en este nodo, actualizarla con el nuevo mínimo del subárbol derecho.
            if(llaveEnInterno && eliminado) {
                nodo.getLlaves().set(i, minimoHoja(nodo.getHijos().get(i + 1)));
            }
            return eliminado;
        }
    }

    private int minimoHoja(NodoArbolBMas nodo) {
        while(!nodo.esHoja()) {
            nodo = nodo.getHijos().get(0);
        }
        return nodo.getLlaves().get(0);
    }

    // Recorrido por rango. Muestra los datos correspondientes al rango recuperado.
    public void recorrerRango(int inicio, int n) {
        NodoArbolBMas hoja = encontrarHoja(raiz, inicio);
        int conteo = 0;
        System.out.println("\nRecorrido desde clave " + inicio + " (" + n + " elemento(s)):");
        while(hoja != null && conteo < n) {
            for(int i = 0; i < hoja.getLlaves().size() && conteo < n; i++) {
                if(hoja.getLlaves().get(i) >= inicio) {
                    System.out.println("  Clave: " + hoja.getLlaves().get(i) + " -> " + hoja.getDatos().get(i));
                    conteo++;
                }
            }
            hoja = hoja.getSiguiente();
        }
        if(conteo == 0) {
            System.out.println("  No hay elementos a partir de la clave " + inicio + ".");
        }
    }

    private NodoArbolBMas encontrarHoja(NodoArbolBMas nodo, int llave) {
        if(nodo.esHoja()) {
            return nodo;
        }
        int i = 0;
        while(i < nodo.getLlaves().size() && llave >= nodo.getLlaves().get(i)) {
            i++;
        }
        return encontrarHoja(nodo.getHijos().get(i), llave);
    }
}
