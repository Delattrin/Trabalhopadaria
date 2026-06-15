// Essa é a classe MAE do sistema.
// Todo produto do estoque, seja perecivel ou nao, vai herdar dela.
// Aqui ficam os atributos e comportamentos que TODOS os produtos têm em comum.
public class Produto {

    // Atributos com "protected" ao invés de "private"
    // protected = as classes filhas conseguem acessar diretamente, diferente do private
    protected String nome;
    protected double preco;
    protected int quantidade;
    protected String categoria;

    // Construtor da classe mãe
    // As classes filhas vão chamar esse construtor usando "super(...)"
    public Produto(String nome, double preco, int quantidade, String categoria) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.categoria = categoria;
    }

    // ─── GETTERS ────────────────────────────────────────────────
    // Métodos para LER os atributos de fora da classe

    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public int getQuantidade() { return quantidade; }
    public String getCategoria() { return categoria; }

    // ─── SETTERS ────────────────────────────────────────────────
    // Métodos para ALTERAR os atributos de fora da classe

    public void setNome(String nome) { this.nome = nome; }
    public void setPreco(double preco) { this.preco = preco; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    // ─── toString ───────────────────────────────────────────────
    // Esse método é sobrescrito (polimorfismo) nas classes filhas
    // Mas se por algum motivo chamarmos direto na classe mãe, cai aqui
    @Override
    public String toString() {
        return "Produto: " + nome +
               " | Preco: R$ " + preco +
               " | Quantidade: " + quantidade +
               " | Categoria: " + categoria;
    }
}
