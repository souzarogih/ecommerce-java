package com.programaai.dto;

public class ProdutoDto {
    private String codigoProduto;
    private String nome;

    public ProdutoDto(String codigoProduto, String nome) {
        this.codigoProduto = codigoProduto;
        this.nome = nome;
    }

    public ProdutoDto() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigoProduto() {
        return codigoProduto;
    }

    public void setCodigoProduto(String codigoProduto) {
        this.codigoProduto = codigoProduto;
    }

    @Override
    public String toString() {
        return "ProdutoDto{" +
                "codigoProduto='" + codigoProduto + '\'' +
                ", nome='" + nome + '\'' +
                '}';
    }
}
