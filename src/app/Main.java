package app;

import java.util.Locale;

import modelo.Cliente;
import modelo.Pedido;
import modelo.Producto;
import servicio.CalculadoraPedido;
import servicio.DescuentoRegular;
import servicio.DescuentoVIP;
import servicio.ResumenPedido;
import repositorio.PedidoRepositorio;
import repositorio.PedidoRepositorioMemoria;

public class Main {

    public static void main(String[] args) {

        // Crear productos disponibles
        Producto mouse = new Producto(1, "Mouse", 25.00, 20);
        Producto teclado = new Producto(2, "Teclado", 40.00, 15);
        Producto laptop = new Producto(3, "Laptop", 800.00, 10);
        Producto audifonos = new Producto(4, "Audifonos", 50.00, 12);

        // Crear clientes
        Cliente clienteRegular = new Cliente("0601234567", "Carlos Perez", "Regular");
        Cliente clienteVIP = new Cliente("0607654321", "Maria Lopez", "VIP");

        // Crear el primer pedido: cliente regular
        Pedido pedido1 = new Pedido(1, clienteRegular);
        pedido1.agregarProducto(mouse, 1);
        pedido1.agregarProducto(teclado, 1);

        // Crear el segundo pedido: cliente VIP
        Pedido pedido2 = new Pedido(2, clienteVIP);
        pedido2.agregarProducto(laptop, 1);
        pedido2.agregarProducto(audifonos, 1);

        // Crear las estrategias de descuento
        CalculadoraPedido calculadoraRegular =
                new CalculadoraPedido(new DescuentoRegular());

        CalculadoraPedido calculadoraVIP =
                new CalculadoraPedido(new DescuentoVIP());

        // Crear el repositorio y guardar los pedidos
        PedidoRepositorio repositorio = new PedidoRepositorioMemoria();

        repositorio.guardar(pedido1);
        repositorio.guardar(pedido2);

        // Mostrar los resultados
        System.out.println("========================================");
        System.out.println("       SISTEMA DE GESTION DE PEDIDOS");
        System.out.println("========================================");

        mostrarPedido(pedido1, calculadoraRegular);
        mostrarPedido(pedido2, calculadoraVIP);

        // Mostrar pedidos registrados
        System.out.println("----------------------------------------");
        System.out.println("Pedidos registrados: " + repositorio.listarTodos().size());
        System.out.println("========================================");
    }

    // Metodo para mostrar el detalle y calcular el total de un pedido
    public static void mostrarPedido(Pedido pedido, CalculadoraPedido calculadora) {

        ResumenPedido resumen = calculadora.calcularResumen(pedido);

        System.out.println("\n----------------------------------------");
        System.out.println("PEDIDO Nro.: " + pedido.getNumeroPedido());
        System.out.println("Cliente: " + pedido.getCliente().getNombre());
        System.out.println("Tipo: " + pedido.getCliente().getTipo());

        System.out.println("\nProductos:");
        System.out.print(calculadora.obtenerDetalleProductos(pedido));

        System.out.println("----------------------------------------");
        System.out.printf(Locale.US, "Subtotal:               $%.2f%n", resumen.getSubtotal());
        System.out.printf(Locale.US, "Descuento:              $%.2f%n", resumen.getDescuento());
        System.out.printf(Locale.US, "Subtotal con descuento: $%.2f%n", resumen.getSubtotalConDescuento());
        System.out.printf(Locale.US, "IVA (15%%):              $%.2f%n", resumen.getIva());
        System.out.printf(Locale.US, "Envio:                  $%.2f%n", resumen.getEnvio());
        System.out.printf(Locale.US, "TOTAL A PAGAR:          $%.2f%n", resumen.getTotal());
        System.out.println("----------------------------------------");
    }
}
