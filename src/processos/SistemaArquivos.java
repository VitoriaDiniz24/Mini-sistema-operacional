package processos;

import java.util.Scanner;

public class SistemaArquivos {

    public static void executar() {
        Scanner scan = new Scanner(System.in);
        NoArvore raiz = new NoArvore("Resposta", true, null);
        NoArvore atual = raiz;
        
        System.out.println("Digite um dos comandos abaixo:\n");
        System.out.println("mkdir <nome> - cria uma nova pasta");
        System.out.println("touch <nome> - cria um novo arquivo");
        System.out.println("ls - lista o conteúdo do diretório atual");
        System.out.println("cd <pasta>    - entra em uma pasta");
        System.out.println("cd - volta para o diretório anterior");
        System.out.println("rm <nome> - remove arquivo ou pasta");
        System.out.println("tree - exibe toda a estrutura de diretórios");
        System.out.println("exit - retorna ao menu principal\n");
        
        String comando;
        
        do {
            System.out.print(atual.getNome() + " > ");
            comando = scan.nextLine().trim();
            String[] partes = comando.split(" ");

            switch (partes[0]) {
                case "mkdir":
                    if (partes.length < 2) System.out.println("Uso: mkdir <nome>");
                    else atual.adicionarFilho(new NoArvore(partes[1], true, atual));
                    break;

                case "touch":
                    if (partes.length < 2) System.out.println("Uso: touch <nome>");
                    else atual.adicionarFilho(new NoArvore(partes[1], false, atual));
                    break;

                case "ls":
                    if (!atual.isDiretorio()) System.out.println("Não é um diretório!");
                    else for (NoArvore f : atual.getFilhos()) 
                        System.out.println((f.isDiretorio() ? "[DIR] " : "[ARQ] ") + f.getNome());
                    break;

                case "cd":
                    if (partes.length < 2) System.out.println("Uso: cd <pasta>");
                    else if (partes[1].equals("..") && atual.getPai() != null) {
                        atual = atual.getPai();
                    } else {
                    	NoArvore novo = atual.encontrarFilho(partes[1]);
                        if (novo != null && novo.isDiretorio()) atual = novo;
                        else System.out.println("Diretório não encontrado!");
                    }
                    break;

                case "rm":
                    if (partes.length < 2) System.out.println("Uso: rm <nome>");
                    else atual.removerFilho(partes[1]);
                    break;

                case "tree":
                    exibirArvore(raiz, 0);
                    break;

                case "exit":
                    System.out.println("Saindo do sistema de arquivos...");
                    break;

                default:
                    if (!comando.isEmpty())
                        System.out.println("Comando inválido!");
            }

        } while (!comando.equals("exit"));
    }

    private static void exibirArvore(NoArvore no, int nivel) {
        for (int i = 0; i < nivel; i++) System.out.print("  ");
        System.out.println((no.isDiretorio() ? "[DIR] " : "[ARQ] ") + no.getNome());
        if (no.isDiretorio()) {
            for (NoArvore filho : no.getFilhos()) {
                exibirArvore(filho, nivel + 1);
            }
        }
    }
}
