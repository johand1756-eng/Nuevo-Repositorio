package examenListasObjetos;

public class Nodo {
	Libro libro;
	Nodo enlace;
	
	public Nodo (Libro libro) {
		this.libro = libro;
		this.enlace = null;
	}
	
	public Nodo (Libro libro, Nodo enlace) {
		this.libro = libro;
		this.enlace = enlace;
	}
}
