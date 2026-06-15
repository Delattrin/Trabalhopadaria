// biblioteca para manipulação de arquivos, leitura e escrita
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

// Classe responsável por gerenciar a leitura e escrita dos usuários em um arquivo CSV
public class arquivousuario {

    // Método para salvar um novo usuário no arquivo CSV.
    public void salvarUsuario(Usuario usuario) {

        // Garante que a pasta "src" existe antes de tentar criar o arquivo dentro dela
        new java.io.File("src").mkdirs();

        // Tenta abrir o arquivo "usuarios.csv" para escrita. Se o arquivo não existir, ele será criado. O modo "true" indica que os dados serão adicionados ao final do arquivo, sem sobrescrever o conteúdo existente.
        try {

            // Cria um objeto FileWriter para escrever no arquivo "usuarios.csv" em modo de adição (append)
            FileWriter escritor = new FileWriter("src/usuarios.csv", true);

            // Formata os dados do usuário em uma linha no formato CSV (separado por ponto e vírgula) e escreve essa linha no arquivo usando o FileWriter
            String linha =
                    usuario.getNome() + ";" +
                    usuario.getCpf() + ";" +
                    usuario.getLogin() + ";" +
                    usuario.getSenhaAtual() +
                    "\n";

            escritor.write(linha);

            escritor.close();

            System.out.println("Usuário salvo no arquivo.");

        } catch (IOException e) {

            System.out.println(
                    "Erro ao salvar usuário."
            );

            // Imprime a pilha de erros para ajudar na depuração caso ocorra uma exceção durante a escrita no arquivo
            e.printStackTrace();
        }
    }

    // Método para atualizar os dados de um usuário existente no arquivo CSV.
    public void atualizarUsuario(Usuario usuario) {
        try {
            ArrayList<String> linhas = new ArrayList<>();
            BufferedReader leitor = new BufferedReader(new FileReader("src/usuarios.csv"));

            String linha;

            // Lê o arquivo linha por linha, verifica se a linha corresponde ao usuário que está sendo atualizado (comparando o login). Se encontrar a linha do usuário, atualiza os dados dessa linha com as informações do objeto Usuario fornecido. Todas as linhas (atualizadas ou não) são armazenadas em uma lista para serem reescritas no arquivo posteriormente.
            while ((linha = leitor.readLine()) != null) {
                String[] dados = linha.split(";");

                if (dados.length >= 3 && dados[2].equals(usuario.getLogin())) {
                    linha = usuario.getNome() + ";" +
                            usuario.getCpf() + ";" +
                            usuario.getLogin() + ";" +
                            usuario.getSenhaAtual();
                }

                linhas.add(linha);
            }

            leitor.close();

            // Reescreve o arquivo "usuarios.csv" com as linhas atualizadas. O modo de escrita padrão (sem o "true") sobrescreve o conteúdo do arquivo, garantindo que as alterações sejam salvas corretamente.
            FileWriter escritor = new FileWriter("src/usuarios.csv");
            for (String l : linhas) {
                escritor.write(l + "\n");
            }
            escritor.close();

            System.out.println("Usuário atualizado no arquivo.");

        } catch (IOException e) {
            System.out.println(
                    "Erro ao atualizar usuário."
            );
            e.printStackTrace();
        }
    }

    // Método para carregar um usuário do arquivo CSV com base no login fornecido. Ele lê o arquivo linha por linha, procura a linha que corresponde ao login do usuário e, se encontrado, cria e retorna um objeto Usuario com os dados carregados. Se o usuário não for encontrado, retorna null.
    public Usuario carregarUsuario(String loginBuscado) {

        try {

            BufferedReader leitor =
                    new BufferedReader(
                            new FileReader("src/usuarios.csv")
                    );

            String linha;

            // Lê o arquivo linha por linha, divide cada linha em campos usando o ponto e vírgula como separador e verifica se o campo de login corresponde ao login buscado. Se encontrar uma correspondência, fecha o leitor e retorna um novo objeto Usuario com os dados carregados. Se chegar ao final do arquivo sem encontrar o usuário, fecha o leitor e retorna null.
            while ((linha = leitor.readLine()) != null) {

                String[] dados = linha.split(";");

                String nome = dados[0];
                String cpf = dados[1];
                String login = dados[2];
                String senha = dados[3];

                if (login.equals(loginBuscado)) {

                    leitor.close();

                    return new Usuario(
                            nome,
                            cpf,
                            login,
                            senha
                    );
                }
            }

            leitor.close();

        } catch (IOException e) {

            System.out.println(
                    "Erro ao carregar usuário."
            );

            e.printStackTrace();
        }

        return null;
    }
}
