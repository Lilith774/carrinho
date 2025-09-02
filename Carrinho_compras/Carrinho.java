import java.util.ArrayList;
import java.util.List;

public class Carrinho {
    private List<Jogo> jogos = new ArrayList<>();

    public void adicionarJogo(Jogo jogo) {
        jogos.add(jogo);
    }

    public void listarCarrinho() {
        if (jogos.isEmpty()) {
            System.out.println("Carrinho vazio.");
        } else {
            System.out.println("=== Seu Carrinho ===");
            for (Jogo j : jogos) {
                System.out.println(j.getNome() + " - R$" + j.getPreco());
            }
            System.out.println("Total: R$" + calcularTotal());
        }
    }

    public double calcularTotal() {
        double total = 0;
        for (Jogo j : jogos) {
            total += j.getPreco();
        }
        return total;
    }
}
