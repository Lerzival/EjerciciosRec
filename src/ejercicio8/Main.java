package ejercicio8;

public class Main {
    public static void main(String[] args) {
        // 1. Construir la lista manualmente: 1 -> 2 -> 3 -> 4
        NodoLista n1 = new NodoLista(1);
        NodoLista n2 = new NodoLista(2);
        NodoLista n3 = new NodoLista(3);
        NodoLista n4 = new NodoLista(4);
        
        n1.siguiente = n2;
        n2.siguiente = n3;
        n3.siguiente = n4;
        
        System.out.println("Lista Original:");
        imprimirLista(n1);
        
        // 2. Invertir
        NodoLista invertida = invertirRecursivo(n1);
        
        System.out.println("\nLista Invertida:");
        imprimirLista(invertida);
        
        // Verificación rápida
        if (invertida.dato == 4 && invertida.siguiente.dato == 3) {
            System.out.println("\n>>> ÉXITO: La lista se ha invertido correctamente.");
        } else {
            System.out.println("\n>>> FALLO: Algo salió mal.");
        }
    }
    
    // Método auxiliar para imprimir
    public static void imprimirLista(NodoLista nodo) {
        NodoLista temp = nodo;
        while (temp != null) {
            System.out.print(temp.dato + " -> ");
            temp = temp.siguiente;
        }
        System.out.print("null");
    }

    // --- PEGAR AQUÍ LOS MÉTODOS DE LA CLASE NODOLISTA Y INVERTIRRECURSIVO ---
    // (O hacerlos estáticos dentro de Main para este ejemplo rápido)
    public static class NodoLista { 
        int dato; 
        NodoLista siguiente; 
        public NodoLista(int d) { dato = d; }
    }
    
    public static NodoLista invertirRecursivo(NodoLista actual) {
        if (actual == null || actual.siguiente == null) {
            return actual;
        }
        NodoLista nuevaCabeza = invertirRecursivo(actual.siguiente);
        actual.siguiente.siguiente = actual;
        actual.siguiente = null;
        return nuevaCabeza;
    }
}
