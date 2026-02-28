package com.luissantosxz.loja.modulos.vendedor.model;

import com.luissantosxz.loja.modulos.enums.ESituacao;
import com.luissantosxz.loja.modulos.vendedor.dto.VendedorRequest;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "VENDEDORES")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Vendedor {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_VENDEDOR")
    @SequenceGenerator(name = "SEQ_VENDEDOR", sequenceName = "SEQ_VENDEDOR", allocationSize = 1)
    private Integer id;

    @Column(name = "NOME")
    private String nome;

    @Column(name = "CPF")
    private String cpf;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "DATA_NASCIMENTO")
    private LocalDate dataNascimento;

    @Column(name = "DATA_CADASTRO")
    private LocalDateTime dataCadastro;

    @Column(name = "SITUACAO")
    @Enumerated(EnumType.STRING)
    private ESituacao situacao;

    public static Vendedor of(VendedorRequest request){
        return Vendedor.builder()
                .nome(request.nome())
                .email(request.email())
                .cpf(request.cpf())
                .dataCadastro(LocalDateTime.now())
                .dataNascimento(request.dataNascimento())
                .situacao(ESituacao.ATIVO)
                .build();
    }
}