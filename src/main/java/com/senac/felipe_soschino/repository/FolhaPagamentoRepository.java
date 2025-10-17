package com.senac.felipe_soschino.repository;

import com.senac.felipe_soschino.entity.FolhaPagamento;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FolhaPagamentoRepository extends JpaRepository<FolhaPagamento,Integer> {

    @Modifying
    @Transactional
    @Query("SELECT f FROM FolhaPagamento f where f.id = :id")
    FolhaPagamento listarPorId(@Param("id")Integer id);

    @Query("SELECT f FROM FolhaPagamento f where f.funcionario.id = :funcionarioId")
    List<FolhaPagamento> listarPorFuncionarioId(@Param("funcionarioId")Integer funcionarioId);
}
