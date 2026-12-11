package processos;

import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.Scanner;

public class FilaPrioridade {
	private static PriorityQueue<Processo> fila;
	private static int proximoId = 1;

	public static void executar() {
		Scanner scan = new Scanner(System.in);
		fila = new PriorityQueue<>(
				Comparator.comparingInt(Processo::getPrioridade).reversed().thenComparingInt(Processo::getId));
		int opc;
		do {
			System.out.println("\n1 - Inserir processo");
			System.out.println("2 - Executar próximo");
			System.out.println("3 - Listar fila");
			System.out.println("0 - Voltar");
			System.out.print("Escolha: ");
			opc = scan.nextInt();
			switch (opc) {
			case 1:
				System.out.print("Nome do processo: ");
				String nome = scan.nextLine().trim();
				scan.nextLine();
				System.out.print("Prioridade (1 - Baixa / 2 - Média / 3 - Alta): ");
				int pri = readInt(scan);
				System.out.print("Tempo de execução (unidades): ");
				int tempo = readInt(scan);
				Processo p = new Processo(proximoId++, nome, pri, tempo);
				fila.add(p);
				System.out.println("Processo adicionado: " + p);
				Logs.log("Adicionado processo " + p);
				break;
			case 2:
				executarProximo();
				break;
			case 3:
				listarFila();
				break;
			case 0:
				break;
			default:
				System.out.println("Opção inválida.");
			}
		} while (opc != 0);
	}

	private static void executarProximo() {
		if (fila.isEmpty()) {
			System.out.println("Fila vazia.");
			return;
		}
		Processo p = fila.poll();
		System.out.println("Executando processo: " + p);
		try {
			Thread.sleep(100);
		} catch (InterruptedException e) {

		}
		System.out.println("Processo " + p.getId() + " finalizado.");
		Logs.log("Executado processo " + p);
	}

	private static void listarFila() {
		if (fila.isEmpty()) {
			System.out.println("Fila vazia.");
			return;
		}
		System.out.println("Fila (ordem prevista de execução):");
		fila.stream()
				.sorted(Comparator.comparingInt(Processo::getPrioridade).reversed().thenComparingInt(Processo::getId))
				.forEach(System.out::println);
	}

	private static int readInt(Scanner scan) {
		while (!scan.hasNextInt()) {
			System.out.print("Digite um número válido: ");
			scan.next();
		}
		int v = scan.nextInt();
		scan.nextLine();
		return v;
	}
}
