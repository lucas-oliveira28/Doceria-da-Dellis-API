package io.github.lucasoliveira28.model.service;

import io.github.lucasoliveira28.model.Pedido;
import io.github.lucasoliveira28.repository.ClienteRepository;
import io.github.lucasoliveira28.repository.PedidoRepository;
import io.github.lucasoliveira28.repository.ProdutoRepository;
import io.github.lucasoliveira28.repository.entities.ClienteEntity;
import io.github.lucasoliveira28.repository.entities.PedidoEntity;
import io.github.lucasoliveira28.repository.entities.ProdutoEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public Pedido cadastrar(Pedido pedido){

        ProdutoEntity produtoEntity = produtoRepository.getReferenceById(pedido.getProdutoId());

        pedido.setPrecoTotal(produtoEntity.getPreco().multiply(BigDecimal.valueOf(pedido.getQuantidade())));

        PedidoEntity pedidoEntity = converter(pedido);

        pedidoEntity.getProduto().atualizarEstoque(pedido.getQuantidade());

        PedidoEntity pedidoSalvo = pedidoRepository.save(pedidoEntity);

        return converter(pedidoSalvo);
    }

    public Pedido buscarPorId(Long id){

        Optional<PedidoEntity> pedido = pedidoRepository.findById(id);

        return pedido.map(this::converter).orElse(null);

    }

    public List<Pedido> buscarTodos(){

        return pedidoRepository.findAll().stream().map(this::converter).toList();

    }

    public void deletar(Long id){
        pedidoRepository.deleteById(id);
    }

    private Pedido converter(PedidoEntity pedidoEntity){

        return Pedido.builder()
                .id(pedidoEntity.getId())
                .clienteId(pedidoEntity.getCliente().getId())
                .produtoId(pedidoEntity.getProduto().getId())
                .quantidade(pedidoEntity.getQuantidade())
                .precoTotal(pedidoEntity.getPrecoTotal())
                .build();
    }

    private PedidoEntity converter(Pedido pedido){

        return PedidoEntity.builder()
                .cliente(clienteRepository.getReferenceById(pedido.getClienteId()))
                .produto(produtoRepository.getReferenceById(pedido.getProdutoId()))
                .quantidade(pedido.getQuantidade())
                .precoTotal(pedido.getPrecoTotal())
                .build();
    }
}
