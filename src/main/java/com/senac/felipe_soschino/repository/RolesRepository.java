package com.senac.felipe_soschino.repository;

import com.senac.felipe_soschino.entity.RoleName;
import com.senac.felipe_soschino.entity.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.management.relation.Role;

@Repository
public interface RolesRepository extends JpaRepository<Roles,Integer> {
    Role findByName(RoleName name);
}
