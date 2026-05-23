import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Livro[] pilha = new Livro[10];

        int topo = -1;

        int opcao;

        do {

            System.out.println("\n===== LIVRARIA =====");
            System.out.println("1 - Adicionar livro");
            System.out.println("2 - Remover livro");
            System.out.println("3 - Buscar livro pelo nome");
            System.out.println("4 - Listar livros");
            System.out.println("5 - Contar livros");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                //ADD
                case 1:

                    if (topo == pilha.length - 1) {
                        System.out.println("Livraria cheia!");
                    } else {

                        System.out.print("Nome do livro: ");
                        String nome = sc.nextLine();

                        System.out.print("Autor: ");
                        String autor = sc.nextLine();

                        System.out.print("Quantidade de paginas: ");
                        int paginas = sc.nextInt();
                        sc.nextLine();

                        Livro livro = new Livro(nome, autor, paginas);

                        topo++;
                        pilha[topo] = livro;

                        System.out.println("Livro adicionado com sucesso!");
                    }

                    break;

                //EXCLUIR
                case 2:

                    if (topo == -1) {
                        System.out.println("Livraria vazia!");
                    } else {

                        System.out.println("Livro removido: " + pilha[topo]);

                        pilha[topo] = null;
                        topo--;
                    }

                    break;

                //BUSCAR
                case 3:

                    if (topo == -1) {
                        System.out.println("Livraria vazia!");
                    } else {

                        System.out.print("Digite o nome do livro: ");
                        String busca = sc.nextLine();

                        boolean encontrado = false;

                        for (int i = 0; i <= topo; i++) {

                            if (pilha[i].nome.equalsIgnoreCase(busca)) {
                                System.out.println("Livro encontrado:");
                                System.out.println(pilha[i]);
                                encontrado = true;
                            }
                        }

                        if (!encontrado) {
                            System.out.println("Livro nao encontrado!");
                        }
                    }

                    break;

                //LISTA
                case 4:

                    if (topo == -1) {
                        System.out.println("livraria vazia!");
                    } else {

                        System.out.println("\n=== LIVROS ===");

                        for (int i = topo; i >= 0; i--) {
                            System.out.println(pilha[i]);
                        }
                    }

                    break;

                //CONTAR
                case 5:

                    System.out.println("Quantidade de livros: " + (topo + 1));

                    break;
            }
        } while (opcao != 0);
    }
}