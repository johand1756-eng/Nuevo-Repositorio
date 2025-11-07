package examenListasObjetos;

import java.util.Scanner;

public class Lista {
	private Nodo primero;
	Nodo ultimo;
	int tamanio;

	public Lista () {
		primero = null;
		ultimo = null;
		tamanio = 0;
	}

	public boolean esVacia() {
		return primero == null;		
	}

	public int getTamanio() {
		return tamanio;
	}

	public Libro leerLibro() { 
		Scanner sc = new Scanner (System.in);
		System.out.print("Titulo: ");
		String titulo = sc.nextLine();
		System.out.print("Autor: ");
		String autor = sc.nextLine();
		System.out.print("Genero: ");
		String genero = sc.nextLine();
		return new Libro(titulo, autor, genero);
	}


	public Lista crearListaLibro() {
		primero = null;
		ultimo = null;
		System.out.println("Crea el primero libro de la lista: ");
		Libro libro = leerLibro();
		primero = new Nodo(libro, null);
		ultimo = primero;
		tamanio ++;
		return this;
	}

	public Lista cargarLista() {
		Scanner sc = new Scanner(System.in);
		primero = null;

		Libro [] librito = new Libro [3];
		librito [0] = new Libro ("Muerte anunciada" , "Marquez" , "Ficcion");
		librito [1] = new Libro ("Lobo Estepario" , "Hesse", "Drama");
		librito [2] = new Libro ("Lalala" , "Yoni" , "Comedia");

		for (int i = 0; i < librito.length; i++) {
			Nodo nuevo = new Nodo (librito[i]);

			if (primero == null) {
				primero = nuevo;
				ultimo = nuevo;

			}else {
				ultimo.enlace= nuevo;
				ultimo = nuevo;
			}
			tamanio ++;
		}
		return this;
	}

	public void mostrarLista() {
		Nodo aux = primero;
		if (esVacia()) {
			System.out.println("La lista esta vacia");
			return;
		}
		int i = 1;
		while(aux != null) {
			System.out.println(i + ". " + aux.libro.toString()); 
			aux = aux.enlace;
			i++;
		}
		System.out.println("Numero de libros: " + tamanio);
	}

	public Lista  insertarPorInicio() {
		Scanner consola = new Scanner(System.in);
		Nodo nuevo;
		char opcion = 'S';

		while (opcion != 'N') {
			if (opcion != 'N') {
				nuevo = new Nodo(leerLibro());
				nuevo.enlace = primero;
				primero = nuevo;
				tamanio++;
			}

			System.out.print("Desea registrar otro estudiante: (N/S): ");
			opcion = consola.nextLine().toUpperCase().charAt(0); 

		}
		return this;
	}

	public Lista insertarPorFinal() {
		Scanner consola = new Scanner(System.in);
		Nodo nuevo;
		char opcion = 'S';
		while (opcion != 'N') {
			if (opcion != 'N') {
				nuevo = new Nodo(leerLibro());
				ultimo.enlace = nuevo;
				ultimo = nuevo;
				tamanio++;
			}
		}
		System.out.print("Desea registrar otro estudiante: (N/S): ");
		opcion = consola.nextLine().toUpperCase().charAt(0); 
	return this;

}
}

