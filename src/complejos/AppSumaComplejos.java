package complejos;

import java.util.Scanner;
import java.util.Random;

public class AppSumaComplejos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random aleatorio = new Random();

        System.out.print("Ingrese la cantidad de números complejos: ");
        int cantidad = sc.nextInt();

        NumeroComplejo[] lista = new NumeroComplejo[cantidad];
        NumeroComplejo suma = new NumeroComplejo(0, 0);

        System.out.println("\nNúmeros generados:");
        for (int i = 0; i < cantidad; i++) {
            int real = aleatorio.nextInt(21) - 10;
            int imaginaria = aleatorio.nextInt(21) - 10;
            lista[i] = new NumeroComplejo(real, imaginaria);
            System.out.println((i + 1) + ": " + lista[i]);
            suma = suma.sumar(lista[i]);
        }

        System.out.println("\nSuma total: " + suma);
    }
}
