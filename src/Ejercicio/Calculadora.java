
package Ejercicio;
import java.util.Scanner;

 public class Calculadora {


     public static void ejecutar() {

         Scanner sc = new Scanner(System.in);

         System.out.print("Primer número: ");
         double a = sc.nextDouble();

         System.out.print("Operador (+,-,*,/): ");
         char op = sc.next().charAt(0);

         System.out.print("Segundo número: ");
         double b = sc.nextDouble();

         double resultado;

         switch (op) {
             case '+':
                 resultado = a + b;
                 break;
             case '-':
                 resultado = a - b;
                 break;
             case '*':
                 resultado = a * b;
                 break;
             case '/':
                 if (b == 0) {
                     System.out.println("No se puede dividir entre cero");
                     return;
                 }
                 resultado = a / b;
                 break;
             default:
                 System.out.println("Operador inválido");
                 return;
         }

         System.out.println("Resultado: " + resultado);

     }
 }
