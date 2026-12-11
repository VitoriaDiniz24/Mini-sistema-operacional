package processos;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		int opc;
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Sistema Operacional Inicializado!");
		
		do {
		System.out.println("-----MENU-----");
		System.out.println("1 - Gerenciar Processos");
		System.out.println("2 - Gerenciar Impressão");
		System.out.println("3 - Sistema de Arquivos");
		System.out.println("4 - Gerenciar Memória");
		System.out.println("5 - Exibir Relatórios");
		System.out.println("0 - Sair");
		System.out.println("Digite a opção que deseja:");
		opc = scan.nextInt();

		switch(opc) {

		case 1:
			System.out.println("\n-----GERENCIADR DE PROCESSOS-----\n");
			FilaPrioridade.executar();
			break;
			
		case 2:
			System.out.println("\n-----GERENCIADR DE PROCESSOS-----\n");
			FilaImpressao.executar();
			break;
		
		case 3:
			System.out.println("\n-----SISTEMA DE ARQUIVOS-----");
		    SistemaArquivos.executar();
			break;
		
		case 4:
			System.out.println("\n-----GERENCIAR MEMÓRIA-----");
		    GerenciadorMemoria.executar();
			break;
		
		case 5: 
			System.out.println("\n-----EXIBIR RELATÓIOS-----");
            Logs.exibirRelatorio();
			break;

		case 0:
			break;
		
		default:
			System.out.println("Opção invalida, tente novamente!\n");
			break;
		}
		}
		while(opc != 0); {
			System.out.println("Sistema Finalizado, Até a Próxima!");
		}
		scan.close();
	}

}
