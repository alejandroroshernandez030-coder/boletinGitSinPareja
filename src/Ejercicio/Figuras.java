package Ejercicio;

import java.util.Scanner;

public class Figuras {
    public static void ejecutar() {

        Scanner sc = new Scanner(System.in);

    System.out.println("\nElige una figura para calcular su área:");
    System.out.println("1 - Círculo");
    System.out.println("2 - Cuadrado");
    System.out.println("3 - Triángulo");

    int opcion = sc.nextInt();
    double area;

    switch (opcion) {
        case 1:
            System.out.print("Introduce el radio: ");
            double radio = sc.nextDouble();
            area = Math.PI * Math.pow(radio, 2);
            System.out.println("Área del círculo: " + area);
            break;

        case 2:
            System.out.print("Introduce el lado: ");
            double lado = sc.nextDouble();
            area = lado * lado;
            System.out.println("Área del cuadrado: " + area);
            break;

        case 3:
            System.out.print("Introduce la base: ");
            double base = sc.nextDouble();
            System.out.print("Introduce la altura: ");
            double altura = sc.nextDouble();
            area = (base * altura) / 2;
            System.out.println("Área del triángulo: " + area);
            break;

        default:
            System.out.println("Opción inválida.");
    }
}
}
