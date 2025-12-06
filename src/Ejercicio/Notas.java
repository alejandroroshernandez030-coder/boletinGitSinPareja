package Ejercicio;

import java.util.Scanner;

public class Notas {
public static void ejecutar() {

    Scanner sc = new Scanner(System.in);

    System.out.print("¿Cuántos alumnos hay?: ");
    int alumnos = sc.nextInt();

    double suma = 0;

    for (int i = 1; i <= alumnos; i++) {
        System.out.print("Introduce la nota del alumno " + i + ": ");
        double nota = sc.nextDouble();
        suma += nota;
    }

    double media = suma / alumnos;

    System.out.println("La media de la clase es: " + media);
}
}
