package servicio;

// Estrategia de descuento para clientes VIP
public class DescuentoVIP implements EstrategiaDescuento {

    private static final double PORCENTAJE_DESCUENTO = 0.15;

    @Override
    public double calcularDescuento(double subtotal) {
        return subtotal * PORCENTAJE_DESCUENTO;
    }
}
