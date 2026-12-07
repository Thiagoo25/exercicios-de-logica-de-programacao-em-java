package Exercicios_de_Logica;

/* Desenvolver um programa que armazene as vendas de uma semana
 * utilizando um vetor e gere um relatório com as principais informações.
 *
 * O programa deve:
 * - Armazenar o valor das vendas dos 7 dias da semana.
 * - Calcular o faturamento total.
 * - Calcular a média diária de vendas.
 * - Identificar o maior valor vendido.
 * - Contabilizar quantos dias tiveram vendas acima da média.
 */

import java.util.Scanner;

public class Exercicio10_analise_de_vendas_semanais {

    public static void main(String[]args) {

        Scanner sc = new Scanner(System.in);

        double[] vet = new double[7];
        double total = 0;

        for (int i = 0; i < 7; i++) {
            System.out.print("Digite o valor vendido no dia " + (i + 1) + ": ");
            vet[i] = sc.nextDouble();
            total = total + vet[i];
        }

        double media = total / 7;
        double maiorVenda = vet[0];

        for (int i = 0; i < 7; i++) {
            if (vet[i] > maiorVenda) {
                maiorVenda = vet[i];
            }
        }

        int diasAcimaDaMedia = 0;

        for (int i = 0; i < 7; i++) {
            if (vet[i] > media) {
                diasAcimaDaMedia++;
            }
        }

        System.out.println("\n===== RELATÓRIO SEMANAL =====");

        System.out.printf("\nFaturamento total: R$ %.2f%n", total);
        System.out.printf("Média diária: R$ %.2f%n", media);
        System.out.printf("Maior Venda: R$ %.2f%n", maiorVenda);
        System.out.println("Dias acima da média: " + diasAcimaDaMedia);

        sc.close();
    }
}
