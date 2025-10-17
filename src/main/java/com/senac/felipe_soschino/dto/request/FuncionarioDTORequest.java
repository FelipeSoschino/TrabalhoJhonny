package com.senac.felipe_soschino.dto.request;

import com.senac.felipe_soschino.entity.RoleName;

import java.time.LocalDate;
import java.util.List;

public class FuncionarioDTORequest {

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getChave() {
        return chave;
    }

    public void setChave(String chave) {
        this.chave = chave;
    }

    private String matricula;

    private LocalDate data;

    private String chave;

//    public RoleName getRoleName() {
//        return roleName;
//    }
//
//    public void setRoleName(RoleName roleName) {
//        this.roleName = roleName;
//    }
//
//    private RoleName roleName;

    public List<String> getRoleList() {
        return roleList;
    }

    public void setRoleList(List<String> roleList) {
        this.roleList = roleList;
    }

    private List<String> roleList;



}
