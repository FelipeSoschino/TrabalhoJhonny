package com.senac.felipe_soschino.controller;

import com.senac.felipe_soschino.dto.request.FolhaPagamentoDTORequest;
import com.senac.felipe_soschino.dto.response.FolhaPagamentoDTOResponse;
import com.senac.felipe_soschino.entity.FolhaPagamento;
import com.senac.felipe_soschino.service.FolhaPagamentoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/folha_pagamento")
public class FolhaPagamentoController {

    private FolhaPagamentoService folhaPagamentoService;

    public FolhaPagamentoController(FolhaPagamentoService folhaPagamentoService){
        this.folhaPagamentoService = folhaPagamentoService;
    }

    @GetMapping("/listarPorId/{folhaId}")
    public ResponseEntity<FolhaPagamento> listarFolhaPagamentoPorId(@PathVariable("folhaId")
                                                                    Integer folhaId){
        FolhaPagamento folhaPagamento = folhaPagamentoService.listarPorid(folhaId);
        if (folhaPagamento!=null){
            return ResponseEntity.ok(folhaPagamento);
        }
        else {return ResponseEntity.noContent().build();}
    }

    @GetMapping("/listarPorFuncionarioId/{funcionarioId}")
    public ResponseEntity<List<FolhaPagamento>> listarPorFuncionarioId(@PathVariable("funcionarioId") Integer funcionarioId){
        return ResponseEntity.ok(this.folhaPagamentoService.listarPorFuncionarioId(funcionarioId));
    }

    @PostMapping("/criar")
    public ResponseEntity<FolhaPagamentoDTOResponse> criarFolha(@Valid @RequestBody FolhaPagamentoDTORequest folhaPagamentoDTORequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(folhaPagamentoService.criarFolha(folhaPagamentoDTORequest));
    }


}

