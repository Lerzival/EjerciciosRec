package ejercicioExtra3;

import java.util.ArrayList;
import java.util.List;

public class Main {

    // --- CLASE EMPLEADO (Según enunciado) ---
    static class Empleado {
        private String nombre;
        private double salario;
        // Inicializamos lista para evitar nulls
        private List<Empleado> subordinados = new ArrayList<>();

        public Empleado(String nombre, double salario) {
            this.nombre = nombre;
            this.salario = salario;
        }

        public void addSubordinado(Empleado e) {
            this.subordinados.add(e);
        }

        public double getSalario() { return this.salario; }
        public List<Empleado> getSubordinados() { return this.subordinados; }
        public String getNombre() { return this.nombre; }
    }

    // --- MAIN DE PRUEBAS ---
    public static void main(String[] args) {
        // 1. Construimos el Organigrama
        
        // Nivel 3: Becarios (El último eslabón)
        Empleado becario1 = new Empleado("Becario Frontend", 1000);
        Empleado becario2 = new Empleado("Becario Backend", 1000);

        // Nivel 2: Jefes de Proyecto
        Empleado jefeTecnico = new Empleado("CTO", 5000);
        jefeTecnico.addSubordinado(becario1);
        jefeTecnico.addSubordinado(becario2); // El CTO cobra 5000 + gestiona a dos de 1000

        Empleado jefeVentas = new Empleado("Director Comercial", 4000);
        // El de ventas no tiene a nadie a su cargo (triste, pero cobra bien)

        // Nivel 1: El Gran Jefe (CEO)
        Empleado ceo = new Empleado("Elon Musk", 10000);
        ceo.addSubordinado(jefeTecnico);
        ceo.addSubordinado(jefeVentas);

        /* CÁLCULO ESPERADO:
           CEO (10.000)
            ├── Ventas (4.000)
            └── CTO (5.000)
                 ├── Becario 1 (1.000)
                 └── Becario 2 (1.000)
           
           TOTAL = 10k + 4k + 5k + 1k + 1k = 21.000
        */

        System.out.println("Calculando presupuesto total del equipo del CEO...");
        
        // LLAMADA A TU MÉTODO
        double total = presupuestoEquipo(ceo);

        System.out.println("Resultado: " + total + " €");

        if (Math.abs(total - 21000) < 0.01) {
            System.out.println(">>> ¡CORRECTO! Has clavado el presupuesto.");
        } else {
            System.out.println(">>> FALLO. Esperado: 21000. Obtenido: " + total);
        }
    }

    // ---------------------------------------------------------
    // EJERCICIO 2.2: TU TURNO
    // ---------------------------------------------------------
    public static double presupuestoEquipo(Empleado jefe) {
       if (jefe == null) return 0;
       double presupuesto = jefe.getSalario();
       for(Empleado sub : jefe.getSubordinados()) {
    	   presupuesto += presupuestoEquipo(sub);
       }
       return presupuesto; 
    }
}