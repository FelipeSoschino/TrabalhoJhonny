package com.senac.felipe_soschino.service;

import com.senac.felipe_soschino.entity.Funcionario;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.stream.Collectors;

public class UserDetailsImpl implements UserDetails {

    private Funcionario funcionario; // Classe de usuário que criamos anteriormente

    public UserDetailsImpl(Funcionario user) {
        this.funcionario = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return funcionario.getRoles()
                .stream()
                .map(role -> new SimpleGrantedAuthority(role.getName().name()))
                .collect(Collectors.toList());
    }

    @Override
    public String getPassword() {
        return funcionario.getChave();
    } // Retorna a credencial do usuário que criamos anteriormente

    @Override
    public String getUsername() {
        return funcionario.getMatricula();
    } // Retorna o nome de usuário do usuário que criamos anteriormente


    public Integer getIdUsuario(){
        return funcionario.getId();
    }
    public String getNomeUsuario(){
        return funcionario.getMatricula();
    }}