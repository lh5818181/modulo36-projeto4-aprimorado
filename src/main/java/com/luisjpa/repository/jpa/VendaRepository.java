package com.luisjpa.repository.jpa;

import com.luisjpa.domain.Venda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VendaRepository extends JpaRepository<Venda, Long> {

    Venda findByCodigo(String codigo);
}