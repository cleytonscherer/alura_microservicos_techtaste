package br.com.techtaste.pedidos.dto;

import br.com.techtaste.pedidos.model.ItemPedido;
import br.com.techtaste.pedidos.model.StatusPedido;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record PedidoResponseDto(
        UUID        id,
        StatusPedido status,
        String      cpf,
        List<ItemPedido> itens,
        BigDecimal  valorTotal,
        LocalDate   data
) {
}
