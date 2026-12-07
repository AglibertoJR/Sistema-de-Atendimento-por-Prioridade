/**
 * Fachada que integra as três filas FIFO e a tabela hash de consulta por senha.
 */
public class FilaPrioridade {
    private final Fila filaAlta = new Fila();
    private final Fila filaMedia = new Fila();
    private final Fila filaNormal = new Fila();
    private final TabelaHashClientes clientesPorSenha;

    public FilaPrioridade() {
        this(101);
    }

    public FilaPrioridade(int capacidadeTabela) {
        clientesPorSenha = new TabelaHashClientes(capacidadeTabela);
    }

    public boolean cadastrarCliente(Cliente cliente) {
        if (cliente == null) throw new IllegalArgumentException("Cliente não pode ser nulo.");
        if (clientesPorSenha.buscar(cliente.getSenha()) != null) return false;
        if (!clientesPorSenha.inserir(cliente)) return false;

        filaDaPrioridade(cliente.getPrioridade()).enfileirar(cliente);
        return true;
    }

    public Cliente buscarCliente(int senha) {
        return clientesPorSenha.buscar(senha);
    }

    public Cliente atenderProximo() {
        Cliente atendido;
        if (!filaAlta.estaVazia()) atendido = filaAlta.desenfileirar();
        else if (!filaMedia.estaVazia()) atendido = filaMedia.desenfileirar();
        else if (!filaNormal.estaVazia()) atendido = filaNormal.desenfileirar();
        else return null;

        clientesPorSenha.remover(atendido.getSenha());
        return atendido;
    }

    private Fila filaDaPrioridade(int prioridade) {
        return switch (prioridade) {
            case Cliente.PRIORIDADE_ALTA -> filaAlta;
            case Cliente.PRIORIDADE_MEDIA -> filaMedia;
            case Cliente.PRIORIDADE_NORMAL -> filaNormal;
            default -> throw new IllegalArgumentException("Prioridade inválida.");
        };
    }

    public int totalAguardando() { return clientesPorSenha.tamanho(); }
    public int tamanhoFilaAlta() { return filaAlta.tamanho(); }
    public int tamanhoFilaMedia() { return filaMedia.tamanho(); }
    public int tamanhoFilaNormal() { return filaNormal.tamanho(); }

    public void mostrarFilas() {
        System.out.println("\\n--- PRIORIDADE ALTA ---");
        filaAlta.mostrarFila();
        System.out.println("\\n--- PRIORIDADE MÉDIA ---");
        filaMedia.mostrarFila();
        System.out.println("\\n--- PRIORIDADE NORMAL ---");
        filaNormal.mostrarFila();
    }
}
