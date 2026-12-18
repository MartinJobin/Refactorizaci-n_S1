package repositorio;

import modelo.Pedido;
import java.util.List;

// Contrato para las operaciones de almacenamiento de pedidos
public interface PedidoRepositorio {

    void guardar(Pedido pedido);

    List<Pedido> listarTodos();
}

