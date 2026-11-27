package Matriz;

import java.util.Scanner;

public class
Competicao {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);

        double[][] salto = new double[10][3];
        double[] recordes = new double[10];
        int[] ranking = new int[10];

        for (int i = 0; i < salto.length; i++) {
            double maiorSalto = 0;
            double somaSalto = 0;
            for (int j = 0; j < salto[i].length; j++) {
                System.out.println("Atleta " + (i + 1) + " Salto " + (j + 1) + ":");
                salto[i][j] = Sc.nextDouble();
                somaSalto += salto[i][j];
                if (salto[i][j] > maiorSalto) {
                    maiorSalto = salto[i][j];
                }
            }
            System.out.println("O maior salto do atleta " + (i + 1) + " foi: " + maiorSalto);
            double mediaSalto = somaSalto / salto[i].length;
            System.out.println("A média dos saltos do atleta " + (i + 1) + " foi: " + mediaSalto);
            recordes[i] = maiorSalto;
        }
        double maiorDistancia = recordes[0];
        int atletaCampeao = 0;
        for (int i = 0; i < recordes.length; i++) {
            if (recordes[i] > maiorDistancia) {
                maiorDistancia = recordes[i];
                atletaCampeao = i;
            }
        }
        for (int i = 0; i < ranking.length; i++) {
            ranking[i] = -1;
        }

        for (int i = 0; i < ranking.length; i++) {
            double maior = -1;
            int atleta = -1;

            for (int j = 0; j < recordes.length; j++) {
                if (recordes[j] > maior && ranking[j] == -1) {
                    maior = recordes[j];
                    atleta = j;
                }
            }
            ranking[i] = atleta;
        }
        for (int i = 0; i < ranking.length; i++) {
            int atleta = ranking[i];

            System.out.println((i + 1) + " lugar: Atleta " +
                    (atleta + 1) + " - " + recordes[atleta] + " metros");
        }
        System.out.println("CAMPEAO: Atleta " + (ranking[0] + 1) + " com " + recordes[ranking[0]] + " metros");
    }
}
