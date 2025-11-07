package puntos;

import java.util.Random;
import java.util.Scanner;

public class AppDistancia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Cantidad de puntos: ");
        int n = sc.nextInt();

        Punto[] p2D = new Punto[n];
        Punto3D[] p3D = new Punto3D[n];

        System.out.println("\n--- Puntos 2D ---");
        for (int i = 0; i < n; i++) {
            double x = Math.round((rand.nextDouble() * 20 - 10) * 100.0) / 100.0;
            double y = Math.round((rand.nextDouble() * 20 - 10) * 100.0) / 100.0;
            p2D[i] = new Punto(x, y);
            System.out.println("Punto " + (i + 1) + ": " + p2D[i]);
            System.out.println("Distancia al origen: " + String.format("%.2f", p2D[i].distanciaAlOrigen()));
        }

        System.out.println("\n--- Puntos 3D ---");
        for (int i = 0; i < n; i++) {
            double x = Math.round((rand.nextDouble() * 20 - 10) * 100.0) / 100.0;
            double y = Math.round((rand.nextDouble() * 20 - 10) * 100.0) / 100.0;
            double z = Math.round((rand.nextDouble() * 20 - 10) * 100.0) / 100.0;
            p3D[i] = new Punto3D(x, y, z);
            System.out.println("Punto " + (i + 1) + ": " + p3D[i]);
            System.out.println("Distancia al origen: " + String.format("%.2f", p3D[i].distanciaAlOrigen()));
        }

        Punto lejos2D = p2D[0];
        int numLejos2D = 1;

        for (int i = 1; i < n; i++) {
            if (p2D[i].distanciaAlOrigen() > lejos2D.distanciaAlOrigen()) {
                lejos2D = p2D[i];
                numLejos2D = i + 1;
            }
        }

        Punto3D lejos3D = p3D[0];
        int numLejos3D = 1;

        for (int i = 1; i < n; i++) {
            if (p3D[i].distanciaAlOrigen() > lejos3D.distanciaAlOrigen()) {
                lejos3D = p3D[i];
                numLejos3D = i + 1;
            }
        }

        System.out.println("\n--- Resultados ---");
        System.out.println("Punto 2D más lejano: Punto " + numLejos2D + " " + lejos2D);
        System.out.println("Distancia: " + String.format("%.2f", lejos2D.distanciaAlOrigen()));

        System.out.println("Punto 3D más lejano: Punto " + numLejos3D + " " + lejos3D);
        System.out.println("Distancia: " + String.format("%.2f", lejos3D.distanciaAlOrigen()));
    }
}
