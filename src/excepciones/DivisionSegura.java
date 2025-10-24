package excepciones;

import java.util.Scanner;

public class DivisionSegura {

    public static void ejecutar() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Numerador: ");
            int a = sc.nextInt();
            System.out.print("Denominador: ");
            int b = sc.nextInt();

            try {
                int r = a / b; // puede lanzar ArithmeticException
                System.out.println("Resultado: " + r);
            } catch (ArithmeticException e) {
                System.out.println("No se puede dividir por cero: " + e.getMessage());
            } finally {
                System.out.println("Bloque finally: división finalizada.");
            }
        }
    }
}