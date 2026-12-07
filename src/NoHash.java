class NoHash {
    int chave;
    Cliente cliente;
    NoHash proximo;

    NoHash(int chave, Cliente cliente, NoHash proximo) {
        this.chave = chave;
        this.cliente = cliente;
        this.proximo = proximo;
    }
}
