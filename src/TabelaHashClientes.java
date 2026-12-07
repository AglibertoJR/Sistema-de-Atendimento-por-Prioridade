/**
 * Tabela hash própria, com tratamento de colisões por encadeamento separado.
 * A chave é a senha do cliente.
 */
public class TabelaHashClientes {
    private final NoHash[] tabela;
    private int quantidade;

    public TabelaHashClientes(int capacidade) {
        if (capacidade <= 0) throw new IllegalArgumentException("Capacidade deve ser positiva.");
        tabela = new NoHash[capacidade];
    }

    private int indice(int chave) {
        return Math.floorMod(Integer.hashCode(chave), tabela.length);
    }

    public boolean inserir(Cliente cliente) {
        if (cliente == null) throw new IllegalArgumentException("Cliente não pode ser nulo.");
        int posicao = indice(cliente.getSenha());
        NoHash atual = tabela[posicao];

        while (atual != null) {
            if (atual.chave == cliente.getSenha()) return false;
            atual = atual.proximo;
        }

        tabela[posicao] = new NoHash(cliente.getSenha(), cliente, tabela[posicao]);
        quantidade++;
        return true;
    }

    public Cliente buscar(int senha) {
        int posicao = indice(senha);
        NoHash atual = tabela[posicao];
        while (atual != null) {
            if (atual.chave == senha) return atual.cliente;
            atual = atual.proximo;
        }
        return null;
    }

    public Cliente remover(int senha) {
        int posicao = indice(senha);
        NoHash atual = tabela[posicao];
        NoHash anterior = null;

        while (atual != null) {
            if (atual.chave == senha) {
                if (anterior == null) tabela[posicao] = atual.proximo;
                else anterior.proximo = atual.proximo;
                quantidade--;
                return atual.cliente;
            }
            anterior = atual;
            atual = atual.proximo;
        }
        return null;
    }

    public int tamanho() { return quantidade; }
    public int capacidade() { return tabela.length; }
    public boolean estaVazia() { return quantidade == 0; }
}
