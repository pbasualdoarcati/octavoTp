package ecommerce;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pedido implements Pagable {
    private final Cliente cliente;
    private final List<Producto> productos = new ArrayList<>();
    private EstadoPedido estado = EstadoPedido.CREADO;

    public Pedido(Cliente cliente) {
        if (cliente == null)
            throw new IllegalArgumentException("Cliente requerido");
        this.cliente = cliente;
    }

    public void agregarProducto(Producto p) {
        if (p == null)
            throw new IllegalArgumentException("Producto nulo");
        productos.add(p);
        cliente.notificar("Se agregó al pedido: " + p);
    }

    public List<Producto> getProductos() {
        return Collections.unmodifiableList(productos);
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void cambiarEstado(EstadoPedido nuevo) {
        this.estado = nuevo;
        cliente.notificar("El pedido cambió a estado: " + nuevo);
    }

    @Override
    public double calcularTotal() {
        return productos.stream().mapToDouble(Producto::calcularTotal).sum();
    }

    public boolean pagar(Pago metodoPago) {
        double total = calcularTotal();
        boolean aprobado = metodoPago.procesarPago(total);
        if (aprobado)
            cambiarEstado(EstadoPedido.PAGADO);
        return aprobado;
    }
}