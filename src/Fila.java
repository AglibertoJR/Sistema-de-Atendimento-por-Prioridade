public class Fila {
    private No inicio;
    private No fim;
    private int tamanho;

    public void enfileirar(Cliente cliente) {
        if (cliente == null) throw new IllegalArgumentException("Cliente não pode ser nulo.");
        No novoNo = new No(cliente);
        if (estaVazia()) {
            inicio = novoNo;
            fim = novoNo;
        } else {
            fim.proximo = novoNo;
            fim = novoNo;
        }
        tamanho++;
    }

    public Cliente desenfileirar() {
        if (estaVazia()) return null;
        Cliente cliente = inicio.cliente;
        inicio = inicio.proximo;
        tamanho--;
        if (inicio == null) fim = null;
        return cliente;
    }

    public Cliente primeiro() {
        return estaVazia() ? null : inicio.cliente;
    }

    public boolean estaVazia() { return inicio == null; }
    public int tamanho() { return tamanho; }

    public void mostrarFila() {
        if (estaVazia()) {
            System.out.println("Fila vazia.");
            return;
        }
        No atual = inicio;
        while (atual != null) {
            System.out.println(atual.cliente);
            atual = atual.proximo;
        }
    }
}
