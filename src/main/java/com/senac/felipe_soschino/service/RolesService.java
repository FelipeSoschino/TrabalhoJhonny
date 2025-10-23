package com.senac.felipe_soschino.service;

import com.senac.felipe_soschino.entity.RoleName;
import com.senac.felipe_soschino.entity.Roles;
import com.senac.felipe_soschino.repository.RolesRepository;
import org.springframework.stereotype.Service;

import javax.management.relation.Role;

@Service
public class RolesService {

    private RolesRepository repository;
    public RolesService(RolesRepository rolesRepository){
        this.repository = rolesRepository;
    }


    public Roles getRolesByName(RoleName roleName){
        return repository.findByNome(roleName).orElse(null);
    }
}
