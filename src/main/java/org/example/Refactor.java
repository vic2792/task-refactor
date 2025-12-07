package org.example;

import java.util.Scanner;

public class Refactor {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option;

        do {
            System.out.println("Elige una opción:");
            System.out.println("1. Sumatorio");
            System.out.println("2. Media");
            System.out.println("3. Salir");
            option = scanner.nextInt();
            scanner.nextLine();

            if (option == 1) {
                int n1 = pedirEnteroPositivo(scanner);

                int sumatorio = calcularSumatorio(n1);

                System.out.println("El sumatorio es " + sumatorio);

            } else if (option == 2) {
                int n2 = pedirEnteroPositivo(scanner);

                int sum = 0;
                for (int n3 = 0; n3 < n2; n3++) {
                    System.out.print("Introduce un número:");
                    sum += scanner.nextInt();
                    scanner.nextLine();
                }

                System.out.println("La media es " + (sum / (double) n2));

            } else if (option == 3) {
                System.out.println("Saliendo...");
            } else {
                System.out.println("Opción inválida");
            }

        } while (option != 3);

        scanner.close();
    }

    public static int pedirEnteroPositivo(Scanner scanner) {
        int n;
        do {
            System.out.print("Introduce un entero positivo: ");
            n = scanner.nextInt();
            scanner.nextLine();
        } while (n <= 0);
        return n;
    }

    public static int calcularSumatorio(int n) {
        int sumatorio = 0;
        for (int i = 1; i <= n; i++) {
            sumatorio += i;
        }
        return sumatorio;
    }
}

