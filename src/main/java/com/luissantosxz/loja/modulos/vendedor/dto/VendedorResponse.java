package com.luissantosxz.loja.modulos.vendedor.dto;

import com.luissantosxz.loja.modulos.enums.ESituacao;
import com.luissantosxz.loja.modulos.vendedor.model.Vendedor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Builder
public record VendedorResponse(
        String nome,
        String email,
        ESituacao situacao,
        LocalDateTime dataCadastro
) {

    public static VendedorResponse of(Vendedor vendedor){
       return VendedorResponse.builder()
                .nome(vendedor.getNome())
                .email(vendedor.getEmail())
                .situacao(vendedor.getSituacao())
                .dataCadastro(vendedor.getDataCadastro())
                .build();
    }

}