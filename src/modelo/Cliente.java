package modelo;

public class Cliente {

    // Atributos privados
    private final String identificacion;
    private final String nombre;
    private final String tipo;

    // Constructor
    public Cliente(String identificacion, String nombre, String tipo) {

        if (identificacion == null || identificacion.isBlank()
                || nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Los datos del cliente son obligatorios.");
        }

        if (tipo == null
                || (!tipo.equalsIgnoreCase("Regular") && !tipo.equalsIgnoreCase("VIP"))) {
            throw new IllegalArgumentException("Tipo de cliente no valido.");
        }

        this.identificacion = identificacion;
        this.nombre = nombre;
        this.tipo = tipo;
    }

    // Metodos getters
    public String getIdentificacion() {
        return identificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }
}
