package ejercicioExtra1;
import java.util.ArrayList;
import java.util.List;

public class Main {

    // --- CLASE PIEZA (Ya lista para usar) ---
    static class Pieza {
        String nombre;
        List<Pieza> componentes = new ArrayList<>();

        public Pieza(String nombre) {
            this.nombre = nombre;
        }

        public void agregarComponente(Pieza p) {
            this.componentes.add(p);
        }

        public List<Pieza> getComponentes() {
            return componentes;
        }
    }

    public static void main(String[] args) {
        // 1. CREAMOS UN PRODUCTO COMPLEJO (Un Motor)
        Pieza motor = new Pieza("Motor V8");
        
        Pieza piston = new Pieza("Pistón");
        Pieza bujia = new Pieza("Bujía");
        
        Pieza carburador = new Pieza("Carburador");
        // El carburador tiene sus propias piezas pequeñas
        carburador.agregarComponente(new Pieza("Tornillo A"));
        carburador.agregarComponente(new Pieza("Tuerca B"));

        // Montamos el motor
        motor.agregarComponente(piston);
        motor.agregarComponente(bujia);
        motor.agregarComponente(carburador);

        /* ESTRUCTURA VISUAL:
           Motor (1)
            ├── Pistón (1)
            ├── Bujía (1)
            └── Carburador (1)
                 ├── Tornillo A (1)
                 └── Tuerca B (1)
           
           TOTAL ESPERADO: 1 + 1 + 1 + 1 + 1 + 1 = 6 piezas
        */

        System.out.println("Calculando total de piezas...");
        
        // LLAMADA A TU MÉTODO
        int total = contarTotalPiezas(motor);

        System.out.println("Total calculado: " + total);
        
        if (total == 6) {
            System.out.println(">>> ¡CORRECTO! Has dominado la recursividad.");
        } else {
            System.out.println(">>> FALLO. Se esperaban 6, pero contaste " + total);
        }
    }

    // ---------------------------------------------------------
    // EJERCICIO: Rellena este método siguiendo la "Receta"
    // ---------------------------------------------------------
    public static int contarTotalPiezas(Pieza p) {
        // PASO 1: Caso Base (Protección anti-nulos)
        // ¿Qué devolvemos si p es null?
        if (p == null) return 0;
        
        // PASO 2: Inicialización
        // Empieza contando 1 (porque 'p' es una pieza en sí misma)
        int total = 1; // ¿0 o 1? Piénsalo...
        

        // PASO 3: El Bucle y el "Salto de Fe"
        // Recorre la lista p.getComponentes()
        // Por cada hijo, llama a contarTotalPiezas(hijo) y súmalo a tu total.
        for (Pieza hija : p.getComponentes()) {
        	total +=contarTotalPiezas(hija);      }
        
        
        // PASO 4: Devolver el resultado
        return total;
    }
}