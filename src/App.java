import java.util.Scanner;

import ecommerce.DemoEcommerce;
import excepciones.ConversionCadenaNumero;
import excepciones.DemoExcepciones;
import excepciones.DivisionSegura;
import excepciones.LecturaArchivo;
import excepciones.LecturaArchivoTryWithResources;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String op;
        do {
            System.out.println("\n=== TP8 Launcher ===");
            System.out.println("1) Demo E-commerce");
            System.out.println("2) División segura");
            System.out.println("3) Conversión cadena->número");
            System.out.println("4) Lectura de archivo (finally)");
            System.out.println("5) Lectura de archivo (try-with-resources)");
            System.out.println("6) Excepción personalizada (EdadInvalidaException)");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            op = sc.nextLine().trim();

            try {
                switch (op) {
                    case "1":
                        DemoEcommerce.main(new String[0]);
                        break;
                    case "2":
                        DivisionSegura.ejecutar();
                        break;
                    case "3":
                        ConversionCadenaNumero.ejecutar();
                        break;
                    case "4":

                        LecturaArchivo.leerConFinally("datos.txt");
                        break;
                    case "5":
                        LecturaArchivoTryWithResources.leer("datos.txt");
                        break;
                    case "6":
                        DemoExcepciones.main(new String[0]);
                        break;
                    case "0":
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Opción inválida.");
                }
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getClass().getSimpleName() + " - " + e.getMessage());
            }
        } while (!op.equals("0"));

        sc.close();
    }
}
