package ejercicioExtra4;

public class Main {

    // --- CLASE NODO (Simulada) ---
    static class Nodo {
        int valor;
        Nodo izq, der;
        public Nodo(int valor) { this.valor = valor; }
    }

    // --- MAIN DE PRUEBAS ---
    public static void main(String[] args) {
        // CASO 1: Árbol Válido
        /* 20
               /    \
             10      30
            /  \
           5    15
        */
        Nodo raizOK = new Nodo(20);
        raizOK.izq = new Nodo(10);
        raizOK.der = new Nodo(30);
        raizOK.izq.izq = new Nodo(5);
        raizOK.izq.der = new Nodo(15);

        // CASO 2: La Trampa (El 25 está a la derecha del 10, pero es menor que el abuelo 20? NO)
        // Espera... en este caso pondremos una trampa más clara.
        /* 20
               /    \
             10      30
               \
                25  <-- ¡ERROR! 25 > 10 (bien), pero 25 > 20 (MAL, está en la rama izquierda del 20)
        */
        Nodo raizTrap = new Nodo(20);
        raizTrap.izq = new Nodo(10);
        raizTrap.der = new Nodo(30);
        raizTrap.izq.der = new Nodo(25); // Trampa

        System.out.println("--- TEST 1: Árbol Válido ---");
        if (esBST(raizOK)) System.out.println(">>> ¡CORRECTO! Detectado como válido.");
        else System.out.println(">>> FALLO. Debería ser válido.");

        System.out.println("\n--- TEST 2: Árbol Trampa (Fallo Global) ---");
        if (!esBST(raizTrap)) System.out.println(">>> ¡CORRECTO! Detectado como inválido.");
        else System.out.println(">>> FALLO. Te has tragado la trampa (validaste solo localmente).");
    }

    // --- FACHADA (Ya dada por el enunciado) ---
    public static boolean esBST(Nodo nodo) {
        // Empezamos con el rango infinito: desde el mínimo entero hasta el máximo
        return esBSTAux(nodo, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    // ---------------------------------------------------------
    // EJERCICIO 2.7: TU TURNO (El último paso)
    // ---------------------------------------------------------
    private static boolean esBSTAux(Nodo nodo, int min, int max) {
        if(nodo == null) return true;
        boolean izq = false;
        boolean dch = false;
        if(nodo.valor <= min || nodo.valor >= max) return false;
        else {
        	izq = esBSTAux(nodo.izq, min, nodo.valor);
        	dch = esBSTAux(nodo.der, nodo.valor, max);
        } 
        return (izq && dch); 
    }
}