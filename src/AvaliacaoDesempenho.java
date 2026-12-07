/**
 * Experimento didático de busca. Os tempos variam conforme máquina e JVM.
 * O checksum utiliza os resultados para evitar que as buscas sejam descartadas.
 */
public class AvaliacaoDesempenho {
    private static volatile long checksum;

    public static void main(String[] args) {
        int[] quantidades = {1000, 5000, 10000, 25000, 50000};
        final int repeticoes = 20000;
        System.out.println("Quantidade;Busca hash (ns);Busca linear (ns)");

        for (int quantidade : quantidades) {
            TabelaHashClientes tabela = new TabelaHashClientes(quantidade * 2 + 1);
            Cliente[] clientes = new Cliente[quantidade];

            for (int i = 0; i < quantidade; i++) {
                clientes[i] = new Cliente("Cliente " + i, i + 1, (i % 3) + 1);
                tabela.inserir(clientes[i]);
            }

            int alvo = quantidade;
            for (int aquecimento = 0; aquecimento < 5000; aquecimento++) {
                Cliente encontrado = tabela.buscar(alvo);
                if (encontrado != null) checksum += encontrado.getSenha();
                encontrado = buscaLinear(clientes, alvo);
                if (encontrado != null) checksum += encontrado.getSenha();
            }

            long inicioHash = System.nanoTime();
            for (int repeticao = 0; repeticao < repeticoes; repeticao++) {
                Cliente encontrado = tabela.buscar(alvo);
                if (encontrado != null) checksum += encontrado.getSenha();
            }
            long tempoHash = System.nanoTime() - inicioHash;

            long inicioLinear = System.nanoTime();
            for (int repeticao = 0; repeticao < repeticoes; repeticao++) {
                Cliente encontrado = buscaLinear(clientes, alvo);
                if (encontrado != null) checksum += encontrado.getSenha();
            }
            long tempoLinear = System.nanoTime() - inicioLinear;

            System.out.println(quantidade + ";" + (tempoHash / (double) repeticoes)
                    + ";" + (tempoLinear / (double) repeticoes));
        }
        System.out.println("Checksum: " + checksum);
    }

    private static Cliente buscaLinear(Cliente[] clientes, int senha) {
        for (Cliente cliente : clientes) {
            if (cliente.getSenha() == senha) return cliente;
        }
        return null;
    }
}
