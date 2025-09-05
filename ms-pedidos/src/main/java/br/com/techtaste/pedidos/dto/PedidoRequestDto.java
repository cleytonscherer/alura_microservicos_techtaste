package br.com.techtaste.pedidos.dto;

import br.com.techtaste.pedidos.model.ItemPedido;

import java.util.List;

public record PedidoRequestDto(
        String  cpf,
        List<ItemPedido> itens
) {

}
