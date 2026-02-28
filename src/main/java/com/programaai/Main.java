package com.programaai;

import com.programaai.produtos.EspecificacaoTecnica;
import com.programaai.produtos.Marca;
import com.programaai.produtos.Produto;
import com.programaai.service.ProductService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Opções do menu");
        System.out.println("1 - Criar produto\n2 - Buscar produto");
        int opcaoescolhida = sc.nextInt();
        sc.nextLine(); //limpeza de buffer

        ProductService produtoService = new ProductService();

        Produto produto = new Produto();
        EspecificacaoTecnica especificacaoTecnica = new EspecificacaoTecnica();
        if (opcaoescolhida == 1) {
            //criar produto
            System.out.println("Informe o nome do produto");
            String nome = sc.nextLine();
            produto.setNome(nome);

            System.out.println("Informe o codigo do produto");
            String codigo = sc.nextLine();
            produto.setCodigoProduto(codigo);

            System.out.println("Informe o preco do produto");
            double preco = sc.nextDouble();
            produto.setPreco(preco);

            System.out.println("Informe a quantidade do estoque");
            int quantidade = sc.nextInt();
            produto.setQuantidadeEstoque(quantidade);

            double peso = 1.0;
            double altura = 0.15;
            double largura = 0.7;
            String cor = "Preto";

            //faça a implementação da captura de informações de especificação tecnica utilizando método
            especificacaoTecnica.setPeso(peso);
            especificacaoTecnica.setAltura(altura);
            especificacaoTecnica.setLargura(largura);
            especificacaoTecnica.setCor(cor);
            produto.setEspecificacaoTecnica(especificacaoTecnica);

            //Faça a captura das informações da marca utilizando método
            Marca marca = new Marca("Tio Joao", "Tio comercio ltda");
            produto.setMarca(marca);

            produtoService.salvarProduto(produto);
            System.out.println(produtoService.buscarProduto(produto.getCodigoProduto()));
        }else if(opcaoescolhida == 2) {
            //buscar produto
            System.out.println("Informe o codigo do produto para pesquisar");
            String codigo = sc.nextLine();
            System.out.println(produtoService.buscarProduto(codigo));
        }else {
            System.out.println("Opção invalida");
        }

        sc.close();
    }
}