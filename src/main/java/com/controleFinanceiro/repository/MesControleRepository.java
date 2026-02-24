package com.controleFinanceiro.repository;

import com.controleFinanceiro.model.MesControle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface MesControleRepository extends JpaRepository<MesControle, Long> {
    Optional<MesControle> findByAnoAndMes(Integer ano, Integer mes);
}