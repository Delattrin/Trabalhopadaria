// Essa classe HERDA de Produto usando a palavra "extends"
// Isso significa que ProdutoPerecivel já tem tudo que Produto tem (nome, preco, etc.)
// e ainda adiciona o atributo extra: dataValidade
public class ProdutoPerecivel extends Produto {

    // Atributo exclusivo dos produtos perecíveis
    private String dataValidade;

    // Construtor da classe filha
    // Repara que recebemos todos os dados, incluindo a dataValidade
    public ProdutoPerecivel(String nome, double preco, int quantidade, String categoria, String dataValidade) {

        // "super" chama o construtor da classe mãe (Produto)
        // passamos os atributos que ela já sabe lidar
        super(nome, preco, quantidade, categoria);

        // esse atributo só existe aqui, então a gente mesmo atribui
        this.dataValidade = dataValidade;
    }

    public String getDataValidade() { return dataValidade; }
    public void setDataValidade(String dataValidade) { this.dataValidade = dataValidade; }

    // ─── POLIMORFISMO ───────────────────────────────────────────
    // Aqui está o polimorfismo: sobrescrevemos o toString da classe mãe
    // com @Override, que avisa ao Java que estamos substituindo o método original
    // Quando chamarmos System.out.println() em um ProdutoPerecivel, vai cair AQUI
    @Override
    public String toString() {
        return "Perecivel: " + nome +
               " | Preco: R$ " + preco +
               " | Quantidade: " + quantidade +
               " | Categoria: " + categoria +
               " | Validade: " + dataValidade;
    }
}
