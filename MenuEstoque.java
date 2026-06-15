import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

// Classe responsável pelo menu de produtos (estoque)
// É chamada pelo SistemaPadaria depois que o usuário faz login com sucesso
public class MenuEstoque {

    // Recebe o Scanner que já está sendo usado no sistema (evita abrir dois Scanners ao mesmo tempo)
    private Scanner sc;
    private Estoque estoque;

    public MenuEstoque(Scanner sc) {
        this.sc = sc;
        this.estoque = new Estoque();

        // Ao abrir o menu, carrega os produtos salvos no arquivo
        carregarProdutos();
    }

    // ─── MENU PRINCIPAL DO ESTOQUE ──────────────────────────────
    public void abrirMenu() {

        int opcao = -1;

        // Loop do menu de estoque: continua até o usuário escolher voltar (opcao 3)
        while (opcao != 3) {

            System.out.println("\n=== MENU ESTOQUE ===");
            System.out.println("1. Cadastrar produto");
            System.out.println("2. Listar produtos");
            System.out.println("3. Voltar");
            System.out.print("Escolha uma opcao: ");

            opcao = Integer.parseInt(sc.nextLine());

            if (opcao == 1) {

                cadastrarProduto();

            } else if (opcao == 2) {

                // O polimorfismo age aqui: cada produto imprime seu próprio toString()
                estoque.listarProdutos();

            } else if (opcao == 3) {

                System.out.println("Voltando ao menu principal...");

            } else {
                System.out.println("Opcao invalida. Tente novamente.");
            }
        }
    }

    // ─── CADASTRAR ───────────────────────────────────────────────
    private void cadastrarProduto() {

        // Primeiro perguntamos o tipo, pois cada um pede dados diferentes
        System.out.println("Tipo do produto:");
        System.out.println("1. Perecivel (tem validade)");
        System.out.println("2. Nao Perecivel (tem fornecedor)");
        System.out.print("Escolha: ");
        int tipo = Integer.parseInt(sc.nextLine());

        // Dados comuns a todos os produtos (atributos da classe mãe)
        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Preco: ");
        double preco = Double.parseDouble(sc.nextLine());

        System.out.print("Quantidade: ");
        int quantidade = Integer.parseInt(sc.nextLine());

        System.out.print("Categoria: ");
        String categoria = sc.nextLine();

        if (tipo == 1) {
            // Criamos um ProdutoPerecivel, que pede a data de validade a mais
            System.out.print("Data de validade (ex: 31/12/2025): ");
            String validade = sc.nextLine();

            // "extends Produto" significa que podemos guardar isso em uma variável do tipo Produto
            Produto p = new ProdutoPerecivel(nome, preco, quantidade, categoria, validade);
            estoque.cadastrarProduto(p);

        } else if (tipo == 2) {
            // Criamos um ProdutoNaoPerecivel, que pede o fornecedor a mais
            System.out.print("Fornecedor: ");
            String fornecedor = sc.nextLine();

            Produto p = new ProdutoNaoPerecivel(nome, preco, quantidade, categoria, fornecedor);
            estoque.cadastrarProduto(p);

        } else {
            System.out.println("Tipo invalido.");
            return;
        }

        // Salva tudo no arquivo txt depois de cadastrar
        salvarProdutos();
    }

    // ─── SALVAR ──────────────────────────────────────────────────
    // Salvamos o TIPO do produto na primeira coluna do arquivo
    // Assim, na hora de carregar, sabemos qual objeto criar
    // Formato:  PERECIVEL;Leite;4.5;50;Laticinios;10/01/2025
    //           NAOPERECIVEL;Arroz;8.0;200;Graos;FornecedorX
    private void salvarProdutos() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("produtos.txt"));

            for (Produto p : estoque.getProdutos()) {

                // "instanceof" verifica de qual tipo real o objeto é
                // mesmo que a variável seja do tipo Produto (classe mãe)
                if (p instanceof ProdutoPerecivel) {
                    ProdutoPerecivel pp = (ProdutoPerecivel) p; // cast: tratamos como ProdutoPerecivel para acessar getDataValidade()
                    bw.write("PERECIVEL;" + pp.getNome() + ";" + pp.getPreco() + ";" + pp.getQuantidade() + ";" + pp.getCategoria() + ";" + pp.getDataValidade());

                } else if (p instanceof ProdutoNaoPerecivel) {
                    ProdutoNaoPerecivel pnp = (ProdutoNaoPerecivel) p; // cast: tratamos como ProdutoNaoPerecivel para acessar getFornecedor()
                    bw.write("NAOPERECIVEL;" + pnp.getNome() + ";" + pnp.getPreco() + ";" + pnp.getQuantidade() + ";" + pnp.getCategoria() + ";" + pnp.getFornecedor());
                }

                bw.newLine();
            }

            bw.close();

        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }

    // ─── CARREGAR ────────────────────────────────────────────────
    // Lê o arquivo e recria cada objeto do tipo certo
    // O primeiro campo da linha nos diz se é PERECIVEL ou NAOPERECIVEL
    private void carregarProdutos() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("produtos.txt"));

            String linha;

            while ((linha = br.readLine()) != null) {

                // Divide a linha pelo ";" e pega os campos
                String[] campos = linha.split(";");

                String tipo       = campos[0];   // PERECIVEL ou NAOPERECIVEL
                String nome       = campos[1];
                double preco      = Double.parseDouble(campos[2]);
                int    quantidade = Integer.parseInt(campos[3]);
                String categoria  = campos[4];
                String extra      = campos[5];   // validade ou fornecedor

                // Com base no tipo salvo, criamos o objeto certo
                if (tipo.equals("PERECIVEL")) {
                    estoque.getProdutos().add(new ProdutoPerecivel(nome, preco, quantidade, categoria, extra));

                } else if (tipo.equals("NAOPERECIVEL")) {
                    estoque.getProdutos().add(new ProdutoNaoPerecivel(nome, preco, quantidade, categoria, extra));
                }
            }

            br.close();

        } catch (IOException e) {
            // Arquivo ainda não existe (primeira vez rodando) — tudo bem, lista fica vazia
        }
    }
}
