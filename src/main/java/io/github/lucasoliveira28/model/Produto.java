package io.github.lucasoliveira28.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Produto {

    private Long id;
    private String nome;
    private BigDecimal preco;
    private Integer estoque;

}
