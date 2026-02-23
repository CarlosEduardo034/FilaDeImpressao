public enum Main {

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FilaImpressao fila = new FilaImpressao();
        int opcao;

        do {
            System.out.println("\n=== SISTEMA DE IMPRESSÃO ===");
            System.out.println("1 - Adicionar trabalho");
            System.out.println("2 - Imprimir próximo trabalho");
            System.out.println("3 - Exibir fila de impressão");
            System.out.println("4 - Verificar se fila está vazia");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("ID do aluno: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nome do arquivo: ");
                    String nome = scanner.nextLine();

                    System.out.print("Número de páginas: ");
                    int paginas = scanner.nextInt();

                    TrabalhoImpressao trabalho = new TrabalhoImpressao(id, nome, paginas);
                    fila.adicionarTrabalho(trabalho);
                    break;

                case 2:
                    TrabalhoImpressao impresso = fila.imprimirProximo();
                    if (impresso != null) {
                        System.out.println("Imprimindo: " + impresso);
                    }
                    break;

                case 3:
                    fila.exibirFila();
                    break;

                case 4:
                    if (fila.filaVazia()) {
                        System.out.println("A fila está vazia.");
                    } else {
                        System.out.println("A fila NÃO está vazia.");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}}
