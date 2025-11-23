package ejercicio2;

import java.util.ArrayList;
import java.util.List;

public class Habilidad {
	
	private String id;
	private int costePuntos; // Coste para desbloquear esta habilidad
	private List<Habilidad> desbloqueables = new ArrayList<>(); // Habilidades que dependen de esta
	
	public Habilidad(String id, int costePuntos) {
		this.id = id;
		this.costePuntos = costePuntos;
	}
	public int getCoste(){ 
		return this.costePuntos; 
	}
	
	public List<Habilidad> getDesbloqueables () {
		return this.desbloqueables;
	}
	
	public static int costeRamaCompleta (Habilidad raiz) {
		int coste = 0;
		coste += raiz.getCoste();
 
		for (Habilidad skill : raiz.getDesbloqueables()) {
			coste += costeRamaCompleta(skill);
		}

		return coste;
	}
	public void agregarDesbloqueable(Habilidad h) {
        this.desbloqueables.add(h);
    }
}