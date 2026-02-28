package com.luissantosxz.loja.modulos.vendedor.service;

import com.luissantosxz.loja.modulos.enums.ESituacao;
import com.luissantosxz.loja.modulos.exceptionhandler.NotFound;
import com.luissantosxz.loja.modulos.vendedor.dto.VendedorRequest;
import com.luissantosxz.loja.modulos.vendedor.dto.VendedorResponse;
import com.luissantosxz.loja.modulos.vendedor.model.Vendedor;
import com.luissantosxz.loja.modulos.vendedor.repository.VendedorRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VendedorService {

    private final VendedorRepository repository;

    public void cadastrar(VendedorRequest request){

        validaCpfJaCadastrado(request.cpf());

        validaEmailJaCadastrado(request.email());

        repository.save(Vendedor.of(request));

    }

    public List<VendedorResponse> vendedorResponseList(){
        return repository.findAll().stream().map(VendedorResponse::of).toList();
    }

    public VendedorResponse editar(VendedorRequest request, Integer id) {
        var vendedor = procuraVendedor(id);
        vendedor.setNome(request.nome());
        vendedor.setEmail(request.email());
        vendedor.setDataNascimento(request.dataNascimento());

        repository.save(vendedor);

        return VendedorResponse.of(vendedor);

    }

    public List<Vendedor> listar(){
        return  repository.findAll();
    }

    public void ativar(Integer id){
        var vendedor = procuraVendedor(id);
        vendedor.setSituacao(ESituacao.ATIVO);
        repository.save(vendedor);
    }

    public void inativar(Integer id){
        var vendedor = procuraVendedor(id);
        vendedor.setSituacao(ESituacao.INATIVO);
        repository.save(vendedor);
    }

    private void validaCpfJaCadastrado(String cpf){
        if(repository.existsByCpf(cpf)){
            throw new RuntimeException("Usuário já cadastrado");
        }
    }

    private void validaEmailJaCadastrado(String email){
        if(repository.existsByEmail(email)){
            throw  new RuntimeException("Usuário já cadastrado");
        }
    }

    private Vendedor procuraVendedor(Integer id){
        return repository.findById(id).orElseThrow(() -> new NotFound("Vendedor não encontrado"));
    }
}