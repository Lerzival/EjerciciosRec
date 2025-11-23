package ejercicio6;

public class Texto {

	public static boolean esPalindromo(String texto) {

		if(texto.length() <=1) return true;
		
		char primero = texto.charAt(0);
		char ultimo = texto.charAt(texto.length()-1);
		
		if (primero != ultimo) return false;
		
		String interior = texto.substring(1,texto.length()-1);
	
		return esPalindromo(interior);
	}
}
