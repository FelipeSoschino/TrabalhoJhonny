package com.senac.felipe_soschino.repository;

import com.senac.felipe_soschino.entity.RoleName;
import com.senac.felipe_soschino.entity.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.management.relation.Role;
import java.util.Optional;

@Repository
public interface RolesRepository extends JpaRepository<Roles,Integer> {

        Optional<Roles> findByNome (RoleName nome);
}
