package Ejercicio;

import java.util.Scanner;

public class Primos {

public static void ejecutar() {
    Scanner sc = new Scanner(System.in);

    System.out.print("Introduce un número: ");
    int num = sc.nextInt();

    if (esPrimo(num)) {
        System.out.println(num + " es un número primo.");
    } else {
        System.out.println(num + " NO es un número primo.");
    }
}

private static boolean esPrimo(int n) {
    if (n <= 1) return false;
    if (n == 2) return true;
    if (n % 2 == 0) return false;

    for (int i = 3; i * i <= n; i += 2) {
        if (n % i == 0) return false;
    }
    return true;
}
}