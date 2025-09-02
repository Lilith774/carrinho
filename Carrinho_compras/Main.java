import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Criando jogos disponíveis
        Jogo[] catalogo = {
            new Jogo("Cyberpunk 2077", 199.90, 2),
            new Jogo("The Witcher 3", 149.90, 3),
            new Jogo("Minecraft", 99.90, 5),
            new Jogo("GTA V", 79.90, 4),
            new Jogo("Elden Ring", 249.90, 2)
        };

        Carrinho carrinho = new Carrinho();
        int opcao;

        do {
            System.out.println("\n=== LOJINHA DE JOGOS ===");
            System.out.println("1 - Listar jogos disponíveis");
            System.out.println("2 - Adicionar jogo ao carrinho");
            System.out.println("3 - Ver carrinho");
            System.out.println("4 - Finalizar compra");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("\n=== Catálogo de Jogos ===");
                    for (int i = 0; i < catalogo.length; i++) {
                        System.out.println((i + 1) + " - " + catalogo[i]);
                    }
                    break;

                case 2:
                    System.out.print("Digite o número do jogo: ");
                    int escolha = sc.nextInt();
                    if (escolha >= 1 && escolha <= catalogo.length) {
                        Jogo jogoEscolhido = catalogo[escolha - 1];
                        if (jogoEscolhido.getEstoque() > 0) {
                            jogoEscolhido.reduzirEstoque(1);
                            carrinho.adicionarJogo(
                                new Jogo(jogoEscolhido.getNome(), jogoEscolhido.getPreco(), 1)
                            );
                            System.out.println(jogoEscolhido.getNome() + " adicionado ao carrinho!");
                        } else {
                            System.out.println("Jogo esgotado!");
                        }
                    } else {
                        System.out.println("Opção inválida.");
                    }
                    break;

                case 3:
                    carrinho.listarCarrinho();
                    break;

                case 4:
                    carrinho.listarCarrinho();
                    System.out.println("Compra finalizada! Obrigado por comprar conosco.");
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
