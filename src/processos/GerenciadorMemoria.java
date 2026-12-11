package processos;

import java.util.Scanner;

public class GerenciadorMemoria {

    private static BlocoMemoria inicio;
    private static int memoriaTotal = 64;
    private static int proximoId = 1;

    public static void executar() {
        inicializarMemoria();
        Scanner scan = new Scanner(System.in);
        int opc;

        do {
            System.out.println("1 - Alocar memória (malloc)");
            System.out.println("2 - Liberar memória (free)");
            System.out.println("3 - Exibir estado (show)");
            System.out.println("0 - Voltar ao menu principal");
            System.out.print("Escolha uma opção: ");
            opc = scan.nextInt();

            switch (opc) {
                case 1:
                    System.out.print("Informe o tamanho a alocar: ");
                    int tam = scan.nextInt();
                    malloc(tam);
                    break;
                case 2:
                    System.out.print("Informe o ID do processo a liberar: ");
                    int id = scan.nextInt();
                    free(id);
                    break;
                case 3:
                    show();
                    break;
                case 0:
                    System.out.println("Retornando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opc != 0);
    }

    private static void inicializarMemoria() {
        inicio = new BlocoMemoria(0, memoriaTotal, true, -1);
    }

    private static void malloc(int tamanho) {
        BlocoMemoria atual = inicio;
        while (atual != null) {
            if (atual.livre && atual.tamanho >= tamanho) {
                if (atual.tamanho > tamanho) {
                    BlocoMemoria novo = new BlocoMemoria(atual.inicio + tamanho, atual.tamanho - tamanho, true, -1);
                    novo.prox = atual.prox;
                    atual.prox = novo;
                    atual.tamanho = tamanho;
                }
                atual.livre = false;
                atual.id = proximoId++;
                System.out.println("Memória alocada! Processo ID: " + atual.id);
                return;
            }
            atual = atual.prox;
        }
        System.out.println("Falha: memória insuficiente!");
    }

    // ---------------- Função free ----------------
    private static void free(int id) {
        BlocoMemoria atual = inicio;
        boolean encontrado = false;

        while (atual != null) {
            if (!atual.livre && atual.id == id) {
                atual.livre = true;
                atual.id = -1;
                encontrado = true;
                System.out.println("Processo " + id + " liberado!");
                unirLivres();
                break;
            }
            atual = atual.prox;
        }

        if (!encontrado)
            System.out.println("Nenhum processo encontrado com ID " + id);
    }

    private static void show() {
        BlocoMemoria atual = inicio;
        int usados = 0, livres = 0, fragmentos = 0;

        System.out.println("\nEstado atual da memória:");
        while (atual != null) {
            if (atual.livre) {
                System.out.print("[ ]");
                livres += atual.tamanho;
                fragmentos++;
            } else {
                System.out.print("[#".repeat(Math.max(0, atual.tamanho)) + "]");
                usados += atual.tamanho;
            }
            atual = atual.prox;
        }

        System.out.println("\nMemória total: " + memoriaTotal + " unidades");
        System.out.println("Usado: " + usados + " | Livre: " + livres + " | Fragmentos livres: " + fragmentos);
    }

    private static void unirLivres() {
        BlocoMemoria atual = inicio;
        while (atual != null && atual.prox != null) {
            if (atual.livre && atual.prox.livre) {
                atual.tamanho += atual.prox.tamanho;
                atual.prox = atual.prox.prox;
            } else {
                atual = atual.prox;
            }
        }
    }
}
