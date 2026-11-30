package io.github.lucasoliveira28.model.service;

import io.github.lucasoliveira28.model.Pedido;
import io.github.lucasoliveira28.repository.PedidoRepository;
import io.github.lucasoliveira28.repository.entities.PedidoEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteService clienteService;
    private final ProdutoService produtoService;

    public Pedido cadastrar(Pedido pedido){

        PedidoEntity pedidoEntity = converter(pedido);
        
        pedidoEntity.getProduto().atualizarEstoque(pedido.getQuantidade());
        pedidoRepository.save(pedidoEntity);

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
                .build();
    }

    private PedidoEntity converter(Pedido pedido){

        return PedidoEntity.builder()
                .cliente(clienteService.converter(clienteService.buscarPorId(pedido.getClienteId())))
                .produto(produtoService.converter(produtoService.buscarPorId(pedido.getProdutoId())))
                .quantidade(pedido.getQuantidade())
                .build();
    }
}
