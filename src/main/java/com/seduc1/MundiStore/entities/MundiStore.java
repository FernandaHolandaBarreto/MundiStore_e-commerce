package com.seduc1.MundiStore.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class MundiStore {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nomeDaMarca;
    private String fornecedor;
    private String nomeproduto;
    private String classificacaoProduto;
    private String descricaoDoProduto;
    private float preco;
    private int avaliacao;
    private String estoque;
    private String opcoes;
    private String quantidadeParaAdicionar;

    public MundiStore(){}

    public MundiStore(int id, String nomeDaMarca, String fornecedor, String nomeproduto, String classificacaoProduto, String descricaoDoProduto, float preco, int avaliacao, String estoque, String opcoes, String quantidadeParaAdicionar) {
        this.id = id;
        this.nomeDaMarca = nomeDaMarca;
        this.fornecedor = fornecedor;
        this.nomeproduto = nomeproduto;
        this.classificacaoProduto = classificacaoProduto;
        this.descricaoDoProduto = descricaoDoProduto;
        this.preco = preco;
        this.avaliacao = avaliacao;
        this.estoque = estoque;
        this.opcoes = opcoes;
        this.quantidadeParaAdicionar = quantidadeParaAdicionar;
    }

    public MundiStore(String nomeDaMarca, String fornecedor, String nomeproduto, String classificacaoProduto, String descricaoDoProduto, float preco, int avaliacao, String estoque, String opcoes, String quantidadeParaAdicionar) {
        this.nomeDaMarca = nomeDaMarca;
        this.fornecedor = fornecedor;
        this.nomeproduto = nomeproduto;
        this.classificacaoProduto = classificacaoProduto;
        this.descricaoDoProduto = descricaoDoProduto;
        this.preco = preco;
        this.avaliacao = avaliacao;
        this.estoque = estoque;
        this.opcoes = opcoes;
        this.quantidadeParaAdicionar = quantidadeParaAdicionar;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomeDaMarca() {
        return nomeDaMarca;
    }

    public void setNomeDaMarca(String nomeDaMarca) {
        this.nomeDaMarca = nomeDaMarca;
    }

    public String getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(String fornecedor) {
        this.fornecedor = fornecedor;
    }

    public String getNomeproduto() {
        return nomeproduto;
    }

    public void setNomeproduto(String nomeproduto) {
        this.nomeproduto = nomeproduto;
    }

    public String getClassificacaoProduto() {
        return classificacaoProduto;
    }

    public void setClassificacaoProduto(String classificacaoProduto) {
        this.classificacaoProduto = classificacaoProduto;
    }

    public String getDescricaoDoProduto() {
        return descricaoDoProduto;
    }

    public void setDescricaoDoProduto(String descricaoDoProduto) {
        this.descricaoDoProduto = descricaoDoProduto;
    }

    public float getPreco() {
        return preco;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    public int getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(int avaliacao) {
        this.avaliacao = avaliacao;
    }

    public String getEstoque() {
        return estoque;
    }

    public void setEstoque(String estoque) {
        this.estoque = estoque;
    }

    public String getOpcoes() {
        return opcoes;
    }

    public void setOpcoes(String opcoes) {
        this.opcoes = opcoes;
    }

    public String getQuantidadeParaAdicionar() {
        return quantidadeParaAdicionar;
    }

    public void setQuantidadeParaAdicionar(String quantidadeParaAdicionar) {
        this.quantidadeParaAdicionar = quantidadeParaAdicionar;
    }
}
