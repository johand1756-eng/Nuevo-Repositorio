package examenListas1;

public class Nodo {
	int  dato;
	Nodo enlace;
	
	public Nodo (int x) {
		this.dato = x;
		this.enlace = null;
	}
	
	public Nodo (int x, Nodo n) {
		this.dato = x;
		this.enlace = n;
	}
}
