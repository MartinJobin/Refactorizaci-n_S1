package utilidades;

public final class CalculadoraCostos {

    // Porcentaje de IVA establecido para el ejercicio
    private static final double IVA = 0.15;

    // Costo de envio de ejemplo
    private static final double COSTO_ENVIO = 5.00;

    // Monto minimo para obtener envio gratuito
    private static final double MONTO_ENVIO_GRATIS = 100.00;

    private CalculadoraCostos() {
        // Evita crear instancias de una clase que solo contiene utilidades.
    }

    // Calcular IVA
    public static double calcularIVA(double subtotal) {
        validarMonto(subtotal);
        return subtotal * IVA;
    }

    // Calcular costo de envio
    public static double calcularEnvio(double subtotal) {
        validarMonto(subtotal);
        return subtotal >= MONTO_ENVIO_GRATIS ? 0 : COSTO_ENVIO;
    }

    private static void validarMonto(double monto) {
        if (monto < 0) {
            throw new IllegalArgumentException("El monto no puede ser negativo.");
        }
    }
}
