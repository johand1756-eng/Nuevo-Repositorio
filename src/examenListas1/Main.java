package examenListas1;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Lista listilla = new Lista();
		int opcion;

		do {
			System.out.println("""
					======MENU DE OPCIONES======
					0. Salir del programa
					1. Crear Lista
					2. Insertar por inicio
					3. Insertar por final
					4. Insertar en Lista
					5. Insertar antes en Lista
					6. Actualizar por referencia
					7. Actualizar por posicion
					8. Eliminar por referencia
					9. Eliminar por posicion
					10. Invertir Lista
					11. Eliminado Lista
					""");
			System.out.println("Opcion: ");
			opcion = sc.nextInt();

			switch (opcion) {
			case 0:
				System.out.println("Saliendo del programa");
				break;
			case 1: 
				System.out.println("CREAR LISTA");
				listilla.crearLista();
				break;

			case 2:
				System.out.println("INSERTANDO POR INICIO");
				listilla.insertarPorInicio();
				listilla.mostrarLista();
				break;

			case 3: 
				System.out.println("INSERTANDO POR FINAL");
				listilla.insertarPorFinal();
				listilla.mostrarLista();
				break;
			case 4: 
				System.out.println("INSERTANDO POR LISTA");
				System.out.println("Dato del nodo en el cual insertar: ");
				int datoInsertar = sc.nextInt();
				Nodo nodoInsertar = listilla.buscarNodo(datoInsertar);
				if (nodoInsertar != null) {
					System.out.println("NODO A INSERTAR");
					listilla.insertarEnLista(datoInsertar);
					listilla.mostrarLista();
				} else {
					System.out.println("Nodo no encontrado");
				}
				break;

			case 5: 
				System.out.println("INSERTANDO ANTES EN LISTA");
				System.out.println("Digite el valor del nodo en donde insertar: ");
				int datoInsertarAntes = sc.nextInt();
				Nodo nodoInsertarAntes = listilla.buscarNodo(datoInsertarAntes);
				if (nodoInsertarAntes != null) {
					System.out.println("NODO A INSERTAR");
					listilla.insertarEnLista(datoInsertarAntes);
					listilla.mostrarLista();
				} else {
					System.out.println("Nodo no encontrado");
				}
				break;
			case 6:
				System.out.println("ACTUALIZANDO POR REFERENCIA");
				System.out.println("Digite el valor del nodo a actualizar: ");
				int datoActualizar = sc.nextInt();
				Nodo nodoActualizar = listilla.buscarNodo(datoActualizar);
				if (nodoActualizar != null) {
					System.out.println("NODO A ACTUALIZAR");
					listilla.actualizarPorReferencia(datoActualizar);
					listilla.mostrarLista();
				} else {
					System.out.println("Nodo no encontrado");
				}
				break;
			case 7: 
				System.out.println("ACTUALIZANDO POR POSICION");
				System.out.println("Digite la posicion a actualizar: ");
				int posicionActualizar = sc.nextInt();
				listilla.actualizarPorPosicion(posicionActualizar);
				listilla.mostrarLista();
				break;
			case 8: 
				System.out.println("ELIMINADO POR REFERENCIA");
				System.out.println("Digite el valor del nodo a eliminar: ");
				int datoEliminar = sc.nextInt();
				Nodo nodoEliminar = listilla.buscarNodo(datoEliminar);
				if (nodoEliminar != null) {
					System.out.println("NODO A ELIMINAR");
					listilla.eliminarPorReferencia(datoEliminar);
					listilla.mostrarLista();
				} else {
					System.out.println("Nodo no encontrado");
				}
				break;
			case 9:
				System.out.println("ELIMNANDO NODO POR POSICION");
				System.out.println("Digiste la posicion del nod a eliminar: ");
				int posicionEliminar = sc.nextInt();
				listilla.eliminarPorPosicion(posicionEliminar);
				listilla.mostrarLista();
				break;

			case 10: 
				System.out.println("INVERTIENDO LISTA");
				listilla.invertirLista();
				listilla.mostrarLista();
				break;
			case 11: 
				System.out.println("ELIMINADO LISTA");
				listilla.eliminarLista();
				listilla.mostrarLista();
				break;

			default:
				System.out.println("OPCION INVALIDA");
				break;
			}
		} while (opcion != 0);
	}

}
