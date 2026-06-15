//BIBLIOTECA DE USUÁRIO
import java.util.ArrayList;

//SUBCLASSE USUÁRIO
public class Usuario extends Pessoa {
    // ATRIBUTOS
    private String login;
    private String senhaAtual;
    private int tentativas;
    private ArrayList<String> historicoSenhas;

    // CONSTRUTORES
    public Usuario() {
        historicoSenhas = new ArrayList<>();
        tentativas = 0;
    }
    public Usuario(String nome, String cpf, String login, String senhaAtual) {
        super(nome, cpf);
        this.login = login;
        this.senhaAtual = senhaAtual;
        this.tentativas = 0;
        this.historicoSenhas = new ArrayList<>();
        // adicionar senha inicial ao histórico
        historicoSenhas.add(senhaAtual);
    }

    // GETTERS E SETTERS
    public String getLogin() {return login;}
    public void setLogin(String login) {this.login = login;}
    public String getSenhaAtual() {return senhaAtual;}
    public void setSenhaAtual(String senhaAtual) {this.senhaAtual = senhaAtual;}
    public int getTentativas() {return tentativas;}
    public void setTentativas(int tentativas) {this.tentativas = tentativas;}
    public ArrayList<String> getHistoricoSenhas() {return historicoSenhas;}
    public void setHistoricoSenhas(ArrayList<String> historicoSenhas) {this.historicoSenhas = historicoSenhas;}

    // MÉTODOS DO SISTEMA

    //Verfica se a senha digitada é igual a senha atual do usuário, se for, reseta as tentativas e retorna true, caso contrário, incrementa as tentativas e retorna false.
    public boolean autenticar(String senhaDigitada) {
        if (senhaAtual.equals(senhaDigitada)) {
            resetarTentativas();
            return true;
        }
        // Se a senha estiver incorreta, incrementa as tentativas e retorna false
        incrementarTentativas();
        return false;
    }

    // Incrementa o número de tentativas de login
    public void incrementarTentativas() {
        tentativas++;
    }

    // Se a senha estiver correta, reseta as tentativas para 0
    public void resetarTentativas() {
        tentativas = 0;
    }

    // Verifica se o usuário atingiu o limite de tentativas (3)
    public boolean atingiuLimiteTentativas() {
        return tentativas >= 3;
    }

    // Verifica se a nova senha é diferente das últimas 3 senhas usadas
    public boolean senhaValida(String novaSenha) {
        for (String senha : historicoSenhas) {
            if (senha.equals(novaSenha)) {
                return false;
            }
        }
        return true;
    }

    // Altera a senha do usuário, adicionando a nova senha ao histórico e garantindo que o histórico mantenha apenas as últimas 3 senhas
    public boolean alterarSenha(String novaSenha) {
        if (!senhaValida(novaSenha)) {
            return false;
        }
        historicoSenhas.add(novaSenha);
        if (historicoSenhas.size() > 3) {
            historicoSenhas.remove(0);
        }
        senhaAtual = novaSenha;
        return true;
    }

    // toString
    @Override
    public String toString() {
        return super.toString() +
                "\nLogin: " + login;
    }
}
