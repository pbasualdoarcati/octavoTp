package ecommerce;

public class Cliente implements Notificable {
    private final String nombre;
    private final String email;

    public Cliente(String nombre, String email) {
        if (nombre == null || nombre.isBlank())
            throw new IllegalArgumentException("Nombre inválido");
        if (email == null || email.isBlank())
            throw new IllegalArgumentException("Email inválido");
        this.nombre = nombre;
        this.email = email;
    }

    @Override
    public void notificar(String mensaje) {
        System.out.println("[Aviso a " + nombre + " <" + email + ">] " + mensaje);
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }
}