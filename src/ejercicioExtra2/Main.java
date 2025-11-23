package ejercicioExtra2;

import java.util.ArrayList;
import java.util.List;

import ejercicio.Archivo;
import ejercicio.Carpeta;

public class Main {

    // --- CLASES DEL ENUNCIADO (Simuladas) ---

    static class Archivo {
        private String nombre;
        private double pesoMB;

        public Archivo(String nombre, double pesoMB) {
            this.nombre = nombre;
            this.pesoMB = pesoMB;
        }
        public double getPesoMB() { return this.pesoMB; }
    }

    static class Carpeta {
        private String nombre;
        // Inicializamos las listas para evitar NullPointerException al añadir cosas en el main
        private List<Archivo> archivos = new ArrayList<>();
        private List<Carpeta> subcarpetas = new ArrayList<>();

        public Carpeta(String nombre) {
            this.nombre = nombre;
        }

        // Métodos auxiliares para construir el escenario
        public void addArchivo(Archivo a) { this.archivos.add(a); }
        public void addCarpeta(Carpeta c) { this.subcarpetas.add(c); }

        // Getters del enunciado
        public List<Archivo> getArchivos() { return this.archivos; }
        public List<Carpeta> getSubcarpetas() { return this.subcarpetas; }
        public String getNombre() { return this.nombre; }
    }

    // --- MAIN DE PRUEBAS ---

    public static void main(String[] args) {
        // 1. Construcción del Sistema de Archivos
        // Nivel 3: Una sub-subcarpeta profunda
        Carpeta carpetaOculta = new Carpeta("Secretos");
        carpetaOculta.addArchivo(new Archivo("claves.txt", 0.5)); 

        // Nivel 2: Carpetas intermedias
        Carpeta carpetaFotos = new Carpeta("Fotos");
        carpetaFotos.addArchivo(new Archivo("playa.jpg", 5.0));
        carpetaFotos.addArchivo(new Archivo("montaña.png", 15.0));
        
        Carpeta carpetaVacia = new Carpeta("Borrados"); // Carpeta sin nada

        // Nivel 1: Raíz
        Carpeta raiz = new Carpeta("C:");
        raiz.addArchivo(new Archivo("sistema.sys", 50.0));
        raiz.addArchivo(new Archivo("leeme.txt", 0.1));
        
        // Conectamos la jerarquía
        raiz.addCarpeta(carpetaFotos); // C:/Fotos
        raiz.addCarpeta(carpetaVacia); // C:/Borrados
        carpetaFotos.addCarpeta(carpetaOculta); // C:/Fotos/Secretos

        /* ESTRUCTURA Y PESOS:
           C: (Raíz)
            ├── sistema.sys (50.0)
            ├── leeme.txt   (0.1)
            ├── Borrados/   (0.0)
            └── Fotos/
                 ├── playa.jpg   (5.0)
                 ├── montaña.png (15.0)
                 └── Secretos/
                      └── claves.txt (0.5)
           
           TOTAL ESPERADO: 50.0 + 0.1 + 5.0 + 15.0 + 0.5 = 70.6 MB
        */

        // 2. Ejecución
        System.out.println("Calculando peso total del sistema...");
        double resultado = calcularPesoTotal(raiz);

        // 3. Verificación
        System.out.println("Peso calculado: " + resultado + " MB");
        
        // Usamos un margen pequeño (delta) para comparar doubles por si acaso
        if (Math.abs(resultado - 70.6) < 0.001) {
            System.out.println(">>> ¡CORRECTO! La recursividad funciona perfecta.");
        } else {
            System.out.println(">>> FALLO. Se esperaba 70.6, pero salió " + resultado);
        }
    }

    // ----------------------------------------------------------------
    // EJERCICIO 2.1: IMPLEMENTA TU LÓGICA AQUÍ
    // ----------------------------------------------------------------
    	public static double calcularPesoTotal(Carpeta c) {
    		double peso = 0;
    		if(c.getArchivos()!= null) {
    		for (Archivo arch : c.getArchivos()) {
    			peso += arch.getPesoMB();
    			}
    		}
    		if(c.getSubcarpetas() != null) {
    		for(Carpeta sub : c.getSubcarpetas()) {
    			peso += calcularPesoTotal(sub);
    			}
    		}
    		return peso;
    	
    }
}