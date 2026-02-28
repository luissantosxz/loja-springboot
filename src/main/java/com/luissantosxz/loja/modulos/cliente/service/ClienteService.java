package com.luissantosxz.loja.modulos.cliente.service;

import com.luissantosxz.loja.modulos.cliente.dto.ClienteRequest;
import com.luissantosxz.loja.modulos.cliente.dto.ClienteResponse;
import com.luissantosxz.loja.modulos.cliente.model.Cliente;
import com.luissantosxz.loja.modulos.cliente.repository.ClienteRepository;
import com.luissantosxz.loja.modulos.exceptionhandler.NotFound;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private  final ClienteRepository repository;

    public void cadastrar(ClienteRequest clienteRequest){

        validaCpfJaCadastrado(clienteRequest.cpf());
        validaEmailJaCadastrado(clienteRequest.email());

        repository.save(Cliente.of(clienteRequest));

    }

    public List<ClienteResponse> listarClientes(){
        return repository.findAll().stream().map(ClienteResponse::of).toList();
    }

    public ClienteResponse editar(ClienteRequest request, Integer id){
        var cliente = procuraCliente(id);
        cliente.setNome(request.nome());
        cliente.setEmail(request.email());

        repository.save(cliente);

        return ClienteResponse.of(cliente);
    }

    public ClienteResponse procuraClienteCpf(String cpf){
        var cliente = repository.findByCpf(cpf).orElseThrow(() -> new NotFound("Cliente não encontrado"));
        return ClienteResponse.of(cliente);
    }

    private void validaCpfJaCadastrado(String cpf){
        if(repository.existsByCpf(cpf)){
            throw new RuntimeException("Cliente já cadastrado");
        }
    }

    private void validaEmailJaCadastrado(String email){
        if(repository.existsByEmail(email)){
            throw new RuntimeException("Cliente já cadastrado");
        }
    }

    private Cliente procuraCliente(Integer id){
        return  repository.findById(id).orElseThrow(() -> new NotFound("Cliente não encontrado"));
    }

}