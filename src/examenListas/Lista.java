package examenListas;

import java.util.Scanner;

public class Lista {
	private Nodo primero;
	Nodo ultimo;
	int tamanio;

	public Lista( ) {
		primero = null;
		tamanio = 0;
	}

	public int leerEntero() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Escribe un entero valido: ");
		int valor = sc.nextInt();
		return valor;
	}
	public Lista crearLista() {
		primero = null;
		ultimo = primero;
		primero = new Nodo(leerEntero(), null);
		ultimo = primero;
		tamanio ++;
		return this;	
	}

	public void mostrarLista() {
		Nodo aux = primero;
		int i = 1;
		while (aux != null) {
			System.out.print(aux.dato + " ");
			i++;
			aux = aux.enlace;
		}
		System.out.println("\nNumero de Nodos: " + tamanio);
	}
	public Lista insertarPorInicio() {
		Nodo nuevo;
		int entero = 1;
		while (entero != -1) {
			entero = leerEntero();
			if (entero !=-1) {
				tamanio ++;
				nuevo = new Nodo(entero);
				nuevo.enlace = primero;
				primero = nuevo;
			}
		}
		return this;
	}

	public Lista insertarPorFinal() {
		Nodo nuevo;
		int entero = 1;
		while (entero != -1) {
			entero = leerEntero();
			if (entero !=-1) {
				tamanio ++;
				nuevo = new Nodo(entero);
				ultimo.enlace = nuevo;
				ultimo = nuevo;;
			}
		}
		return this;
	}

	public Nodo buscarNodo(int datoBuscar) {
		Nodo aux = primero;
		Nodo encontrado = null;

		while (aux != null) {
			if (aux.dato == datoBuscar) {
				encontrado = aux;
				return encontrado;
			}
			aux = aux.enlace;
		}
		return null;
	}

	public Lista insertarEnLista(int datoEnDondeInsertar) {
		Nodo encontrado = buscarNodo(datoEnDondeInsertar);
		if (encontrado != null) {
			Nodo nuevo = new Nodo(leerEntero());
			tamanio ++;
			if (encontrado == ultimo) {
				ultimo.enlace = nuevo;
				ultimo = nuevo;
			} else {
				nuevo.enlace = encontrado.enlace;
				encontrado.enlace = nuevo;

			}
		}

		return this;
	}
	
	public Lista insertarAntesEnListaPorReferencia(int dondeInsertar) {
		Nodo aux = primero;
		Nodo anterior = null;
		boolean encontrado = false;

		while (aux != null && encontrado == false) {
			encontrado = (aux.dato == dondeInsertar);
			if (encontrado == false) {
				anterior = aux;
				aux = aux.enlace;
			}
		}

		if (aux != null) {
			tamanio++;
			Nodo nuevo = new Nodo(leerEntero());
			if (aux == primero) {
				nuevo.enlace = primero;
				primero = nuevo;
			} else {
				anterior.enlace = nuevo;
				nuevo.enlace = aux;
			}
		}
		return this;
	}

	public Lista eliminarNodoPorReferencia(int valorEliminar) {
		Nodo aux = primero;
		Nodo anterior = null;
		boolean encontrado = false;

		while (aux != null && encontrado == false) {
			encontrado = (aux.dato == valorEliminar);
			if (encontrado == false) {
				anterior = aux;
				aux = aux.enlace;
			}
		}

		if (aux != null) {
			tamanio--;
			if (aux == primero) {
				primero = aux.enlace;
			} else if (aux == ultimo) {
				anterior.enlace = null;
				ultimo = anterior;
			} else  {
				anterior.enlace = aux.enlace;
			}
			aux = null;
		}
		return this;
	}

	public Lista eliminarPorPosicion(int posicionEliminar) {
		if (posicionEliminar >= 1 && posicionEliminar <= tamanio) { //
			Nodo guia = primero;
			Nodo anterior = null;
			if (posicionEliminar == 1) {
				primero = guia.enlace;
			} else {
				
				for (int i = 0; i < posicionEliminar -1; i++) {
					anterior = guia;
					guia = guia.enlace;
				}
				
				if (posicionEliminar == tamanio) {
					anterior.enlace = null;
					ultimo = anterior;
					
				} else {
					anterior.enlace = guia.enlace;
				}
			}
			tamanio --;
			guia = null;
		} else {
			System.out.println("La posicion es invalida");
		}
		return this;
	}

	public Lista actualizarPorReferencia (int datoActualizar) {
		Nodo encontrado = buscarNodo(datoActualizar);
		if (encontrado != null) {
			encontrado.dato = leerEntero();
		}
		return this;
	}

	public Lista actualizarPorPosicion(int posicionActualizar) {
		if (posicionActualizar >= 1 && posicionActualizar <= tamanio) {
			Nodo aux = primero;
			for (int i = 0; i < posicionActualizar -1; i++) {
				aux = aux.enlace;
			}
			aux.dato = leerEntero();
			System.out.println("Nodo actualizado");
		}else {
			System.out.println("Posicion invalida");
		}
		return this;
	}
	
	public Lista invertirLista() {
		Nodo anterior = null;
		Nodo actual = primero;
		Nodo siguiente = null;
		
		while (actual != null) {
			siguiente = actual.enlace;
			actual.enlace = anterior;
			if (anterior == null) {
				ultimo = actual;
			}
			anterior  = actual;
			actual = siguiente;
		}
		primero = anterior;
		
		return this;
	}
	public Lista eliminarLista() {
		primero = null;
		ultimo = null;
		tamanio = 0;

		return this;
	}
}


