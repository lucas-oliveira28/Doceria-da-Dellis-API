package io.github.lucasoliveira28.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Pedido {

    private Long id;
    private Long clienteId;
    private Long produtoId;
    private Integer quantidade;

}
