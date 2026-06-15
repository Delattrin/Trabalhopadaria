// Segunda classe filha que também herda de Produto
// Produtos não perecíveis não têm validade, mas têm um fornecedor
public class ProdutoNaoPerecivel extends Produto {

    // Atributo exclusivo dos produtos não perecíveis
    private String fornecedor;

    // Construtor: chama o super() pra inicializar o que a classe mãe já cuida
    public ProdutoNaoPerecivel(String nome, double preco, int quantidade, String categoria, String fornecedor) {
        super(nome, preco, quantidade, categoria);
        this.fornecedor = fornecedor;
    }

    public String getFornecedor() { return fornecedor; }
    public void setFornecedor(String fornecedor) { this.fornecedor = fornecedor; }

    // ─── POLIMORFISMO ───────────────────────────────────────────
    // Sobrescrevemos o toString da classe mãe mais uma vez, agora mostrando o fornecedor
    // Isso é polimorfismo: o mesmo método (toString) se comporta diferente
    // dependendo de qual objeto está sendo usado (Perecivel ou NaoPerecivel)
    @Override
    public String toString() {
        return "Nao Perecivel: " + nome +
               " | Preco: R$ " + preco +
               " | Quantidade: " + quantidade +
               " | Categoria: " + categoria +
               " | Fornecedor: " + fornecedor;
    }
}
