import java.util.Scanner;

// Onde tudo entra em ação
public class SistemaPadaria {

    // ATRIBUTOS
    private Scanner sc;
    private arquivousuario arquivousuario;

    // CONSTRUTOR
    public SistemaPadaria() {
        sc = new Scanner(System.in);
        arquivousuario = new arquivousuario();
    }

    // MÉTODO PRINCIPAL
    public void iniciar() {

        int opcao;

        // Loop principal do sistema, onde o usuário pode escolher entre cadastrar, fazer login ou sair
        do {

            System.out.println("\n===== PADARIA =====");
            System.out.println("1 - Cadastrar Usuário");
            System.out.println("2 - Fazer Login");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            opcao = Integer.parseInt(sc.nextLine());

            switch (opcao) {

                // Caso 1, chama o método de cadastro
                case 1:
                    cadastrarUsuario();
                    break;

                // Caso 2, chama o método de login e, se o login for bem-sucedido, exibe o menu principal
                case 2:

                    Usuario usuario = fazerLogin();

                    if (usuario != null) {
                        menuPrincipal(usuario);
                    }

                    break;

                case 0:
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);
    }

    // Método para cadastrar um novo usuário
    private void cadastrarUsuario() {

        System.out.println("\n=== CADASTRO ===");

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        System.out.print("Login: ");
        String login = sc.nextLine();

        System.out.print("Senha: ");
        String senha = sc.nextLine();

        // Cria um novo objeto Usuario com os dados fornecidos e salva no arquivo usando o arquivousuario
        Usuario usuario =
                new Usuario(nome, cpf, login, senha);

        arquivousuario.salvarUsuario(usuario);

        System.out.println("Usuário cadastrado com sucesso!");
    }

    // Método para realizar o login do usuário
    private Usuario fazerLogin() {

        System.out.println("\n=== LOGIN ===");

        System.out.print("Login: ");
        String login = sc.nextLine();

        // Carrega o usuário do arquivo usando o arquivousuario. Se o usuário não for encontrado, exibe uma mensagem e retorna null
        Usuario usuario = arquivousuario.carregarUsuario(login);

        if (usuario == null) {

            System.out.println("Usuário não encontrado.");
            return null;
        }

        // Loop para autenticar a senha.
        while (true) {

            System.out.print("Senha: ");
            String senha = sc.nextLine();

            if (usuario.autenticar(senha)) {

                System.out.println("Login realizado com sucesso!");
                return usuario;
            }

            System.out.println("Senha incorreta.");

            // Verifica se o usuário atingiu o limite de tentativas. Se sim, solicita que ele crie uma nova senha e atualiza o usuário no arquivo usando o arquivousuario
            if (usuario.atingiuLimiteTentativas()) {

                System.out.println(
                        "Você errou 3 vezes. Crie uma nova senha."
                );

                boolean alterada = false;

                // Loop para garantir que a nova senha seja diferente das últimas 3 senhas usadas. Se a senha for válida, atualiza o usuário no arquivo usando o arquivousuario
                while (!alterada) {

                    System.out.print("Nova senha: ");
                    String novaSenha = sc.nextLine();

                    alterada = usuario.alterarSenha(novaSenha);

                    if (!alterada) {

                        System.out.println(
                                "A senha não pode ser igual às últimas 3."
                        );
                    }
                }

                if (alterada) {
                    arquivousuario.atualizarUsuario(usuario);
                }

                usuario.resetarTentativas();
            }
        }
    }

    // Método para exibir o menu principal do sistema após o login bem-sucedido.
    // Aqui é onde o usuário logado entra no menu de estoque
    private void menuPrincipal(Usuario usuario) {

        System.out.println(
                "\nBem-vindo, " + usuario.getNome()
        );

        // Cria o menu de estoque passando o mesmo Scanner que já está em uso
        // Assim não abrimos dois Scanners ao mesmo tempo (isso causaria erro de leitura)
        MenuEstoque menuEstoque = new MenuEstoque(sc);
        menuEstoque.abrirMenu();
    }
}
