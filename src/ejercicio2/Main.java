package ejercicio2;

public class Main {

    public static void main(String[] args) {
        // 1. Definimos las habilidades (Nodos)
        Habilidad raiz = new Habilidad("Ataque Básico", 10); // Coste 10
        
        Habilidad golpeFuerte = new Habilidad("Golpe Fuerte", 20); // Coste 20
        Habilidad dobleGolpe = new Habilidad("Doble Golpe", 30);   // Coste 30
        
        Habilidad furia = new Habilidad("Furia Berserker", 100);   // Coste 100

        // 2. Construimos el Árbol de dependencias
        // Ataque Básico -> Desbloquea -> Golpe Fuerte y Doble Golpe
        raiz.agregarDesbloqueable(golpeFuerte);
        raiz.agregarDesbloqueable(dobleGolpe);

        // Golpe Fuerte -> Desbloquea -> Furia
        golpeFuerte.agregarDesbloqueable(furia);

        // Estructura:
        // Ataque (10)
        //    |--> Doble Golpe (30)
        //    |--> Golpe Fuerte (20) --> Furia (100)
        // Total esperado: 10 + 30 + 20 + 100 = 160

        // 3. Prueba
        System.out.println("Calculando coste total de la rama 'Ataque'...");
        int total = Habilidad.costeRamaCompleta(raiz);

        System.out.println("Coste total calculado: " + total);

        if (total == 160) {
            System.out.println(">>> CORRECTO: La recursividad funciona.");
        } else {
            System.out.println(">>> ERROR: El cálculo falló.");
        }
    }
}