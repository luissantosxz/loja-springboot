package com.luissantosxz.loja.modulos.venda.model;


import com.luissantosxz.loja.modulos.produto.model.Produto;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "VENDA")
@Data
public class Venda {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_VENDA")
    @SequenceGenerator(name = "SEQ_VENDA", sequenceName = "SEQ_VENDA", allocationSize = 1)
    private Integer id;

    @Column(name = "DATA")
    private LocalDateTime data;

    @Column(name = "VALOR")
    private Double valor;

    @ManyToMany
    private List<Produto> produtos;

}