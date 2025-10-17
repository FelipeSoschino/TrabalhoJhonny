package com.senac.felipe_soschino.service;

import com.senac.felipe_soschino.dto.request.FolhaPagamentoDTORequest;
import com.senac.felipe_soschino.dto.response.FolhaPagamentoDTOResponse;
import com.senac.felipe_soschino.entity.FolhaPagamento;
import com.senac.felipe_soschino.repository.FolhaPagamentoRepository;
import com.senac.felipe_soschino.repository.FuncionarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FolhaPagamentoService {

    private final FolhaPagamentoRepository folhaPagamentoRepository;
    private final FuncionarioRepository funcionarioRepository;

    public FolhaPagamentoService(FolhaPagamentoRepository folhaPagamentoRepository,FuncionarioRepository funcionarioRepository){
        this.folhaPagamentoRepository =folhaPagamentoRepository;
        this.funcionarioRepository = funcionarioRepository;
    }

    public FolhaPagamento listarPorid(Integer folhaId){
        return this.folhaPagamentoRepository.listarPorId(folhaId);
    }

    public List<FolhaPagamento> listarPorFuncionarioId(Integer funcionarioId){return this.folhaPagamentoRepository.listarPorFuncionarioId(funcionarioId);}

    public FolhaPagamentoDTOResponse criarFolha(FolhaPagamentoDTORequest folhaPagamentoDTORequest) {
        FolhaPagamento folhaPagamento = new FolhaPagamento();

        folhaPagamento.setMes(folhaPagamentoDTORequest.getMes());
        folhaPagamento.setAno(folhaPagamentoDTORequest.getAno());
        folhaPagamento.setSalario(folhaPagamentoDTORequest.getSalario());
        folhaPagamento.setFuncionario(
                this.funcionarioRepository.listarFuncionarioPorId(folhaPagamentoDTORequest.getIdFuncionario()));

        FolhaPagamento folhaSave = this.folhaPagamentoRepository.save(folhaPagamento);
        FolhaPagamentoDTOResponse folhaPagamentoDTOResponse = new FolhaPagamentoDTOResponse();
        folhaPagamentoDTOResponse.setId(folhaSave.getId());
        folhaPagamentoDTOResponse.setMes(folhaSave.getMes());
        folhaPagamentoDTOResponse.setAno(folhaSave.getAno());
        folhaPagamentoDTOResponse.setSalario(folhaSave.getSalario());
        folhaPagamentoDTOResponse.setIdFuncionario(folhaSave.getIdFuncionario());

        return folhaPagamentoDTOResponse;

    }
}
