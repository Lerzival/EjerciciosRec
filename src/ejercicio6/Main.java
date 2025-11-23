package ejercicio6;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== INICIANDO BATERÍA DE PRUEBAS DE PALÍNDROMOS ===\n");

        // 1. Casos Positivos (Deberían dar TRUE)
        probar("radar", true);
        probar("reconocer", true);
        probar("oso", true);
        probar("a", true); // Caso base: 1 letra
        probar("", true);  // Caso base: 0 letras (si tu lógica lo permite)

        // 2. Casos Negativos (Deberían dar FALSE)
        probar("java", false);
        probar("algoritmo", false);
        probar("ab", false); // Casi, pero no
        probar("oa", false);

        // 3. Caso Borde (Comprobación de integridad)
        // Según el enunciado: "Asuma que están en minúsculas".
        // Pero si metemos mayúsculas y tu código no las trata, debería dar false (porque 'R' != 'r')
        probar("Radar", false); 
    }

    /**
     * Método auxiliar para validar los tests visualmente
     */
    private static void probar(String texto, boolean resultadoEsperado) {
        // Llamamos a TU método (Asumiendo que la clase se llama Palindromo)
        boolean resultadoReal = Texto.esPalindromo(texto);

        String estado;
        if (resultadoReal == resultadoEsperado) {
            estado = "✅ CORRECTO";
        } else {
            estado = "❌ FALLO";
        }

        System.out.println(estado + " | Entrada: '" + texto + "' -> Resultado: " + resultadoReal);
    }
}