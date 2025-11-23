package ejercicio9;

public class CambioMonedas {

	public class Cambio {

	    // Array estático para saber cuánto vale la moneda según el índice
	    // Índice 0 -> Valor 1
	    // Índice 1 -> Valor 2
	    // Índice 2 -> Valor 5
	    private static final int[] VALORES = {1, 2, 5};

	    public static int contarFormasCambio(int objetivo, int[] monedas) {
	        // Llamamos al método auxiliar empezando por el índice 0 (monedas de 1 céntimo)
	        return contarAux(objetivo, monedas, 0);
	    }

	    // Método recursivo privado con índice
	    private static int contarAux(int objetivo, int[] monedas, int indiceTipo) {
	        // 1. CASOS BASE
	        if (objetivo == 0) return 1; // ¡Éxito! Hemos clavado el cambio.
	        if (objetivo < 0) return 0;  // Nos hemos pasado.
	        if (indiceTipo >= monedas.length) return 0; // No quedan tipos de monedas para probar.

	        int valorActual = VALORES[indiceTipo];
	        int cantidadDisponible = monedas[indiceTipo];
	        int formas = 0;

	        // 2. LA DECISIÓN (Bucle recursivo)
	        // Probamos todas las opciones posibles con ESTA moneda antes de pasar a la siguiente.
	        // Opción A: Usar 0 monedas de este tipo.
	        // Opción B: Usar 1 moneda...
	        // ...
	        // Opción N: Usar todas las disponibles (o hasta que nos pasemos del objetivo).
	        
	        for (int i = 0; i <= cantidadDisponible; i++) {
	            int coste = i * valorActual;
	            
	            // Optimización: Si ya con 'i' monedas nos pasamos, no sigas probando con 'i+1'
	            if (coste > objetivo) break;

	            // Restamos el coste al objetivo y PASAMOS AL SIGUIENTE TIPO DE MONEDA (indiceTipo + 1)
	            // Esto garantiza que no volvamos atrás y evita duplicados (ej: 1+2 vs 2+1).
	            formas += contarAux(objetivo - coste, monedas, indiceTipo + 1);
	        }

	        return formas;
	    }
	}
}
