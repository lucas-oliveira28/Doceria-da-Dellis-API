package io.github.lucasoliveira28.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Cliente {

    private Long id;
    private String nome;
    private LocalDate clienteDesde;

}
