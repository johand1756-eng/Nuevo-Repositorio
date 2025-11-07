package examenListas;

import java.util.Scanner;

public class principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Lista listilla = new Lista();
		int opcion;
		
		do {
			System.out.println(""" 
					************OPCIONES**********
					0. Salir del programa
					1. Crear Lista
					2. Insertar por inicio
					3. Insertar por final
					4. Buscar Nodo
					5. Insertar antes en Lista
					6. Eliminar nodo por referencia
					7. Insertar en Lista
					8. Actualizar Lista por Referencia
					9. Eliminar Lista
					10. Eliminar nodo por posicion
					11. Actuaalizar por posicion
					12. 
					""");
			System.out.print("Opción: ");
			opcion = sc.nextInt();
			switch (opcion) {
			case 0:
				System.out.println("Saliendo del programa");
				break;
			case 1:
				System.out.println("Creando Lista");
				listilla.crearLista();
				break;
			case 2:
				System.out.println("Insertamos por inicio");
				listilla.insertarPorInicio();
				listilla.mostrarLista();
				break;

			case 3: 
				System.out.println("Insertamos por final");
				listilla.insertarPorFinal();
				listilla.mostrarLista();
				break;

			case 4:
				System.out.println("Buscar Nodo");
				System.out.println("Digite el nodo a buscar: ");
				int buscar = sc.nextInt();
				Nodo analizar = listilla.buscarNodo(buscar);
				if (analizar != null) {
					System.out.println("Nodo encontrado");
				} else {
					System.out.println("Nodo no encontrado");
				}
				break;

			case 5:
				System.out.println("Insertar antes de lista");
				System.out.println("Digite el valor a insertar: ");
				int insertarAntes = sc.nextInt();
				Nodo analizarAntes = listilla.buscarNodo(insertarAntes);
				if (analizarAntes != null) {
					System.out.println("Nodo encontrado");
					listilla.insertarAntesEnListaPorReferencia(insertarAntes);
					listilla.mostrarLista();
				} else {
					System.out.println("Nodo no encontrado");
				}
				break;

			case 6:
				System.out.println("Eliminar nodo");
				System.out.println("Digite el valor a eliminar: ");
				int valorEliminar = sc.nextInt();
				Nodo nodoEliminar = listilla.buscarNodo(valorEliminar);
				if (nodoEliminar != null) {
					System.out.println("NODO A ELIMINAR");
					listilla.eliminarNodoPorReferencia(valorEliminar);
					listilla.mostrarLista();
					System.out.println("Nodo eliminado");
				} else {
					System.out.println("Nodo no encontrado");
				}
				break;

			case 7:
				System.out.println("Insertar en Lista");
				System.out.println("Digite el valor del nodo en donde insertar: ");
				int datoDondeInsertar = sc.nextInt();
				Nodo nodoInsertar = listilla.buscarNodo(datoDondeInsertar);
				if (nodoInsertar != null) {
					System.out.println("NODO A INSERTAR");
					listilla.insertarEnLista(datoDondeInsertar);
					listilla.mostrarLista();
				} else {
					System.out.println("Nodo no encontrado");
				}

			case 8:
				System.out.println("Actualizar por referencia");
				System.out.println("Digite el valor del nodo a actualizar: ");
				int datoActualizar = sc.nextInt();
				Nodo nodoActualizado = listilla.buscarNodo(datoActualizar);
				if (nodoActualizado != null) {
					System.out.println("NODO ENCONTRADO");
					listilla.actualizarPorReferencia(datoActualizar);
					listilla.mostrarLista();
				} else {
					System.out.println("Nodo no encontrado");
				}
				
				break;

			case 9: 
				listilla.eliminarLista();
				listilla.mostrarLista();
				System.out.println("Lista Eliminada");
				
				break;
			
			case 10:
				System.out.println("Eliminar nodo por posicion");
				System.out.println("Digite una posicion a eliminar: ");
				int valorEliminarPosicion = sc.nextInt();
					listilla.eliminarPorPosicion(valorEliminarPosicion);
					listilla.mostrarLista();
					System.out.println("Nodo eliminado");
				break;
				
			case 11:
				System.out.println("Actualizar por posicion");
				System.out.println("Digite la posicion a actualizar");
				int posicionActualizar = sc.nextInt();
				listilla.actualizarPorPosicion(posicionActualizar);
				listilla.mostrarLista();
				break;
			default:
				System.out.println("Opcion invalida");
				break;
			}
		} while (opcion != 0);
	}

}

