package io.github.lucasoliveira28.controller;

import io.github.lucasoliveira28.model.Cliente;
import io.github.lucasoliveira28.model.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cliente")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping
    public ResponseEntity<Cliente> cadastrarCliente(@RequestBody Cliente cliente){

        Cliente clienteCadastrado = clienteService.cadastrar(cliente);

        return ResponseEntity.ok().body(clienteCadastrado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarClientePorId(@PathVariable Long id){

        Cliente clienteBuscado = clienteService.buscarPorId(id);

        return ResponseEntity.ok().body(clienteBuscado);
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> buscarClientes(){

        List<Cliente> clientes = clienteService.buscarTodos();

        return ResponseEntity.ok().body(clientes);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarClientePorId(@PathVariable Long id){

        clienteService.deletar(id);

        return ResponseEntity.noContent().build();
    }

}
