package examenListas1;

import java.util.Iterator;
import java.util.Scanner;

public class Lista {
	private Nodo primero;
	Nodo ultimo;
	int tamanio;

	public Lista() {
		primero = null;
		tamanio = 0;
	}

	public int leerEntero() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Escribe un numero entero valido: ");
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
			System.out.print(i + ". "+ aux.dato + " | ");
			i ++;
			aux = aux.enlace;
		}
		System.out.println("Hay " + tamanio + " nodos");
	}

	public Lista insertarPorInicio() {
		Nodo nuevo;
		int entero =1;
		while (entero != -1) {
			entero = leerEntero();
			if (entero != -1) {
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
			if (entero != -1) {
				tamanio ++;
				nuevo = new Nodo(entero);
				ultimo.enlace = nuevo;
				ultimo = nuevo;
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

	public Lista insertarEnLista(int datoInsertar) { // POR REFERENCIA
		Nodo encontrado = buscarNodo(datoInsertar);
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
	
	public Lista insertarAntesEnLista(int datoInsertar) { // POR REFERENCIA
		Nodo aux = primero;
		Nodo anterior = null;
		boolean encontrado = false;
		
		while (aux != null && encontrado == false) {
			encontrado = (aux.dato == datoInsertar);
			if (encontrado == false) {
				anterior = aux;
				aux = aux.enlace;
			}
		}
		
		if (aux != null) {
			tamanio ++;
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
	
	public Lista insertarPorPosicion(int posicion, int datoInsertar) {
	    // Verificar que la posición sea válida
	    if (posicion >= 0 && posicion <= tamanio) {
	        Nodo nuevo = new Nodo(datoInsertar);

	        // Caso 1: insertar al inicio
	        if (posicion == 0) {
	            nuevo.enlace = primero;
	            primero = nuevo;
	            if (tamanio == 0) { // si la lista estaba vacía
	                ultimo = nuevo;
	            }

	        // Caso 2: insertar al final
	        } else if (posicion == tamanio) {
	            ultimo.enlace = nuevo;
	            ultimo = nuevo;

	        // Caso 3: insertar en el medio
	        } else {
	            Nodo aux = primero;
	            for (int i = 0; i < posicion - 1; i++) {
	                aux = aux.enlace;
	            }
	            nuevo.enlace = aux.enlace;
	            aux.enlace = nuevo;
	        }

	        tamanio++;
	        System.out.println(" Nodo insertado en la posición " + posicion);
	    } else {
	        System.out.println(" Posición inválida. Tamaño actual: " + tamanio);
	    }
	    return this;
	}
	
	public Lista eliminarPorReferencia(int valorEliminar) {
		Nodo aux = primero;
		Nodo anterior = null;
		boolean encontrado = false;
		
		while (aux != null && encontrado == false) {
			encontrado = (aux.dato == valorEliminar);
			if (encontrado == false) {
				anterior = aux;
				aux = aux.enlace;
			}
			
			if (aux != null) {
				tamanio --;
				if (aux == primero) {
					primero = aux.enlace;
				} else if (aux == ultimo) {
					anterior.enlace = null;
					ultimo = anterior;
				} else {
					anterior.enlace = aux.enlace;
				}
				aux = null;
			}
		}
		return this;
	}
	
	public Lista eliminarPorPosicion(int posicionEliminar) {
		if (posicionEliminar >= 1 && posicionEliminar <= tamanio) {
			Nodo guia = primero;
			Nodo anterior = null;
			
			if (posicionEliminar == 1) {
				primero = guia.enlace;
			} else {
				for (int i = 0; i < tamanio-1; i++) {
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
		} else {
			System.out.println("POSICION INEXISTENTE");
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
	
	public Lista actualizarPorPosicion (int datoActualizar) {
		if (datoActualizar>= 1 && datoActualizar <= tamanio) {
			Nodo guia = primero;
			for (int i = 0; i < tamanio-1; i++) {
				guia = guia.enlace;
			}
			guia.dato = leerEntero();
			System.out.println("Nodo actualizado");
		} else {
			System.out.println("Posicion ivalida");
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
			anterior = actual;
			actual = siguiente;
		} 
		primero = anterior;
		return this;
	}
	public Lista eliminarLista() {
		primero = null;
		ultimo = null;
		tamanio = 0;
		System.out.println("Lista Eliminada");
		return this;
	}
}
