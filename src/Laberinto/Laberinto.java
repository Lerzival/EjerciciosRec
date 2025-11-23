package Laberinto;

public class Laberinto {

    // Mapa del laberinto
    // S = Start, E = End, # = Muro
    static char[][] mapa = {
        {'#', '#', '#', '#', '#', '#', '#', '#'},
        {'#', 'S', ' ', ' ', ' ', '#', ' ', '#'},
        {'#', '#', '#', ' ', '#', '#', ' ', '#'},
        {'#', ' ', ' ', ' ', ' ', ' ', ' ', '#'},
        {'#', ' ', '#', '#', '#', '#', ' ', '#'},
        {'#', ' ', ' ', ' ', ' ', '#', 'E', '#'},
        {'#', '#', '#', '#', '#', '#', '#', '#'}
    };

    public static void main(String[] args) {
        System.out.println("--- MAPA INICIAL ---");
        imprimirMapa();

        // Empezamos en la posición (1, 1) que es donde está la 'S'
        boolean exito = resolver(1, 1);

        if (exito) {
            System.out.println("\n--- ¡CAMINO ENCONTRADO! ---");
            imprimirMapa();
        } else {
            System.out.println("\n--- NO HAY SALIDA ---");
        }
    }

    // ---------------------------------------------------------
    // EL RETO SUPREMO DE RECURSIVIDAD (BACKTRACKING)
    // ---------------------------------------------------------
    public static boolean resolver(int fila, int col) {
        // PASO 1: Casos Base (Frenos)
        // 1.1. ¿Me he salido del mapa?
        if (fila < 0 || fila >= mapa.length || col < 0 || col >= mapa[0].length) {
            return false;
        }
        // 1.2. ¿Es un muro ('#') o un camino ya pisado ('.')?
        // Importante: Si me encuentro un '.', significa que estoy dando vueltas en círculos -> Falso.
        if (mapa[fila][col] == '#' || mapa[fila][col] == '.') {
            return false;
        }

        // PASO 2: ¿He ganado?
        if (mapa[fila][col] == 'E') {
            return true; // ¡Encontré la salida! El true sube como la espuma hacia arriba.
        }

        // PASO 3: Marcar territorio (DO)
        // Guardo lo que había antes (puede ser ' ' o 'S') para poder restaurarlo luego si me equivoco.
        char backup = mapa[fila][col]; 
        
        // Marco mi huella. Esto evita que vuelva a pasar por aquí en esta misma ruta.
        mapa[fila][col] = '.';

        // PASO 4: El Salto de Fe Múltiple (RECURSE)
        // Pruebo las 4 direcciones. Si ALGUNA devuelve true, yo devuelvo true inmediatamente.
        // El orden define la preferencia del "robot" (aquí prefiere ir Abajo, luego Arriba, etc.)
        if (resolver(fila + 1, col)) return true; // Abajo
        if (resolver(fila - 1, col)) return true; // Arriba
        if (resolver(fila, col + 1)) return true; // Derecha
        if (resolver(fila, col - 1)) return true; // Izquierda

        // PASO 5: Deshacer (UNDO - Backtracking puro)
        // Si llego a esta línea, significa que NINGUNO de los 4 caminos funcionó.
        // Estoy en un callejón sin salida.
        // IMPORTANTÍSIMO: Borro mi huella (restauro el valor original) para dejar el mapa limpio
        // por si otra ruta quiere pasar por aquí en el futuro.
        mapa[fila][col] = backup;

        return false; // Devuelvo false para decirle a mi anterior llamada: "Por aquí no es".
    }
 // Utilidad para ver el mapa en la consola
    public static void imprimirMapa() {
        for (int i = 0; i < mapa.length; i++) {
            for (int j = 0; j < mapa[i].length; j++) {
                // Imprimimos el carácter seguido de un espacio para que se vea "cuadrado"
                System.out.print(mapa[i][j] + " ");
            }
            // Al terminar una fila, hacemos un salto de línea
            System.out.println();
        }
    }
}
