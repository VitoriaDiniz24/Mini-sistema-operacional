package processos;

public class Documento {
	private final int id;
	private final int tamanho;
	private final int prioridade;

	private final String nomeArquivo;

	public Documento(int id, int tamanho, int prioridade, String nomeArquivo) {
		this.id = id;
		this.tamanho = tamanho;
		this.prioridade = prioridade;
		this.nomeArquivo = nomeArquivo;
	}

	public int getId() {
		return id;
	}
	public int getTamanho() {
		return tamanho;
	}
	public int getPrioridade() {
		return prioridade;
	}
	public String getNomeArquivo() {
		return nomeArquivo;
	}

	public String toString() {
		return String.format("Doc{id:%d nome:%s tam:%d pri:%d}", id, nomeArquivo, tamanho, prioridade);
	}
}
