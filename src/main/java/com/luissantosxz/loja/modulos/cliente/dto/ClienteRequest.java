package com.luissantosxz.loja.modulos.cliente.dto;

import com.luissantosxz.loja.modulos.cliente.model.Cliente;
import lombok.Builder;

import java.time.LocalDate;

@Builder
public record ClienteRequest (String nome, String cpf, String email, LocalDate dataNascimento) {

}
