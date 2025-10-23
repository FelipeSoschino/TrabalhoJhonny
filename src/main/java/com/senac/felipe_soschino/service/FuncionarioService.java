package com.senac.felipe_soschino.service;

import com.senac.felipe_soschino.config.SecurityConfiguration;
import com.senac.felipe_soschino.dto.RecoveryJwtTokenDto;
import com.senac.felipe_soschino.entity.RoleName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import com.senac.felipe_soschino.dto.request.FuncionarioDTOLoginRequest;
import com.senac.felipe_soschino.dto.request.FuncionarioDTORequest;
import com.senac.felipe_soschino.dto.request.FuncionarioDTOUpdateRequest;
import com.senac.felipe_soschino.dto.response.FuncionarioDTOLoginResponse;
import com.senac.felipe_soschino.dto.response.FuncionarioDTOResponse;
import com.senac.felipe_soschino.dto.response.FuncionarioDTOUpdateResponse;
import com.senac.felipe_soschino.entity.Funcionario;
import com.senac.felipe_soschino.entity.Roles;
import com.senac.felipe_soschino.repository.FuncionarioRepository;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import javax.management.relation.Role;
import java.util.ArrayList;
import java.util.List;

@Service
public class FuncionarioService {


    private final FuncionarioRepository funcionarioRepository;
    private RolesService rolesService;
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenService jwtTokenService;

    @Autowired
    private SecurityConfiguration securityConfiguration;
    public FuncionarioService(FuncionarioRepository funcionarioRepository,RolesService rolesService,AuthenticationManager authenticationManager,SecurityConfiguration securityConfiguration,JwtTokenService jwtTokenService){
        this.funcionarioRepository = funcionarioRepository;
        this.rolesService = rolesService;
        this.jwtTokenService = jwtTokenService;
        this.securityConfiguration = securityConfiguration;
        this.authenticationManager = authenticationManager;
    }


    public List<Funcionario> listarFuncionarios()
    {return this.funcionarioRepository.listarFuncionarios();}

    public Funcionario listarPorId(Integer funcionarioId){
        return this.funcionarioRepository.listarFuncionarioPorId(funcionarioId);
    }
    public FuncionarioDTOUpdateResponse atualizarStatus(Integer id, FuncionarioDTOUpdateRequest funcionarioDTOUpdateRequest){
        Funcionario funcionario = funcionarioRepository.listarFuncionarioPorId(id);
        if (funcionario!=null){
            funcionario.setStatus(funcionarioDTOUpdateRequest.getStatus());
            funcionarioRepository.save(funcionario);
            FuncionarioDTOUpdateResponse funcionarioDTOUpdateResponse = new FuncionarioDTOUpdateResponse();
            funcionarioDTOUpdateResponse.setStatus(funcionarioDTOUpdateRequest.getStatus());
            return funcionarioDTOUpdateResponse;
        }
        return null;

    }

    public FuncionarioDTOResponse criar(FuncionarioDTORequest funcionarioDTORequest){
//        List<Roles> roles = new ArrayList<Roles>();
//        for (int i=0; i<funcionarioDTORequest.getRoleList().size(); i++){
//            Roles role = new Roles();
//            role.setName(RoleName.valueOf(funcionarioDTORequest.getRoleList().get(i)));
//            roles.add(role);
//        }
        RoleName roleName = funcionarioDTORequest.getRoleName();
        Roles role = rolesService.getRolesByName(roleName);

        Funcionario funcionario = new Funcionario();
        funcionario.setMatricula(funcionarioDTORequest.getMatricula());
        funcionario.setRoles(List.of(role));
        funcionario.setChave(securityConfiguration.passwordEncoder().encode(funcionarioDTORequest.getChave()));
        funcionario.setData(funcionarioDTORequest.getData());
        Funcionario funcionarioSave = funcionarioRepository.save(funcionario);
        FuncionarioDTOResponse funcionarioDTOResponse = new FuncionarioDTOResponse();
        funcionarioDTOResponse.setId(funcionarioSave.getId());
        funcionarioDTOResponse.setMatricula(funcionarioSave.getMatricula());
        funcionarioDTOResponse.setChave(funcionarioSave.getChave());
        funcionarioDTOResponse.setData(funcionarioSave.getData());
        funcionarioDTOResponse.setStatus(1);

        return funcionarioDTOResponse;
    }

    public RecoveryJwtTokenDto login(FuncionarioDTOLoginRequest funcionarioDTOLoginRequest){
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken =
                new UsernamePasswordAuthenticationToken(funcionarioDTOLoginRequest.getMatricula(), funcionarioDTOLoginRequest.getChave());

        // Autentica o usuário com as credenciais fornecidas
        Authentication authentication = authenticationManager.authenticate(usernamePasswordAuthenticationToken);

        // Obtém o objeto UserDetails do usuário autenticado
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        // Gera um token JWT para o usuário autenticado
//        FuncionarioDTOLoginResponse funcionarioDTOLoginResponse = new FuncionarioDTOLoginResponse();
//        funcionarioDTOLoginResponse.setId(userDetails.getIdUsuario());
//        funcionarioDTOLoginResponse.setMatricula(userDetails.getNomeUsuario());
//        funcionarioDTOLoginResponse.setToken(jwtTokenService.generateToken(userDetails));
        return new RecoveryJwtTokenDto(jwtTokenService.generateToken(userDetails));

    }





}
