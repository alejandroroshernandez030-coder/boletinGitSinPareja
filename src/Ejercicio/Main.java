import Ejercicio.Calculadora;
import Ejercicio.Figuras;
import Ejercicio.Notas;
import Ejercicio.Primos;

public static void main(String[] args) {
    System.out.println("Práctica de Git: ejercicio 2");
    int opcion = 0;
    Scanner sc = new Scanner(System.in);

    do {
        System.out.println("\nInserte una opción:");
        System.out.println("\t1 - CALCULADORA NÚMEROS" +
                "\n\t2 - NUMEROS PRIMOS" +
                "\n\t3 - CALCULADORA FIGURAS" +
                "\n\t4 - CALCULADORA DE NOTAS" +
                "\n\t0 - EXIT\n");

        opcion = sc.nextInt();
        switch (opcion) {
            case 1:
                Calculadora.ejecutar();
                break;
            case 2:
                Primos.ejecutar();
                break;
            case 3:
                Figuras.ejecutar();
                break;
            case 4:
                Notas.ejecutar();
                break;
            case 0:

                System.out.println("Saliendo del programa...");
                break;
            default:
                System.err.println("ERROR: Opción no reconocida.");
        }
    } while (opcion != 0);
}

