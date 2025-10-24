package excepciones;

import java.util.Scanner;

public class ConversionCadenaNumero {

    public static void ejecutar() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Ingrese un entero: ");
            String txt = sc.nextLine();
            try {
                int valor = Integer.parseInt(txt); 
                System.out.println("Valor convertido: " + valor);
            } catch (NumberFormatException e) {
                System.out.println("Formato inválido. Debe ser entero. " + e.getMessage());
            }
        }
    }
}