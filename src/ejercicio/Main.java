package ejercicio;

public class Main {

    public static void main(String[] args) {
        // 1. Creamos archivos sueltos (simulados)
        Archivo a1 = new Archivo("tesis.pdf", 5.5);
        Archivo a2 = new Archivo("foto.jpg", 2.0);
        Archivo a3 = new Archivo("video.mp4", 100.0);
        Archivo a4 = new Archivo("nota.txt", 0.1);

        // 2. Construimos la estructura recursiva (Árbol)
        
        // Nivel 3: Una carpeta muy profunda
        Carpeta subSubCarpeta = new Carpeta("Viaje Fin de Curso");
        subSubCarpeta.addArchivo(a3); // 100 MB

        // Nivel 2: Subcarpetas
        Carpeta subCarpetaFotos = new Carpeta("Fotos");
        subCarpetaFotos.addArchivo(a2); // 2.0 MB
        subCarpetaFotos.addCarpeta(subSubCarpeta); // Añadimos la del nivel 3

        Carpeta subCarpetaVacia = new Carpeta("Cosas Borradas");
        // Esta se queda vacía para probar que tu código no explota con listas vacías

        // Nivel 1: Raíz
        Carpeta raiz = new Carpeta("Mis Documentos");
        raiz.addArchivo(a1); // 5.5 MB
        raiz.addArchivo(a4); // 0.1 MB
        raiz.addCarpeta(subCarpetaFotos);
        raiz.addCarpeta(subCarpetaVacia);

        // 3. Ejecutamos la prueba
        System.out.println("Calculando peso total...");
        double total = Carpeta.calcularPesoTotal(raiz);

        // 4. Verificación
        // Esperado: 5.5 + 0.1 + 2.0 + 100.0 = 107.6
        System.out.println("Peso Total Calculado: " + total + " MB");
        
        if (total == 107.6) {
            System.out.println(">>> PRUEBA EXITOSA: El cálculo es exacto.");
        } else {
            System.out.println(">>> ERROR: El cálculo falló.");
        }
    }
}
