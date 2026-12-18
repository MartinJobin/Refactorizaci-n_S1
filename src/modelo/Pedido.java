package modelo;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    // Atributos privados
    private final int numeroPedido;
    private final Cliente cliente;
    private final List<DetallePedido> detalles;

    // Constructor
    public Pedido(int numeroPedido, Cliente cliente) {

        if (numeroPedido <= 0 || cliente == null) {
            throw new IllegalArgumentException("Datos del pedido no validos.");
        }

        this.numeroPedido = numeroPedido;
        this.cliente = cliente;
        this.detalles = new ArrayList<>();
    }

    // Agregar productos al pedido
    public void agregarProducto(Producto producto, int cantidad) {

        if (producto == null) {
            throw new IllegalArgumentException("El producto es obligatorio.");
        }

        DetallePedido detalle = new DetallePedido(producto, cantidad);
        producto.reducirStock(cantidad);
        detalles.add(detalle);
    }

    // Obtener numero del pedido
    public int getNumeroPedido() {
        return numeroPedido;
    }

    // Obtener cliente
    public Cliente getCliente() {
        return cliente;
    }

    // Retorna una copia inmutable para proteger el contenido del pedido.
    public List<DetallePedido> getDetalles() {
        return List.copyOf(detalles);
    }

    // Calcular subtotal
    public double calcularSubtotal() {

        double subtotal = 0;

        for (DetallePedido detalle : detalles) {
            subtotal += detalle.calcularSubtotal();
        }

        return subtotal;
    }
}
