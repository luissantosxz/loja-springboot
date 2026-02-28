package com.luissantosxz.loja.modulos.vendedor.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record VendedorRequest(
       @NotBlank String nome,
       @NotBlank String cpf,
       @NotBlank String email,
       @NotNull LocalDate dataNascimento
) {
}
