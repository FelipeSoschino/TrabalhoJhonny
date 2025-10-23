package com.senac.felipe_soschino.dto;

import com.senac.felipe_soschino.entity.Roles;

import java.util.List;

public record RecoveryUserDto(
            Integer id,
            String matricula,
            List<Roles> roles

    ) {
    }

