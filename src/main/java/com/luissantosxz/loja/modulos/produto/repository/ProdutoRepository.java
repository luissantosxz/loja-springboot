package com.luissantosxz.loja.modulos.produto.repository;

import com.luissantosxz.loja.modulos.produto.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Integer> {
}
