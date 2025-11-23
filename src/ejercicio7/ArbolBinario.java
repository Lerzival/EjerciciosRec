package ejercicio7;

public class ArbolBinario {

    // Clase Nodo interna (estática para que funcione en el Main)
    static class Nodo {
        int valor;
        Nodo izq, der;

        public Nodo(int valor) {
            this.valor = valor;
        }
    }

    // --- EL WRAPPER (Ya venía dado) ---
    public static boolean esBST(Nodo nodo) {
        // Empezamos asumiendo que el nodo raíz puede valer cualquier cosa
        return esBSTAux(nodo, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    // --- TU MISIÓN: LA LÓGICA RECURSIVA ---
    private static boolean esBSTAux(Nodo nodo, int min, int max) {
        // 1. Caso Base: Un nodo nulo es un BST válido por definición.
        if (nodo == null) return true;

        // 2. Comprobación del rango actual (El "Freno")
        // Si el valor se sale de los límites que le han impuesto sus ancestros -> FALSO
        // Usamos <= y >= porque un BST estricto no permite duplicados (según tu enunciado "menores" y "mayores")
        if (nodo.valor <= min || nodo.valor >= max) {
            return false;
        }

        // 3. Recursividad (Estrechando el cerco)
        // - Al ir a la izquierda: El nuevo MAX es mi valor actual.
        // - Al ir a la derecha: El nuevo MIN es mi valor actual.
        return esBSTAux(nodo.izq, min, nodo.valor) 
            && esBSTAux(nodo.der, nodo.valor, max);
    }
}
