package com.cursojava.parte1;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        PedidoService service = new PedidoService();

        System.out.println("=== LISTADO DE PEDIDOS ===");
        service.listarTodos().stream().forEach(System.out::println);

        System.out.println("\n=== BUSCAR PEDIDO EXISTENTE ===");
        service.buscarPorId(1L)
                .ifPresentOrElse(
                        p -> System.out.println("Encontrado: " + p),
                        () -> System.out.println("No encontrado"));

        System.out.println("\n=== BUSCAR PEDIDO INEXISTENTE ===");
        ResultadoBusqueda res = service.buscarDetalle(99L);
        if (res.getPedido() != null) {
            System.out.println("Detalle: " + res.getPedido());
        } else {
            System.out.println("Error: " + res.getMensajeError());
        }

        List<Pedido> pedidos = service.listarTodos();
        double total = service.listarTodos().stream().mapToDouble(Pedido::getImporte).sum();

        String informe = """
                ==== INFORME ====
                Total pedidos: %d
                Importe total: %s
                """.formatted(pedidos.size(), total);
        System.out.println("\n" + informe);

    }
}
