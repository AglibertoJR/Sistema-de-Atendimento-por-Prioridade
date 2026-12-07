import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        FilaPrioridade sistema = new FilaPrioridade();

        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro(entrada, "Escolha uma opção: ");

            switch (opcao) {
                case 1 -> cadastrar(entrada, sistema);
                case 2 -> consultar(entrada, sistema);
                case 3 -> atender(sistema);
                case 4 -> sistema.mostrarFilas();
                case 5 -> mostrarResumo(sistema);
                case 0 -> System.out.println("Sistema encerrado.");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        entrada.close();
    }

    private static void exibirMenu() {
        System.out.println("\n========================================");
        System.out.println(" SISTEMA DE ATENDIMENTO POR PRIORIDADE");
        System.out.println("========================================");
        System.out.println("1 - Cadastrar cliente");
        System.out.println("2 - Consultar cliente pela senha");
        System.out.println("3 - Atender próximo cliente");
        System.out.println("4 - Exibir filas");
        System.out.println("5 - Exibir resumo");
        System.out.println("0 - Sair");
    }

    private static void cadastrar(Scanner entrada, FilaPrioridade sistema) {
        System.out.print("Nome do cliente: ");
        String nome = entrada.nextLine();
        int senha = lerInteiro(entrada, "Número da senha: ");
        System.out.println("Prioridade: 1 - Alta | 2 - Média | 3 - Normal");
        int prioridade = lerInteiro(entrada, "Escolha a prioridade: ");

        try {
            Cliente cliente = new Cliente(nome, senha, prioridade);
            if (sistema.cadastrarCliente(cliente)) {
                System.out.println("Cliente cadastrado: " + cliente);
            } else {
                System.out.println("Já existe um cliente aguardando com essa senha.");
            }
        } catch (IllegalArgumentException erro) {
            System.out.println("Não foi possível cadastrar: " + erro.getMessage());
        }
    }

    private static void consultar(Scanner entrada, FilaPrioridade sistema) {
        int senha = lerInteiro(entrada, "Informe a senha para consulta: ");
        Cliente cliente = sistema.buscarCliente(senha);
        System.out.println(cliente == null ? "Cliente não encontrado." : "Cliente localizado: " + cliente);
    }

    private static void atender(FilaPrioridade sistema) {
        Cliente cliente = sistema.atenderProximo();
        if (cliente == null) System.out.println("Não existem clientes aguardando.");
        else System.out.println("Cliente chamado para atendimento: " + cliente);
    }

    private static void mostrarResumo(FilaPrioridade sistema) {
        System.out.println("\nClientes aguardando: " + sistema.totalAguardando());
        System.out.println("Fila alta: " + sistema.tamanhoFilaAlta());
        System.out.println("Fila média: " + sistema.tamanhoFilaMedia());
        System.out.println("Fila normal: " + sistema.tamanhoFilaNormal());
    }

    private static int lerInteiro(Scanner entrada, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String valor = entrada.nextLine();
            try {
                return Integer.parseInt(valor.trim());
            } catch (NumberFormatException erro) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }
}
