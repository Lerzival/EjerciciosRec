package ejercicio8;

public class NodoLista { 
	int dato; 
	NodoLista siguiente; 
	
	public static NodoLista invertirRecursivo (NodoLista actual) {

		// Caso base: lista vacía o único elemento
		if (actual == null || actual.siguiente == null) {
			return actual;
		}
		// 1. Vamos hasta el fondo.
	    // Guardamos la referencia al último nodo original (que será la nueva cabeza 
	    // de toda la lista invertida) para no perderla y poder devolverla al final.
	    NodoLista nuevaCabeza = invertirRecursivo(actual.siguiente);
	    
	    // 2. La inversión real (Ocurre al volver de la recursión)
	    // Imaginemos que 'actual' es el penúltimo nodo (4) y 'actual.siguiente' es el último (5).
	    // Queremos que el 5 apunte al 4.
	    actual.siguiente.siguiente = actual;
	    
	    // 3. Romper el lazo antiguo
	    // El 4 ahora es el último (de momento), así que debe apuntar a null.
	    // Si no hacemos esto, se crearía un ciclo infinito (4 apunta a 5 y 5 apunta a 4).
	    actual.siguiente = null;
	    
	    // 4. Propagar la nueva cabeza hacia arriba
	    return nuevaCabeza;
	}
}