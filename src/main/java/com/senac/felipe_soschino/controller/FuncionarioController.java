package com.senac.felipe_soschino.controller;


import com.senac.felipe_soschino.dto.RecoveryJwtTokenDto;
import com.senac.felipe_soschino.dto.request.FuncionarioDTOLoginRequest;
import com.senac.felipe_soschino.dto.request.FuncionarioDTORequest;
import com.senac.felipe_soschino.dto.request.FuncionarioDTOUpdateRequest;
import com.senac.felipe_soschino.dto.response.FuncionarioDTOLoginResponse;
import com.senac.felipe_soschino.dto.response.FuncionarioDTOResponse;
import com.senac.felipe_soschino.dto.response.FuncionarioDTOUpdateResponse;
import com.senac.felipe_soschino.entity.Funcionario;
import com.senac.felipe_soschino.service.FuncionarioService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/funcionario")
public class FuncionarioController {
    private FuncionarioService funcionarioService;

    public FuncionarioController(FuncionarioService funcionarioService){
        this.funcionarioService = funcionarioService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Funcionario>> listarFuncionarios(){
        return ResponseEntity.ok(funcionarioService.listarFuncionarios());
    }

    @GetMapping("/listarPorId/{funcionarioId}")
    public ResponseEntity<Funcionario> listarPorId(@PathVariable("funcionarioId")
                                                   Integer funcionarioId){
        Funcionario funcionario = funcionarioService.listarPorId(funcionarioId);
        if(funcionario != null){
            return ResponseEntity.ok(funcionario);
        }
        else {return ResponseEntity.noContent().build();}
    }

    @PatchMapping("/atualizarStatus/{funcionarioId}")
    public ResponseEntity<FuncionarioDTOUpdateResponse> atualizaStatus(@PathVariable("funcionarioId")Integer funcionarioId,
                                                                       @RequestBody FuncionarioDTOUpdateRequest funcionarioDTOUpdateRequest){
        Funcionario funcionario = funcionarioService.listarPorId(funcionarioId);
        if(funcionario != null){
            return ResponseEntity.ok(funcionarioService.atualizarStatus(funcionarioId,funcionarioDTOUpdateRequest));
        }
        else
            return ResponseEntity.noContent().build();
    }
    @PostMapping("/criar")
    @Operation(summary = "Criar Usuario", description = "End point para criação de um novo Usuario")
    public ResponseEntity<FuncionarioDTOResponse> criarPatroinador(@Valid @RequestBody FuncionarioDTORequest usuarioDTORequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(this.funcionarioService.criar(usuarioDTORequest));
    }

    @PostMapping("/login")
    @Operation(summary = "Realizar Login",description = "")
    public ResponseEntity<RecoveryJwtTokenDto> login(@RequestBody FuncionarioDTOLoginRequest usuarioDTOLoginRequest) {
        System.out.println(">>> Entrou no endpoint de login");
        return ResponseEntity.ok(funcionarioService.login(usuarioDTOLoginRequest));

    }
}
