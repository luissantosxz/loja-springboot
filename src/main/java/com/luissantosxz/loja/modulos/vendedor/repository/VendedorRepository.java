package com.luissantosxz.loja.modulos.vendedor.repository;

import com.luissantosxz.loja.modulos.vendedor.model.Vendedor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendedorRepository extends JpaRepository<Vendedor, Integer> {
    boolean existsByCpf(String cpf);
    boolean existsByEmail(String email);
}
