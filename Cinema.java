
package Matriz;

import java.util.Scanner;

public class Cinema {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);

        int[][] sala = new int[8][6];
        int opcao = 0;
        int ocupacao = 0;

        while (true) {
            System.out.println("Cinema - Sistema de reservas");
            System.out.println("Mapa de assentos:");

            for (int i = 0; i < sala.length; i++) {
                for (int j = 0; j < sala[i].length; j++) {
                    System.out.print(sala[i][j] + " ");
                }
                System.out.println();
            }

            System.out.println("Escolha uma opção: \n1 - Reservar assento \n2 - Cancelar reserva \n3 - Sair");
            opcao = Sc.nextInt();

            switch (opcao) {

                case 1:
                    System.out.println("Escolha a fileira de 1 a 8:");
                    int fileira = Sc.nextInt();

                    System.out.println("Escolha a cadeira de 1 a 6:");
                    int cadeira = Sc.nextInt();

                    if (fileira >= 1 && fileira <= 8 && cadeira >= 1 && cadeira <= 6) {
                        if (sala[fileira - 1][cadeira - 1] == 0) {
                            sala[fileira - 1][cadeira - 1] = 1;
                            System.out.println("Reserva efetuada com sucesso");
                        } else {
                            System.out.println("Assento ocupado.");
                        }
                    } else {
                        System.out.println("Assento inválido");
                    }
                    break;

                case 2:
                    System.out.println("Escolha a fileira (1 a 8):");
                    fileira = Sc.nextInt();

                    System.out.println("Escolha a cadeira (1 a 6):");
                    cadeira = Sc.nextInt();

                    if (fileira >= 1 && fileira <= 8 && cadeira >= 1 && cadeira <= 6) {
                        if (sala[fileira - 1][cadeira - 1] == 1) {
                            sala[fileira - 1][cadeira - 1] = 0;
                            System.out.println("Reserva cancelada com sucesso!");
                        } else {
                            System.out.println("Reserva não encontrada.");
                        }
                    } else {
                        System.out.println("Assento inválido!");
                    }
                    break;

                case 3:
                    System.out.println("Finalizando..");
                    Sc.close();
                    return;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }

            ocupacao = 0;

            for (int i = 0; i < sala.length; i++) {
                for (int j = 0; j < sala[i].length; j++) {
                    if (sala[i][j] == 1) {
                        ocupacao++;
                    }
                }
            }

            int taxa = (int) ((double) ocupacao / 48 * 100);

            System.out.println("Mapa de assentos:");

            for (int i = 0; i < sala.length; i++) {
                for (int j = 0; j < sala[i].length; j++) {
                    System.out.print(sala[i][j] + " ");
                }
                System.out.println();
            }

            System.out.println("A taxa de ocupação do cinema é: " + taxa + "%");
            System.out.println("Lugares disponíveis: " + (48 - ocupacao));
        }
    }
}
