package servicio;

import modelo.Pedido;
import modelo.DetallePedido;
import utilidades.CalculadoraCostos;

public class CalculadoraPedido {

    // Estrategia de descuento recibida desde el exterior
    private final EstrategiaDescuento estrategiaDescuento;

    // Constructor
    public CalculadoraPedido(EstrategiaDescuento estrategiaDescuento) {
        if (estrategiaDescuento == null) {
            throw new IllegalArgumentException("La estrategia de descuento es obligatoria.");
        }

        this.estrategiaDescuento = estrategiaDescuento;
    }

    // Calcular subtotal del pedido
    public double calcularSubtotal(Pedido pedido) {
        return pedido.calcularSubtotal();
    }

    // Calcular descuento
    public double calcularDescuento(Pedido pedido) {
        return estrategiaDescuento.calcularDescuento(
            pedido.calcularSubtotal()
        );
    }

    // Calcular subtotal con descuento
    public double calcularSubtotalConDescuento(Pedido pedido) {
        return calcularSubtotal(pedido) - calcularDescuento(pedido);
    }

    // Centraliza todos los calculos monetarios del pedido.
    public ResumenPedido calcularResumen(Pedido pedido) {
        validarPedido(pedido);

        double subtotal = calcularSubtotal(pedido);
        double descuento = estrategiaDescuento.calcularDescuento(subtotal);
        double subtotalConDescuento = subtotal - descuento;
        double iva = CalculadoraCostos.calcularIVA(subtotalConDescuento);
        double envio = CalculadoraCostos.calcularEnvio(subtotal);
        double total = subtotalConDescuento + iva + envio;

        return new ResumenPedido(
            subtotal, descuento, subtotalConDescuento, iva, envio, total
        );
    }

    // Obtener detalle de los productos
    public String obtenerDetalleProductos(Pedido pedido) {

        StringBuilder detalle = new StringBuilder();

        validarPedido(pedido);

        for (DetallePedido item : pedido.getDetalles()) {
            detalle.append(item.getProducto().getNombre())
                   .append(" x ")
                   .append(item.getCantidad())
                   .append("\n");
        }

        return detalle.toString();
    }

    private void validarPedido(Pedido pedido) {
        if (pedido == null) {
            throw new IllegalArgumentException("El pedido es obligatorio.");
        }
    }
}
