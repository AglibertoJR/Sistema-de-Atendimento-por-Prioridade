import java.util.Objects;

public class Cliente {
    public static final int PRIORIDADE_ALTA = 1;
    public static final int PRIORIDADE_MEDIA = 2;
    public static final int PRIORIDADE_NORMAL = 3;

    private final String nome;
    private final int senha;
    private final int prioridade;

    public Cliente(String nome, int senha, int prioridade) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do cliente não pode ficar vazio.");
        }
        if (senha <= 0) {
            throw new IllegalArgumentException("A senha deve ser um número positivo.");
        }
        if (prioridade < PRIORIDADE_ALTA || prioridade > PRIORIDADE_NORMAL) {
            throw new IllegalArgumentException("Prioridade inválida. Use 1 (alta), 2 (média) ou 3 (normal).");
        }
        this.nome = nome.trim();
        this.senha = senha;
        this.prioridade = prioridade;
    }

    public String getNome() { return nome; }
    public int getSenha() { return senha; }
    public int getPrioridade() { return prioridade; }

    public String getDescricaoPrioridade() {
        return switch (prioridade) {
            case PRIORIDADE_ALTA -> "ALTA";
            case PRIORIDADE_MEDIA -> "MÉDIA";
            default -> "NORMAL";
        };
    }

    @Override
    public String toString() {
        return "Senha: " + senha + " | Nome: " + nome
                + " | Prioridade: " + getDescricaoPrioridade();
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) return true;
        if (!(objeto instanceof Cliente outro)) return false;
        return senha == outro.senha;
    }

    @Override
    public int hashCode() {
        return Objects.hash(senha);
    }
}
