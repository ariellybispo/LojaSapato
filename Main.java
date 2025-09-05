import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Vetor loja = new Vetor(20);
        int opcao;

        do {
            System.out.println("\n--- Loja de Sapatos da Arielly :) ---");
            System.out.println("1 - Adicionar Sapato");
            System.out.println("2 - Listar Sapatos");
            System.out.println("3 - Pesquisar Sapato");
            System.out.println("4 - Alterar Sapato");
            System.out.println("5 - Excluir Sapato");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Tamanho: ");
                    int tamanho = sc.nextInt();
                    System.out.print("Preço: ");
                    double preco = sc.nextDouble();
                    sc.nextLine();
                    if (loja.adicionar(new Sapato(nome, tamanho, preco))) {
                        System.out.println("Sapato adicionado!");
                    } else {
                        System.out.println("Loja cheia!");
                    }
                    break;
                case 2:
                    loja.listar();
                    break;
                case 3:
                    System.out.print("Nome do sapato: ");
                    String pesq = sc.nextLine();
                    int pos = loja.buscar(pesq);
                    if (pos != -1) {
                        System.out.println("Sapato encontrado:");
                        loja.getElemento(pos).mostrar(); 
                    } else {
                        System.out.println("Não encontrado!");
                    }
                    break;
                case 4:
                    System.out.print("Nome do sapato para alterar: ");
                    String antigo = sc.nextLine();
                    System.out.print("Novo nome: ");
                    String novoNome = sc.nextLine();
                    System.out.print("Novo tamanho: ");
                    int novoTam = sc.nextInt();
                    System.out.print("Novo preço: ");
                    double novoPreco = sc.nextDouble();
                    sc.nextLine();
                    if (loja.alterar(antigo, new Sapato(novoNome, novoTam, novoPreco))) {
                        System.out.println("Sapato alterado!");
                    } else {
                        System.out.println("Não encontrado!");
                    }
                    break;
                case 5:
                    System.out.print("Nome do sapato para excluir: ");
                    String excluir = sc.nextLine();
                    if (loja.excluir(excluir)) {
                        System.out.println("Sapato excluído!");
                    } else {
                        System.out.println("Não encontrado!");
                    }
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }
}
