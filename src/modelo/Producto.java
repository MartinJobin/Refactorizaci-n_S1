package modelo;

public class Producto {

    // Atributos privados para proteger la informacion del producto
    private final int id;
    private final String nombre;
    private double precio;
    private int stock;

    // Constructor
    public Producto(int id, String nombre, double precio, int stock) {

        if (id <= 0 || nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El id y el nombre del producto son obligatorios.");
        }
        if (precio < 0 || stock < 0) {
            throw new IllegalArgumentException("El precio y el stock no pueden ser negativos.");
        }

        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Metodos getters
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    // Metodo para modificar el precio de forma controlada
    public void setPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }

        this.precio = precio;
    }

    // Metodo para reducir el stock cuando se realiza una compra
    public void reducirStock(int cantidad) {

        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
        }

        if (cantidad > stock) {
            throw new IllegalArgumentException("Stock insuficiente para el producto: " + nombre);
        }

        stock -= cantidad;
    }
}

