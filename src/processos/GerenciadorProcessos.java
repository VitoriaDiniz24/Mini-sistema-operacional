package processos;

public class GerenciadorProcessos {
	private int id, prioridade;
	private float tempoExec;
	private String nome;

public GerenciadorProcessos (int id, int prioridade, float tempoExec, String nome) {
	this.id = id;
	this.setPrioridade(prioridade);
	this.setTempoExec(tempoExec);
	this.setNome(nome);
}

public int getId() {
	return id;
}
public int getPrioridade() {
	return prioridade;
}
public float getTempoExec() {
	return tempoExec;
}
public String getNome() {
	return nome;
}

public void setPrioridade(int prioridade) {
	this.prioridade = prioridade;
}
public void setTempoExec(float tempoExec) {
	this.tempoExec = tempoExec;
}
public void setNome(String nome) {
	if (nome.length() == 0) {
		System.out.println("Nome invalido!");
	} else {
		this.nome = nome;
	}
}
}
