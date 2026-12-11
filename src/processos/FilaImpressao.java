package processos;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class FilaImpressao {

	private static Queue<Documento> urgente = new LinkedList<>();
	private static Queue<Documento> normal = new LinkedList<>();
	private static Queue<Documento> baixo = new LinkedList<>();
	private static int proximoId = 1;

	public static void executar() {
		Scanner scan = new Scanner(System.in);

		int opc;
		do {
			System.out.println("\n1 - Enviar documento");
			System.out.println("2 - Processar fila");
			System.out.println("3 - Mostrar fila");
			System.out.println("0 - Voltar");
			System.out.print("Escolha: ");
			opc = scan.nextInt();
			switch (opc) {
			case 1:
				System.out.print("Nome do arquivo: ");
				String nome = scan.nextLine().trim();
				scan.nextLine();
				System.out.print("Tamanho (páginas): ");
				int tam = scan.nextInt();
				System.out.print("Prioridade (1 - Baixa / 2 - Média / 3 - Alta): ");
				int pri = scan.nextInt();
				Documento d = new Documento(proximoId++, tam, pri, nome);
				enviar(d);
				System.out.println("Documento enfileirado: " + d);
				Logs.log("Enviado para impressão: " + d);
				break;
			case 2:
				processarTudo();
				break;
			case 3:
				mostrarFilas();
				break;
			case 0:
				break;
			default:
				System.out.println("Opção inválida.");
			}
		} while (opc != 0);
	}

	private static void enviar(Documento d) {
		switch (d.getPrioridade()) {
		case 3:
			urgente.add(d);
			break;
		case 2:
			normal.add(d);
			break;
		case 1:
			baixo.add(d);
			break;
		default:
			System.out.println("Opção invalida!");
			break;
		}
	}

	private static void processarTudo() {
		System.out.println("\nOrdem de impressão:");
		int totalTempo = 0;
		int countUrg = 0, countNorm = 0, countBaix = 0;
		while (!urgente.isEmpty() || !normal.isEmpty() || !baixo.isEmpty()) {
			Documento d = null;
			if (!urgente.isEmpty())
				d = urgente.poll();
			else if (!normal.isEmpty())
				d = normal.poll();
			else
				d = baixo.poll();

			if (d != null) {
				System.out.println("Imprimindo: " + d);
				totalTempo += d.getTamanho();
				switch (d.getPrioridade()) {
				case 2:
					countUrg++;
					break;
				case 1:
					countNorm++;
					break;
				default:
					countBaix++;
					break;
				}
				Logs.log("Impresso: " + d);
			}
		}
		System.out.println("Tempo total de impressão (paginas): " + totalTempo);
		System.out.printf("Documentos: Urgentes=%d Normal=%d Baixo=%d%n", countUrg, countNorm, countBaix);
	}

	private static void mostrarFilas() {
		System.out.println("Urgente: " + urgente);
		System.out.println("Normal : " + normal);
		System.out.println("Baixo  : " + baixo);
	}

	private static int readInt() {
		Scanner scan = new Scanner(System.in);

		while (!scan.hasNextInt()) {
			System.out.print("Digite um número válido: ");
			scan.next();
		}
		int v = scan.nextInt();
		scan.nextLine();
		return v;
	}
}
