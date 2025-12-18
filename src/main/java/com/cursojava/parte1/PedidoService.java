package com.cursojava.parte1;

import java.util.List;
import java.util.Optional;

public class PedidoService {

    private List<Pedido> pedidos = List.of(
            new Pedido(1L, "Juan", 120.50, EstadoPedido.PAGADO),
            new Pedido(2L, "Ana", 75.00, EstadoPedido.PENDIENTE),
            new Pedido(3L, "Luis", 210.30, EstadoPedido.CANCELADO));

    public PedidoService() {
    }

    public List<Pedido> listarTodos() {
        return pedidos;
    }

    public Optional<Pedido> buscarPorId(Long id) {
        return pedidos.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    public ResultadoBusqueda buscarDetalle(Long id) {
        return buscarPorId(id).map(ResultadoBusqueda::new)
                .orElseGet(() -> new ResultadoBusqueda("Pedido no encontrado"));
    }
}
