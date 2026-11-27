package Matriz;

import java.util.Scanner;

public class Empresa {
    public static void main(String[] args) {
//* Linha i = produtos, coluna j = Depósitos.
// 1. Cadastrar a quantidade de produtos em cada depósito
// 2. Informar o estoque total de cada produto (i)
// 3. Informar o estoque total de cada depósito (j)
// 4. Mostrar o produto com maior quantidade armazenada
// 5. Apresentar o depósito com maior volume de estoque*//
        Scanner Sc = new Scanner(System.in);

        int[][] armazem = new int[3][3];
        /*Cadastro dos produtos em cada depósito*/

        for (int i = 0; i < armazem.length; i++) {
            for (int j = 0; j < armazem[i].length; j++) {
                System.out.println("--- Depósito  " + (j + 1) + " ---");
                System.out.println("Quantidade do produto " + (i + 1) + ":");
                armazem[i][j] = Sc.nextInt();
            }
        }
        /*Estoque total de cada produto e qual produto com maior quantidade*/
        int maiorQuantidadeProduto = -1;
        int produtoMaior = 0;

        for (int i = 0; i < armazem.length; i++) {
            int totalProd = 0;
            for (int j = 0; j < armazem[i].length; j++) {
                totalProd += armazem[i][j];
            }
            System.out.println("Total de cada produto " + (i + 1) + ": " + totalProd);

            if (totalProd > maiorQuantidadeProduto) {
                maiorQuantidadeProduto = totalProd;
                produtoMaior = i;
            }
        }

        System.out.println("Produto com maior quantidade armazenada: " +
                (produtoMaior + 1) + " (" + maiorQuantidadeProduto + " unidades)");

        /*Estoque total de cada depósito*/
        int maiorQuantidadeDeposito = -1;
        int depositoMaior = 0;

        for (int j = 0; j < armazem[0].length; j++) {
            int totalDep = 0;
            for (int i = 0; i < armazem.length; i++) {
                totalDep += armazem[i][j];

            }
            System.out.println("O total de cada depósito " + (j + 1) + ": " + totalDep);

            if (totalDep > maiorQuantidadeDeposito) {
                maiorQuantidadeDeposito = totalDep;
                depositoMaior = j;
            }
        }

        System.out.println("Depósito com maior volume de estoque: " +
                (depositoMaior + 1) + " (" + maiorQuantidadeDeposito + " unidades)");
    }
}
