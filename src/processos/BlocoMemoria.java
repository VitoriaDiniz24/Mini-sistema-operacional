package processos;

public class BlocoMemoria {
    int inicio;
    int tamanho;
    boolean livre;
    int id;
    BlocoMemoria prox;

    public BlocoMemoria(int inicio, int tamanho, boolean livre, int id) {
        this.inicio = inicio;
        this.tamanho = tamanho;
        this.livre = livre;
        this.id = id;
        this.prox = null;
    }
}