// Importamos o ArrayList, que é uma lista dinâmica (cresce conforme adicionamos itens)
import java.util.ArrayList;

// Classe responsável por gerenciar todos os produtos do estoque
public class Estoque {

    // A lista é do tipo Produto (classe mãe), mas dentro dela podemos guardar
    // tanto ProdutoPerecivel quanto ProdutoNaoPerecivel — isso também é polimorfismo!
    private ArrayList<Produto> produtos;

    // Construtor: quando criamos um Estoque, a lista começa vazia
    public Estoque() {
        this.produtos = new ArrayList<>();
    }

    // ─── CADASTRAR ──────────────────────────────────────────────
    // Recebe qualquer objeto do tipo Produto (ou filhos dele) e adiciona na lista
    public void cadastrarProduto(Produto produto) {
        produtos.add(produto);
        System.out.println("Produto cadastrado com sucesso: " + produto.getNome());
    }

    // ─── LISTAR ─────────────────────────────────────────────────
    // Percorre a lista e imprime cada produto
    // O toString() chamado vai ser o da classe correta: Perecivel ou NaoPerecivel
    // Isso é o polimorfismo funcionando na prática!
    public void listarProdutos() {
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        System.out.println("\n=== LISTA DE PRODUTOS ===");
        for (Produto p : produtos) {
            System.out.println(p); // chama o toString() do tipo real do objeto
        }
        System.out.println("=========================");
    }

    // ─── BUSCAR ─────────────────────────────────────────────────
    // Percorre a lista procurando um produto pelo nome
    // Retorna o Produto encontrado, ou null se não existir
    public Produto buscarPorNome(String nome) {
        for (Produto p : produtos) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                return p;
            }
        }
        return null;
    }

    // ─── GET PRODUTOS ───────────────────────────────────────────
    // Retorna a lista inteira (usado para salvar no arquivo txt)
    public ArrayList<Produto> getProdutos() {
        return produtos;
    }
}