/* 
	public void mostrarLista () {
		NodoEst guia = primero;
		int i=0;
		while (guia != null) {
			System.out.printf((i+1)+".|Código: %s |Nombre: %s|Apellidos: %s|Peso: %.2f|Talla: %.2f|Edad: %d|Nota1: %s|Nota2: %s|Nota3: %s\n",guia.dato.codigo, guia.dato.nombre, guia.dato.apellidos, guia.dato.peso, guia.dato.talla,guia.dato.edad, guia.dato.notas.nota1,guia.dato.notas.nota2, guia.dato.notas.nota3);
			i++;
			guia = guia.enlace;

		}
		System.out.println("\nHay " + tamaño +" estudiantes");
	}

	public ListaEst insertarPorAlInicio () {
		Scanner consola = new Scanner(System.in);
		NodoEst nuevo;
		char opcion = 'S';

		while (opcion != 'N') {
			if (opcion != 'N') {
				nuevo = new NodoEst(registrarEstudiante());
				nuevo.enlace = primero;
				primero = nuevo;
				tamaño++;
			}

			System.out.print("Desea registrar otro estudiante: (N/S): ");
			opcion = consola.nextLine().toUpperCase().charAt(0); 

		}


		return this;
	}

	public ListaEst insertarPorAlFinal () throws Exception {
		 Scanner consola = new Scanner(System.in);
		    NodoEst nuevo;
		    char opcion = 'S';

		    try {
		        if (this.ultimo == null)
		            throw new Exception("No se puede enlazar porque la lista está vacía (último es NULL).");

		        while (opcion != 'N') {
		            nuevo = new NodoEst(registrarEstudiante());
		            ultimo.enlace = nuevo;
		            ultimo = nuevo;
		            tamaño++;

		            System.out.print("Desea registrar otro estudiante: (N/S): ");
		            opcion = consola.nextLine().toUpperCase().charAt(0);
		        }
		    } catch (Exception e) {
		        System.out.println(e.getMessage());
		    }

		    return this;
		}


	public NodoEst buscarNodo(String referenciaCodigo) {
		NodoEst guia = primero;
		NodoEst encontrado = null;

		while (guia != null) {
			if (guia.dato.codigo.equals(referenciaCodigo)) {
				encontrado = guia;
				return encontrado;
			}

			guia = guia.enlace;
		}

		return encontrado;

	}

	public void InsertarEnListaPorReferencia (String referenciaInsertar) {
		NodoEst encontrado = buscarNodo(referenciaInsertar);
		if (encontrado != null) {
			NodoEst nuevo = new NodoEst(registrarEstudiante());
			nuevo.enlace = encontrado.enlace;
			encontrado.enlace = nuevo;
			tamaño++;
		} else { 
			System.out.println("** EL ESTUDIANTE NO EXISTE ***");
		}

	}


	public void InsertarEnListaPorRPosicion (int posicionInsertar) {

		if (posicionInsertar >= 0 && posicionInsertar <= tamaño) {
			NodoEst nuevo = new NodoEst(registrarEstudiante());
			NodoEst guia = primero;
			if (posicionInsertar == 0) {
				nuevo.enlace = primero;
				primero = nuevo;
			} else if (posicionInsertar == tamaño) {
				ultimo.enlace = nuevo;
				ultimo = nuevo;

			} else {
				for (int i = 0; i < posicionInsertar -1; i++) {
					guia = guia.enlace;
				}

				nuevo.enlace = guia.enlace;
				guia.enlace = nuevo;
			}

			tamaño++;
		} else {
			System.out.println("POSICIÓN INVÁLIDA");
		}

	}


	public void InsertarEnListaAntesPorReferencia (String referenciaCodigo) {
		NodoEst guia = primero;
		NodoEst anterior = null;
		boolean encontrado = false;

		while (guia != null && encontrado == false) {
			encontrado = (guia.dato.codigo.equals(referenciaCodigo));
			if (encontrado == false) {
				anterior = guia;
				guia = guia.enlace;
			}
		}

		if (guia != null) {
			NodoEst nuevo = new NodoEst(registrarEstudiante());
			tamaño ++;
			if (guia == primero) {
				nuevo.enlace = primero;
				primero = nuevo;
			} else {
				anterior.enlace = nuevo;
				nuevo.enlace = guia;
			}
		}
	}

	public void InsertarEnListaAntesPorPosicion (int posicion) {

		if (posicion >= 0 && posicion <= tamaño) {
			NodoEst nuevo = new NodoEst(registrarEstudiante());
			if (posicion == 1) {
				nuevo.enlace = primero;
				primero = nuevo;
			} else {
				NodoEst guia = primero;
				NodoEst anterior = null;
				for (int i = 0; i < posicion -1; i++) {
					anterior = guia;
					guia = guia.enlace;
				}

				anterior.enlace = nuevo;
				nuevo.enlace = guia;
			}
			tamaño ++;
		}


	}

	public void eliminarPorReferencia (String referenciaCodigo) {
		NodoEst guia = primero;
		NodoEst anterior = null;
		boolean encontrado = false;

		while (guia != null && encontrado == false) {
			encontrado = (guia.dato.codigo.equals(referenciaCodigo));
			if (encontrado == false) {
				anterior = guia;
				guia = guia.enlace;
			}
		}

		if (guia != null) {
			tamaño --;
			if (guia == primero) {
				primero = guia.enlace;
			} else {
				anterior.enlace = guia.enlace;
			}
			guia = null;
		}
	}

	public void eliminarPorPosicoin (int posicionEliminar) {
		NodoEst guia = primero;
		NodoEst anterior = null;
		if (posicionEliminar >= 0 && posicionEliminar <= tamaño) {
			if (posicionEliminar == 0) {
				primero = guia.enlace;
			} else {
				for (int i = 0; i < posicionEliminar -1; i++) {
					anterior = guia;
					guia = guia.enlace;
				}
				anterior.enlace = guia.enlace;
			}
			guia = null;
			tamaño --;
		}
	}

	public void actualizarPorReferencia (String codigoReferencia) {
		NodoEst encontrado = buscarNodo(codigoReferencia);
		if (encontrado != null) {
			Scanner consola = new Scanner(System.in);
			System.out.println("ACTUALIZANDO DATOS");
			encontrado.dato = registrarEstudiante();
		}
	}

	public void actualizarPorPosicion (int posicion) {
		if (posicion >= 0 && posicion <= tamaño) {
			if (posicion == 1) {
				primero.dato = registrarEstudiante();
			} else {
				NodoEst guia = primero;
				for (int i = 0; i < posicion -1; i++) {
					guia = guia.enlace;
				}

				guia.dato = registrarEstudiante();
			}
		}
	}

	public void eliminarLista () {
		primero = null;
		ultimo = null;
		tamaño = 0;

	}
}*/

