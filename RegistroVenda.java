
package Matriz;

import java.util.Scanner;

public class RegistroVenda {
    public static void main(String[] args) {

        Scanner Sc = new Scanner(System.in);

        String[] diasSemana = {
                "Segunda", "Terça", "Quarta", "Quinta",
                "Sexta", "Sábado", "Domingo"};

        double[][] vendas = new double[7][3];
        double[] totalProduto = new double[3];
        double[] totalDia = new double[7];

        for (int dia = 0; dia < 7; dia++) {
            for (int produto = 0; produto < 3; produto++) {
                System.out.println(diasSemana[dia] + " | Produto " + (produto + 1));
                vendas[dia][produto] = Sc.nextDouble();
            }
        }

        for (int dia = 0; dia < 7; dia++) {
            for (int produto = 0; produto < 3; produto++) {
                System.out.println(vendas[dia][produto]);
            }
        }

        for (int dia = 0; dia < 7; dia++) {
            double total = 0;

            for (int produto = 0; produto < 3; produto++) {
                total += vendas[dia][produto];
            }

            totalDia[dia] = total;

            System.out.println("Total de " + diasSemana[dia] + ": R$ " + total);
        }

        for (int produto = 0; produto < 3; produto++) {
            double total = 0;

            for (int dia = 0; dia < 7; dia++) {
                total += vendas[dia][produto];
            }

            totalProduto[produto] = total;

            System.out.println("Total do produto " + (produto + 1) + ": R$ " + total);
        }

        double maiorFaturamento = totalProduto[0];
        int produtoMaior = 0;

        for (int produto = 1; produto < 3; produto++) {
            if (totalProduto[produto] > maiorFaturamento) {
                maiorFaturamento = totalProduto[produto];
                produtoMaior = produto;
            }
        }

        System.out.println("Produto com maior faturamento: " + (produtoMaior + 1));
        System.out.println("Maior faturamento: R$ " + maiorFaturamento);

        double maiorDia = totalDia[0];
        int diaMaior = 0;

        for (int dia = 1; dia < 7; dia++) {
            if (totalDia[dia] > maiorDia) {
                maiorDia = totalDia[dia];
                diaMaior = dia;
            }
        }

        System.out.println("Dia com maior faturamento: " + diasSemana[diaMaior]);
        System.out.println("Faturamento: R$ " + maiorDia);

        double totalSemana = 0;

        for (int dia = 0; dia < 7; dia++) {
            totalSemana += totalDia[dia];
        }

        System.out.println("Faturamento total da semana: R$ " + totalSemana);

    }
}
