package com.seduc1.MundiStore.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Login {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nomeDoCliente;
    private String email;
    private String senha;
    private String dataDeAniversario;

    public Login(){}

    public Login(int id, String nomeDoCliente, String email, String senha, String dataDeAniversario) {
        this.id = id;
        this.nomeDoCliente = nomeDoCliente;
        this.email = email;
        this.senha = senha;
        this.dataDeAniversario = dataDeAniversario;
    }

    public Login(String nomeDoCliente, String email, String senha, String dataDeAniversario) {
        this.nomeDoCliente = nomeDoCliente;
        this.email = email;
        this.senha = senha;
        this.dataDeAniversario = dataDeAniversario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomeDoCliente() {
        return nomeDoCliente;
    }

    public void setNomeDoCliente(String nomeDoCliente) {
        this.nomeDoCliente = nomeDoCliente;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getDataDeAniversario() {
        return dataDeAniversario;
    }

    public void setDataDeAniversario(String dataDeAniversario) {
        this.dataDeAniversario = dataDeAniversario;
    }
}
