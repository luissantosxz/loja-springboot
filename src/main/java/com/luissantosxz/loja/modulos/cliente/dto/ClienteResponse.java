package com.luissantosxz.loja.modulos.cliente.dto;

import com.luissantosxz.loja.modulos.cliente.model.Cliente;
import lombok.Builder;

import java.time.LocalDate;

@Builder
public record ClienteResponse(String nome, String email, LocalDate dataNascimento) {

    public static ClienteResponse of(Cliente cliente){
        return ClienteResponse.builder()
                .nome(cliente.getNome())
                .email(cliente.getEmail())
                .dataNascimento(cliente.getDataNascimento())
                .build();
    }

}

