package ejercicio10;

public class Main {

    // --- CLASE NODOLISTA (La que necesitas) ---
    public static class NodoLista {
        int dato;
        NodoLista siguiente;

        public NodoLista(int dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }

    public static void main(String[] args) {
        // 1. PREPARACIÓN: Crear dos listas ORDENADAS
        // Lista 1: 1 -> 3 -> 5
        NodoLista l1 = new NodoLista(1);
        l1.siguiente = new NodoLista(3);
        l1.siguiente.siguiente = new NodoLista(5);

        // Lista 2: 2 -> 4 -> 6
        NodoLista l2 = new NodoLista(2);
        l2.siguiente = new NodoLista(4);
        l2.siguiente.siguiente = new NodoLista(6);

        System.out.println("Lista 1:");
        imprimirLista(l1);
        System.out.println("Lista 2:");
        imprimirLista(l2);

        // 2. EJECUCIÓN: Llamamos a tu método
        System.out.println("\n>>> Fusionando...");
        NodoLista fusionada = fusionarListas(l1, l2);

        // 3. VERIFICACIÓN
        System.out.println("Resultado Fusión (Esperado: 1 -> 2 -> 3 -> 4 -> 5 -> 6):");
        imprimirLista(fusionada);
    }

    // --- TU TAREA: IMPLEMENTAR ESTE MÉTODO ---
    public static NodoLista fusionarListas(NodoLista l1, NodoLista l2) {
        // PISTAS DE IMPLEMENTACIÓN:
        // 1. Casos base:
        //    - Si l1 es null, ¿qué devolvemos? (Pues l2, que ya está ordenada)
        //    - Si l2 es null, ¿qué devolvemos? (Pues l1...)
        
        // 2. Caso recursivo:
        //    - Compara l1.dato con l2.dato.
        //    - El que sea MENOR será la cabeza del resultado.
        //    - El 'siguiente' de esa cabeza será el resultado de fusionar 
        //      el resto de esa lista con la otra lista entera.
        
        if(l1 == null) return l2;
        if(l2 == null) return l1;
        

        if(l1.dato<l2.dato) { 
        	l1.siguiente = fusionarListas(l1.siguiente,l2);
        	return l1;
        }else {
        	l2.siguiente = fusionarListas(l1,l2.siguiente);
        	return l2;
        }
    }

    // --- UTILIDAD: Para ver qué está pasando ---
    public static void imprimirLista(NodoLista nodo) {
        if (nodo == null) {
            System.out.println("null");
            return;
        }
        while (nodo != null) {
            System.out.print(nodo.dato + " -> ");
            nodo = nodo.siguiente;
        }
        System.out.println("null");
    }
}