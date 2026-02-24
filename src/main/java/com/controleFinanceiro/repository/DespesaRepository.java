package com.controleFinanceiro.repository;

import com.controleFinanceiro.model.Despesa;
import com.controleFinanceiro.model.MesControle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DespesaRepository extends JpaRepository<Despesa, Long> {
    List<Despesa> findByMesControle(MesControle mesControle);

    @Query("SELECT COALESCE(SUM(d.valorTotal), 0) FROM Despesa d WHERE d.mesControle = :mes")
    Double totalDespesasPorMes(@Param("mes") MesControle mes);

    List<Despesa> findByTipoAndMesControle(String tipo, MesControle mesControle);
}