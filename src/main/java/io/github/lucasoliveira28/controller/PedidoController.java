package io.github.lucasoliveira28.controller;

import io.github.lucasoliveira28.model.Pedido;
import io.github.lucasoliveira28.model.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedido")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<Pedido> cadastrarPedido(@RequestBody Pedido pedido){

        Pedido pedidoCadastrado = pedidoService.cadastrar(pedido);

        return ResponseEntity.ok().body(pedidoCadastrado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPedidoPorId(@PathVariable Long id){
        
        Pedido pedidoBuscado = pedidoService.buscarPorId(id);
        
        return ResponseEntity.ok().body(pedidoBuscado);
    }
    
    @GetMapping
    public ResponseEntity<List<Pedido>> buscarPedidos(){
        
        List<Pedido> pedidos = pedidoService.buscarTodos();
        
        return ResponseEntity.ok().body(pedidos);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarPedidoPorId(@PathVariable Long id){
        
        pedidoService.deletar(id);
        
        return ResponseEntity.noContent().build();        
    }

}
