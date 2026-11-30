package io.github.lucasoliveira28.controller;

import io.github.lucasoliveira28.model.Produto;
import io.github.lucasoliveira28.model.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produto")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<Produto> cadastrarProduto(@RequestBody Produto produto){

        Produto produtoCadastrado = produtoService.cadastrar(produto);

        return ResponseEntity.ok().body(produtoCadastrado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarProdutoPorId(@PathVariable Long id){
        
        Produto produtoBuscado = produtoService.buscarPorId(id);
        
        return ResponseEntity.ok().body(produtoBuscado);
    }
    
    @GetMapping
    public ResponseEntity<List<Produto>> buscarProdutos(){
        
        List<Produto> produtos = produtoService.buscarTodos();
        
        return ResponseEntity.ok().body(produtos);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProdutoPorId(@PathVariable Long id){
        
        produtoService.deletar(id);
        
        return ResponseEntity.noContent().build();        
    }

}
