package io.github.lucasoliveira28.model.service;

import io.github.lucasoliveira28.model.Produto;
import io.github.lucasoliveira28.repository.ProdutoRepository;
import io.github.lucasoliveira28.repository.entities.ProdutoEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public Produto cadastrar(Produto produto){

        ProdutoEntity produtoSalvo = produtoRepository.save(converter(produto));

        return converter(produtoSalvo);
    }

    public Produto buscarPorId(Long id){

        Optional<ProdutoEntity> produto = produtoRepository.findById(id);

        return produto.map(this::converter).orElse(null);

    }

    public List<Produto> buscarTodos(){

        return produtoRepository.findAll().stream().map(this::converter).toList();

    }

    public void deletar(Long id){
        produtoRepository.deleteById(id);
    }

    public Produto converter(ProdutoEntity produtoEntity){

        return Produto.builder()
                .id(produtoEntity.getId())
                .nome(produtoEntity.getNome())
                .preco(produtoEntity.getPreco())
                .estoque(produtoEntity.getEstoque())
                .build();

    }

    public ProdutoEntity converter(Produto produto){

        return ProdutoEntity.builder()
                .nome(produto.getNome())
                .preco(produto.getPreco())
                .estoque(produto.getEstoque())
                .build();
    }
}
