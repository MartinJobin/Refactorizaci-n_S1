
package repositorio;

import modelo.Pedido;
import java.util.ArrayList;
import java.util.List;

// Implementacion del repositorio utilizando memoria
public class PedidoRepositorioMemoria implements PedidoRepositorio {

    private final List<Pedido> pedidos = new ArrayList<>();

    @Override
    public void guardar(Pedido pedido) {

        if (pedido == null) {
            throw new IllegalArgumentException("El pedido no puede ser nulo.");
        }

        pedidos.add(pedido);
    }

    @Override
    public List<Pedido> listarTodos() {
        return List.copyOf(pedidos);
    }
}
