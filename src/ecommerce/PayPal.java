package ecommerce;

public class PayPal implements Pago, PagoConDescuento {
    private final String emailCuenta;

    public PayPal(String emailCuenta) {
        this.emailCuenta = emailCuenta;
    }

    @Override
    public boolean procesarPago(double monto) {
        double conDescuento = aplicarDescuento(monto);
        System.out.println("PayPal " + emailCuenta + " cobró $" + conDescuento);
        return conDescuento > 0;
    }

    @Override
    public double aplicarDescuento(double monto) {
        return monto * 0.90;
    }
}