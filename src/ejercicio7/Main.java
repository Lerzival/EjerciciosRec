package ejercicio7;

public class Main {

	    public static void main(String[] args) {
	        
	        // CASO 1: Árbol Válido
	        //      10
	        //     /  \
	        //    5    15
	        ArbolBinario.Nodo raizValida = new ArbolBinario.Nodo(10);
	        raizValida.izq = new ArbolBinario.Nodo(5);
	        raizValida.der = new ArbolBinario.Nodo(15);

	        System.out.println("Árbol 1 (Válido): " + ArbolBinario.esBST(raizValida)); // Esperado: true


	        // CASO 2: La Trampa (Válido localmente, Inválido globalmente)
	        //      20
	        //     /  \
	        //   10    30
	        //        /
	        //       5  <-- ¡ERROR! Es menor que 30 (bien), pero menor que 20 (MAL, está a su derecha)
	        ArbolBinario.Nodo raizTrampa = new ArbolBinario.Nodo(20);
	        raizTrampa.izq = new ArbolBinario.Nodo(10);
	        raizTrampa.der = new ArbolBinario.Nodo(30);
	        raizTrampa.der.izq = new ArbolBinario.Nodo(5); 

	        boolean resultado = ArbolBinario.esBST(raizTrampa);
	        System.out.println("Árbol 2 (Trampa): " + resultado); 
	        
	        if (resultado == false) {
	            System.out.println(">>> CORRECTO: El algoritmo detectó la violación global.");
	        } else {
	            System.out.println(">>> FALLO: El algoritmo se tragó la trampa.");
	        
	    }
	}
}
