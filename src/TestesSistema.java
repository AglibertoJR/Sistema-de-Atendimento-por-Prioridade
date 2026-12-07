public class TestesSistema {
    public static void main(String[] args) {
        testarFila();
        testarTabelaHash();
        testarIntegracaoEOrdemDeAtendimento();
        testarValidacoes();
        System.out.println("\nTodos os testes foram executados com sucesso.");
    }

    private static void testarFila() {
        Fila fila = new Fila();
        verificar(fila.estaVazia(), "Fila deve iniciar vazia.");
        verificar(fila.desenfileirar() == null, "Remover de fila vazia deve retornar null.");

        Cliente a = new Cliente("Ana", 1, 3);
        Cliente b = new Cliente("Bruno", 2, 3);
        fila.enfileirar(a);
        fila.enfileirar(b);
        verificar(fila.tamanho() == 2, "Tamanho da fila deve ser 2.");
        verificar(fila.primeiro().equals(a), "Primeiro deve ser Ana.");
        verificar(fila.desenfileirar().equals(a), "FIFO: Ana deve sair primeiro.");
        verificar(fila.desenfileirar().equals(b), "FIFO: Bruno deve sair depois.");
        verificar(fila.estaVazia(), "Fila deve terminar vazia.");
        System.out.println("OK - fila encadeada e FIFO");
    }

    private static void testarTabelaHash() {
        TabelaHashClientes tabela = new TabelaHashClientes(3);
        Cliente a = new Cliente("Ana", 1, 1);
        Cliente b = new Cliente("Bia", 4, 2); // 1 e 4 colidem em capacidade 3
        verificar(tabela.inserir(a), "Inserção de Ana.");
        verificar(tabela.inserir(b), "Inserção de Bia com colisão.");
        verificar(!tabela.inserir(new Cliente("Outro", 1, 3)), "Não deve aceitar chave duplicada.");
        verificar(tabela.buscar(4).equals(b), "Busca deve localizar Bia após colisão.");
        verificar(tabela.remover(1).equals(a), "Remoção deve retornar Ana.");
        verificar(tabela.buscar(4).equals(b), "Remover Ana não pode remover Bia.");
        verificar(tabela.tamanho() == 1, "Tabela deve conter um cliente.");
        System.out.println("OK - tabela hash, colisão, busca e remoção");
    }

    private static void testarIntegracaoEOrdemDeAtendimento() {
        FilaPrioridade sistema = new FilaPrioridade(5);
        Cliente normal = new Cliente("João", 10, 3);
        Cliente alta1 = new Cliente("Maria", 11, 1);
        Cliente media = new Cliente("Pedro", 12, 2);
        Cliente alta2 = new Cliente("Ana", 13, 1);

        verificar(sistema.cadastrarCliente(normal), "Cadastro João.");
        verificar(sistema.cadastrarCliente(alta1), "Cadastro Maria.");
        verificar(sistema.cadastrarCliente(media), "Cadastro Pedro.");
        verificar(sistema.cadastrarCliente(alta2), "Cadastro Ana.");
        verificar(!sistema.cadastrarCliente(new Cliente("Duplicado", 11, 2)), "Senha duplicada.");

        verificar(sistema.buscarCliente(12).equals(media), "Consulta pela senha.");
        verificar(sistema.atenderProximo().equals(alta1), "Alta deve ser atendida antes.");
        verificar(sistema.buscarCliente(11) == null, "Atendido deve sair da tabela hash.");
        verificar(sistema.atenderProximo().equals(alta2), "FIFO dentro da prioridade alta.");
        verificar(sistema.atenderProximo().equals(media), "Média após alta.");
        verificar(sistema.atenderProximo().equals(normal), "Normal por último.");
        verificar(sistema.atenderProximo() == null, "Sistema vazio deve retornar null.");
        verificar(sistema.totalAguardando() == 0, "Tabela hash deve ficar vazia.");
        System.out.println("OK - integração, prioridade, FIFO e sincronização");
    }

    private static void testarValidacoes() {
        boolean rejeitou = false;
        try { new Cliente(" ", 1, 1); }
        catch (IllegalArgumentException erro) { rejeitou = true; }
        verificar(rejeitou, "Nome vazio deve ser rejeitado.");

        rejeitou = false;
        try { new Cliente("Carlos", 0, 1); }
        catch (IllegalArgumentException erro) { rejeitou = true; }
        verificar(rejeitou, "Senha não positiva deve ser rejeitada.");

        rejeitou = false;
        try { new Cliente("Carlos", 1, 9); }
        catch (IllegalArgumentException erro) { rejeitou = true; }
        verificar(rejeitou, "Prioridade inválida deve ser rejeitada.");
        System.out.println("OK - validação dos dados");
    }

    private static void verificar(boolean condicao, String mensagem) {
        if (!condicao) throw new AssertionError("FALHOU: " + mensagem);
    }
}
