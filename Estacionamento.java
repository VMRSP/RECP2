package Matriz;

import java.util.Scanner;

public class Estacionamento {

    //1. mapa das vagas
    public static void exibirMapa(int[][] vagas) {
        //vagas.lenght = retorna quantidade de linhas
        for (int f = 0; f < vagas.length; f++) {
            //vagas[f].lenght = retorna quantas colunas há nas linhas.
            for (int v = 0; v < vagas[f].length; v++) {
                System.out.print(vagas[f][v] + " ");
                //* print: imprime sem pular linha, println: pula linha no fim da fileira
            }
            System.out.println();
        }
    }

    //2. Info das vagas livres
    public static int contarLivres(int[][] vagas) {
        int livres = 0;
        for (int f = 0; f < vagas.length; f++) {
            for (int v = 0; v < vagas[f].length; v++) {
                if (vagas[f][v] == 0) {
                    livres++;
                }
            }
        }
        return livres;
    }

    //2.1 Info das vagas ocupadas
    public static int contarOcupadas(int[][] vagas) {
        int ocupadas = 0;
        for (int f = 0; f < vagas.length; f++) {
            for (int v = 0; v < vagas[f].length; v++) {
                if (vagas[f][v] == 1) {
                    ocupadas++;
                }
            }
        }
        return ocupadas;
    }

    //3. Fileira com mais carro
    public static int fileiraComMaisCarros(int[][] vagas) {
        int maiorSoma = 0;
        int fileiraVencedora = 0;
        for (int f = 0; f < vagas.length; f++) {
            int somaCarros = 0;
            for (int v = 0; v < vagas[f].length; v++) {
                somaCarros += vagas[f][v];
            }
            if (somaCarros > maiorSoma) {
                maiorSoma = somaCarros;
                fileiraVencedora = f;
            }
        }
        return fileiraVencedora;
    }

    //4. Alterar estado
    public static void alterarVaga(int[][] vagas, int fileira, int vaga) {
        if (fileira < 1 || fileira > 5 || vaga < 1 || vaga > 10) {
            System.out.println("Inválido");
        } else {
            int linha = fileira - 1;
            int coluna = vaga - 1;

            if (vagas[linha][coluna] == 0) {
                vagas[linha][coluna] = 1;
                System.out.println("Vaga ocupada.");
            } else {
                vagas[linha][coluna] = 0;
                System.out.println("Vaga liberada.");
            }
        }
    }

    // menu

    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);

        // 0 - Vaga livre, 1 - Vaga ocupada.
        int[][] vagas = new int[5][10];
        int opcao;

        do {
            System.out.println("1 - Exibir mapa de vagas");
            System.out.println("2 - Checar vagas livres");
            System.out.println("3 - Checar vagas ocupadas");
            System.out.println("4 - Fileira com mais carros");
            System.out.println("5 - Alterar uma vaga");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = Sc.nextInt();

            switch (opcao) {
                case 1:
                    exibirMapa(vagas);
                    break;
                case 2:
                    System.out.println("Vagas livres: " + contarLivres(vagas));
                    break;
                case 3:
                    System.out.println("Vagas ocupadas: " + contarOcupadas(vagas));
                    break;
                case 4:
                    int vencedora = fileiraComMaisCarros(vagas);
                    System.out.println("A fileira com mais carros é a " + (vencedora + 1));
                    break;
                case 5:
                    System.out.print("Fileira (1 a 5): ");
                    int fileira = Sc.nextInt();
                    System.out.print("Vaga (1 a 10): ");
                    int vaga = Sc.nextInt();
                    alterarVaga(vagas, fileira, vaga);
                    break;
                case 0:
                    System.out.println("Encerrando");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }
}