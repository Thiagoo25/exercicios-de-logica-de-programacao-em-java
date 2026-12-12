package Exercicios_de_Logica;

/* Desenvolver um programa que gerencie o estoque de produtos de uma loja
 * utilizando vetores e gere um relatório com as principais informações.
 *
 * O programa deve:
 * - Armazenar o nome e a quantidade em estoque de cada produto.
 * - Calcular a quantidade total de itens em estoque.
 * - Calcular a média de itens por produto.
 * - Identificar o produto com maior quantidade em estoque.
 * - Contabilizar quantos produtos possuem menos de 5 unidades.
 * - Listar os produtos que precisam de reposição.
 */

import java.util.Scanner;

public class Exercicio11_Analise_de_Estoque {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a quantidade de produtos que serão cadastrados: ");
        int quantidadeProdutos = sc.nextInt();

        // Validação da quantidade de produtos.

        if (quantidadeProdutos <= 0) {
            System.out.println("A quantidade de produtos deve ser maior que zero.");
            sc.close();
            return;
        }

        String nomesProdutos[] = new String[quantidadeProdutos];
        int quantidadesEstoque[] = new int[quantidadeProdutos];

        // Cadastro dos nomes e das quantidades dos produtos.

        for (int i = 0; i < quantidadeProdutos; i++) {
            System.out.print("Digite o Nome do Produto: ");
            nomesProdutos[i] = sc.next();

            System.out.print("Digite a quantidade do Produto: ");
            quantidadesEstoque[i] = sc.nextInt();
        }

        // Cálculo da quantidade total de itens em estoque.

        int totalItens = 0;

        for (int i = 0; i < quantidadeProdutos; i++) {
            totalItens = totalItens + quantidadesEstoque[i];
        }

        // Cálculo da média de itens por produto.

        double mediaEstoque = (double) totalItens / quantidadeProdutos;

        // Identificação do produto com maior quantidade em estoque.

        int maiorQuantidadeEstoque = quantidadesEstoque[0];
        int indiceMaiorEstoque = 0;

        for (int i = 1; i < quantidadeProdutos; i++) {
            if (quantidadesEstoque[i] > maiorQuantidadeEstoque) {
                maiorQuantidadeEstoque = quantidadesEstoque[i];
                indiceMaiorEstoque = i;
            }
        }

        // Contagem dos produtos que possuem menos de 5 unidades.

        int produtosParaReposicao = 0;

        for (int i = 0; i < quantidadeProdutos; i++) {
            if (quantidadesEstoque[i] < 5) {
                produtosParaReposicao++;
            }
        }

        System.out.println("\n===== Relatório do Estoque =====");

        System.out.println("\nQuantidade Total de itens: " + totalItens);
        System.out.printf("Média de itens por produto: %.2f%n", mediaEstoque);

        System.out.println("\nProduto com maior quantidade em estoque: "
                + nomesProdutos[indiceMaiorEstoque] + " - " + maiorQuantidadeEstoque + " unidades");

        System.out.println("\nQuantidade de Produtos que precisam de reposição: " + produtosParaReposicao);

        // Listagem dos produtos que precisam de reposição.

        System.out.println("");
        System.out.println("Produtos:");

        if (produtosParaReposicao == 0) {
            System.out.println("Nenhum produto precisa de reposição.");
        } else {
            for (int i = 0; i < quantidadeProdutos; i++) {
                if (quantidadesEstoque[i] < 5) {
                    System.out.println(nomesProdutos[i] + " " + quantidadesEstoque[i] + " Unidades");
                }
            }
        }

        sc.close();
    }
}
