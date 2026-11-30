package io.github.lucasoliveira28.repository.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@Entity
@Table(name = "PRODUTOS")
public class ProdutoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "preco", precision = 8, scale = 2)
    private BigDecimal preco;

    @Column(name = "estoque")
    private Integer estoque;

    @OneToMany(mappedBy = "produto")
    private List<PedidoEntity> pedidos;

    public void atualizarEstoque(Integer quantidade){
        if (quantidade <= this.estoque){
            this.estoque -= quantidade;
        }
    }

}
