package servicio;

public final class ResumenPedido {

    private final double subtotal;
    private final double descuento;
    private final double subtotalConDescuento;
    private final double iva;
    private final double envio;
    private final double total;

    public ResumenPedido(double subtotal, double descuento, double subtotalConDescuento,
                         double iva, double envio, double total) {
        this.subtotal = subtotal;
        this.descuento = descuento;
        this.subtotalConDescuento = subtotalConDescuento;
        this.iva = iva;
        this.envio = envio;
        this.total = total;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDescuento() {
        return descuento;
    }

    public double getSubtotalConDescuento() {
        return subtotalConDescuento;
    }

    public double getIva() {
        return iva;
    }

    public double getEnvio() {
        return envio;
    }

    public double getTotal() {
        return total;
    }
}
