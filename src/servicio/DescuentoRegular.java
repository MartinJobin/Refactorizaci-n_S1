package servicio;

// Estrategia de descuento para clientes regulares
public class DescuentoRegular implements EstrategiaDescuento {

    private static final double PORCENTAJE_DESCUENTO = 0.05;

    @Override
    public double calcularDescuento(double subtotal) {
        return subtotal * PORCENTAJE_DESCUENTO;
    }
}
