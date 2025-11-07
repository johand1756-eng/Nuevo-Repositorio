package examenListasObjetos;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Lista libro = new Lista(); 
		int opcion;
		
		do {
			System.out.println("""
					======= MENÚ DE OPCIONES ==========
					0. Salir del programa
					1. Agregar Libro
					2. Cargar Lista
					3. Insertar Por Inicio
					4. Insertar por final
					5.
					6.
					7.
					""");
			System.out.println("Opcion: ");
			opcion = sc.nextInt();
			
			switch (opcion) {
			case 0:
					System.out.println("Saliendo del programa");
				break;
				
			case 1:
				System.out.println("AGREGANDO LIBRO");
				libro.crearListaLibro();
				break;

			case 2: 
				System.out.println("LISTA CARGADA");
				libro.cargarLista();
				libro.mostrarLista();
				break;
				
			case 3: 
				System.out.println("INSERTAR LIBRO POR INICIO");
				libro.insertarPorInicio();
				libro.mostrarLista();
				break;
				
			case 4: 
				System.out.println("INSERTAR LIBRO POR FINAL");
				libro.insertarPorFinal();
				libro.mostrarLista();
			default:
				break;
			}
			
		} while (opcion != 0);
	}

}
