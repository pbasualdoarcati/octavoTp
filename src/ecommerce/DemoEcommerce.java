package ecommerce;

public class DemoEcommerce {
    public static void main(String[] args) {
        Cliente cli = new Cliente("Ana", "ana@mail.com");
        Pedido pedido = new Pedido(cli);

        pedido.agregarProducto(new Producto("Mouse", 12_000));
        pedido.agregarProducto(new Producto("Teclado", 25_000));

        Pago metodo = new TarjetaCredito("1234");
        boolean ok = pedido.pagar(metodo);
        System.out.println("Pago aprobado? " + ok);
        System.out.println("Total sin descuento: $" + pedido.calcularTotal());

        pedido.cambiarEstado(EstadoPedido.ENVIADO);
    }
}