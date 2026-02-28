package com.luissantosxz.loja.modulos.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ESituacao {
    ATIVO("A"),
    INATIVO("I");

    private final String descricao;
}
