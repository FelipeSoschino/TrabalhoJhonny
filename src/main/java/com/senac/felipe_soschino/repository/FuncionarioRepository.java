package com.senac.felipe_soschino.repository;

import com.senac.felipe_soschino.entity.Funcionario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FuncionarioRepository extends JpaRepository <Funcionario,Integer> {

    @Modifying
    @Transactional
    @Query("UPDATE Funcionario f SET f.status = -1 where f.id = :id")
    void apagarFuncionario(@Param("id") Integer id);

    @Query("SELECT f FROM Funcionario f where f.status >= 0")
    List<Funcionario> listarFuncionarios();
    @Query("SELECT f FROM Funcionario f where f.status >= 0 AND f.id = :id")
    Funcionario listarFuncionarioPorId(@Param("id") Integer id);

    Optional<Funcionario> findByMatricula(String matricula);


}
