package examenListas;

public class Nodo {
	int dato;
	Nodo enlace;

	public Nodo (int x) {
		dato = x;
		enlace = null;
	}
	
	public Nodo (int x, Nodo n) {
		dato = x;
		enlace = n;
	}
}
