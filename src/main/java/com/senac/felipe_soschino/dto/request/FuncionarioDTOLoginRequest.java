package com.senac.felipe_soschino.dto.request;

public class FuncionarioDTOLoginRequest {


    private String matricula;
    private String chave;

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getChave() {
        return chave;
    }

    public void setChave(String chave) {
        this.chave = chave;
    }
}
