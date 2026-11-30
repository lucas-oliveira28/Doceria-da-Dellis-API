package io.github.lucasoliveira28.model.service;

import io.github.lucasoliveira28.model.Cliente;
import io.github.lucasoliveira28.repository.ClienteRepository;
import io.github.lucasoliveira28.repository.entities.ClienteEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public Cliente cadastrar(Cliente cliente){

        ClienteEntity clienteSalvo = clienteRepository.save(converter(cliente));

        return converter(clienteSalvo);
    }

    public Cliente buscarPorId(Long id){

        Optional<ClienteEntity> cliente = clienteRepository.findById(id);

        return cliente.map(this::converter).orElse(null);

    }

    public List<Cliente> buscarTodos(){

        return clienteRepository.findAll().stream().map(this::converter).toList();

    }

    public void deletar(Long id){
        clienteRepository.deleteById(id);
    }

    public Cliente converter(ClienteEntity clienteEntity){

        return Cliente.builder()
                .id(clienteEntity.getId())
                .nome(clienteEntity.getNome())
                .clienteDesde(clienteEntity.getClienteDesde())
                .build();

    }

    public ClienteEntity converter(Cliente cliente){

        return ClienteEntity.builder()
                .nome(cliente.getNome())
                .clienteDesde(LocalDate.now())
                .build();
    }
}
