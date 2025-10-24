package ecommerce;

public class TarjetaCredito implements Pago, PagoConDescuento {
    private final String ultimos4;

    public TarjetaCredito(String ultimos4) {
        this.ultimos4 = ultimos4;
    }

    @Override
    public boolean procesarPago(double monto) {
        double conDescuento = aplicarDescuento(monto);
        System.out.println("Tarjeta ****" + ultimos4 + " procesó $" + conDescuento);
        return conDescuento > 0;
    }

    @Override
    public double aplicarDescuento(double monto) {
        return monto * 0.95;
    }
}