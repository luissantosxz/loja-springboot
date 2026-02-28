package com.luissantosxz.loja.modulos.vendedor.controller;

import com.luissantosxz.loja.modulos.vendedor.dto.VendedorRequest;
import com.luissantosxz.loja.modulos.vendedor.dto.VendedorResponse;
import com.luissantosxz.loja.modulos.vendedor.model.Vendedor;
import com.luissantosxz.loja.modulos.vendedor.service.VendedorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vendedor")
@RequiredArgsConstructor
public class VendedorController {

    private final VendedorService service;

    @PostMapping
    public void cadastrar(@RequestBody @Valid VendedorRequest request){
        service.cadastrar(request);
    }

    @GetMapping
    public List<VendedorResponse> listar(){
       return service.vendedorResponseList();
    }

    @PutMapping("editar/{id}")
    public VendedorResponse editar(@RequestBody VendedorRequest request, @PathVariable Integer id){
        return service.editar(request, id);
    }

    @PutMapping("ativar/{id}")
    public void ativar(@PathVariable Integer id){
        service.ativar(id);
    }

    @PutMapping("inativar/{id}")
    public void inativar(@PathVariable Integer id){
        service.inativar(id);
    }

}