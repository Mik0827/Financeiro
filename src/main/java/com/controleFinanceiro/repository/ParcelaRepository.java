package com.controleFinanceiro.repository;

import com.controleFinanceiro.model.Parcela;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Repository
public interface ParcelaRepository extends JpaRepository<Parcela, Long> {
    List<Parcela> findByDespesaIdAndPagaFalse(Long despesaId);

    List<Parcela> findByDespesaIdOrderByNumeroParcelaAsc(Long despesaId);

    @Query("SELECT COUNT(p) FROM Parcela p WHERE p.despesa.id = :despesaId AND p.paga = true")
    Long countParcelasPagasByDespesaId(@Param("despesaId") Long despesaId);

    @Modifying
    @Transactional
    @Query("UPDATE Parcela p SET p.paga = true, p.dataPagamento = CURRENT_DATE WHERE p.id = :parcelaId")
    void marcarComoPaga(@Param("parcelaId") Long parcelaId);
}