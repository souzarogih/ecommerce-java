package com.programaai.produtos;

import com.programaai.db.DbId;

public class Produto {
    @DbId
    private String codigoProduto;
    private String nome;
    private double preco;
    private int quantidadeEstoque;
    private EspecificacaoTecnica especificacaoTecnica;
    private Marca marca;

    public Produto(String codigoProduto, String nome, double preco, int quantidadeEstoque, EspecificacaoTecnica especificacaoTecnica, Marca marca) {
        this.codigoProduto = codigoProduto;
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
        this.especificacaoTecnica = especificacaoTecnica;
        this.marca = marca;
    }

    public Produto() {
    }

    public String getCodigoProduto() {
        return codigoProduto;
    }

    public void setCodigoProduto(String codigoProduto) {
        this.codigoProduto = codigoProduto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public EspecificacaoTecnica getEspecificacaoTecnica() {
        return especificacaoTecnica;
    }

    public void setEspecificacaoTecnica(EspecificacaoTecnica especificacaoTecnica) {
        this.especificacaoTecnica = especificacaoTecnica;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "codigoProduto='" + codigoProduto + '\'' +
                ", nome='" + nome + '\'' +
                ", preco=" + preco +
                ", quantidadeEstoque=" + quantidadeEstoque +
                ", especificacaoTecnica=" + especificacaoTecnica +
                ", marca=" + marca +
                '}';
    }
}
