package com.senac.felipe_soschino.service;

import com.senac.felipe_soschino.entity.Funcionario;
import com.senac.felipe_soschino.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Funcionario user = funcionarioRepository.findByMatricula(username).orElseThrow(() -> new RuntimeException("Funcionario não encontrado."));
        return new UserDetailsImpl(user);
    }

}