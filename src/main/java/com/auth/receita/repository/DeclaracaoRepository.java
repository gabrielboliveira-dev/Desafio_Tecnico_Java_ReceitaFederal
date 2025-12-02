package com.auth.receita.repository;

import com.auth.receita.model.DeclaracaoImposto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeclaracaoRepository extends JpaRepository<DeclaracaoImposto, Long> {
}