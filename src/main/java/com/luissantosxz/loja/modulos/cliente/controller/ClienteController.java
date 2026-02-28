package com.luissantosxz.loja.modulos.cliente.controller;

import com.luissantosxz.loja.modulos.cliente.dto.ClienteRequest;
import com.luissantosxz.loja.modulos.cliente.dto.ClienteResponse;
import com.luissantosxz.loja.modulos.cliente.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/clientes")
@RequiredArgsConstructor

public class ClienteController {

    private final ClienteService service;

    @PostMapping
    public void cadastrar(@RequestBody ClienteRequest request){
        service.cadastrar(request);
    }

    @GetMapping
    public List<ClienteResponse> listar(){
      return  service.listarClientes();
    }

    @PutMapping
    public ClienteResponse editar(@RequestBody ClienteRequest request,  Integer id){
        return service.editar(request, id);
    }

}
