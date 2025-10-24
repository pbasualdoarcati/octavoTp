package excepciones;

public class DemoExcepciones {

    // Checked: se declara con throws si se propaga
    public static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 120) {
            throw new EdadInvalidaException("Edad inválida: " + edad);
        }
    }

    public static void main(String[] args) {
        // 1) División segura
        // DivisionSegura.ejecutar();

        // 2) Conversión
        // ConversionCadenaNumero.ejecutar();

        // 3) Lectura de archivo con manejo clásico
        // LecturaArchivo.leerConFinally("datos.txt");

        // 4) Lectura con try-with-resources
        // LecturaArchivoTryWithResources.leer("datos.txt");

        // 5) Excepción personalizada
        try {
            validarEdad(25);
            System.out.println("Edad válida.");
            validarEdad(130); // dispara la excepción
        } catch (EdadInvalidaException e) {
            System.out.println("Capturada EdadInvalidaException: " + e.getMessage());
        } finally {
            System.out.println("Fin de demo de excepciones.");
        }
    }
}