package processos;

import java.util.LinkedList;
import java.util.List;

public class Logs {
    private static final LinkedList<String> logs = new LinkedList<>();

    public static void log(String mensagem) {
        logs.add(mensagem);
    }

    public static void exibirRelatorio() {
        System.out.println("\n--- LOGS DE AÇÕES ---");
        if (logs.isEmpty()) {
            System.out.println("Nenhum log registrado");
            return;
        }
        int i = 1;
        for (String s : logs) {
            System.out.println(i++ + " - " + s);
        }
    }
}
