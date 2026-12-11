package processos;

public class Processo {
	private final int id;
	private String nome;
	private int prioridade;
	private int tempoExec;

	public Processo(int id, String nome, int prioridade, int tempoExec) {
		this.id = id;
		this.nome = nome;
		this.prioridade = prioridade;
		this.tempoExec = tempoExec;
	}

	public int getId() {
		return id;
	}
	public String getNome() {
		return nome;
	}
	public int getPrioridade() {
		return prioridade;
	}
	public int getTempoExec() {
		return tempoExec;
	}
	public void setTempoExec(int t) {
		this.tempoExec = t;
	}
	
    public String toString() {
        return String.format("PID:%d nome:%s pri:%d tempo:%d", id, nome, prioridade, tempoExec);
    }
}
