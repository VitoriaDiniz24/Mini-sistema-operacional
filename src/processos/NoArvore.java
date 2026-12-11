package processos;

import java.util.ArrayList;
import java.util.List;

public class NoArvore {
	
    private String nome;
    private boolean Diretorio;
    private NoArvore pai;
    private List<NoArvore> filhos;

    public NoArvore(String nome, boolean Diretorio, NoArvore pai) {
        this.nome = nome;
        this.Diretorio = Diretorio;
        this.pai = pai;
        if (Diretorio) {
            filhos = new ArrayList<>();
        }
    }

    public String getNome() {
        return nome;
    }

    public boolean isDiretorio() {
        return Diretorio;
    }

    public NoArvore getPai() {
        return pai;
    }

    public List<NoArvore> getFilhos() {
        return filhos;
    }

    public void adicionarFilho(NoArvore filho) {
        if (Diretorio) {
            filhos.add(filho);
        } else {
            System.out.println("Não é possível adicionar conteúdo a um arquivo!");
        }
    }

    public void removerFilho(String nome) {
        if (Diretorio) {
            filhos.removeIf(f -> f.getNome().equals(nome));
        }
    }

    public NoArvore encontrarFilho(String nome) {
        if (Diretorio) {
            for (NoArvore f : filhos) {
                if (f.getNome().equals(nome)) return f;
            }
        }
        return null;
    }
}
