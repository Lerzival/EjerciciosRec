package ejercicio;

import java.util.ArrayList;
import java.util.List;

public class Carpeta {
	
	private String nombre;
	private List<Archivo> archivos = new ArrayList<>(); // Archivos directos en esta carpeta
	private List<Carpeta> subcarpetas = new ArrayList<>(); // Carpetas dentro de esta carpeta
	
	public Carpeta (String nombre) { 
		this.nombre = nombre;
	}
	public List<Archivo> getArchivos () { 
		return this.archivos; 
	}
	public List<Carpeta> getSubcarpetas () { 
		return this.subcarpetas; 
	}
	public void addArchivo(Archivo a) {
        archivos.add(a);
    }

    public void addCarpeta(Carpeta c) {
        subcarpetas.add(c);
    }
	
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
