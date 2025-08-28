import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[] tamanhos = {10, 100, 1_000, 10_000};

        for (int n : tamanhos) {
            System.out.println("--- Testando com " + n + " entradas ---");

            // 1. Geração de dados de teste
            List<Integer> chaves = new ArrayList<>();
            Random random = new Random();
            for (int i = 0; i < n; i++) {
                chaves.add(random.nextInt(100_000));
            }

            Arvore<Integer, String> arvore = new Arvore<>();

            // 2. Medindo o tempo de INSERÇÃO
            long tempoInicioInsercao = System.nanoTime();
            for (Integer chave : chaves) {
                arvore.insert(chave, "Valor " + chave);
            }
            long tempoFimInsercao = System.nanoTime();
            System.out.println("Tempo de Inserção: " + (tempoFimInsercao - tempoInicioInsercao) + " ns");

            // 3. Medindo o tempo de CONSULTA
            long tempoInicioConsulta = System.nanoTime();
            for (Integer chave : chaves) {
                arvore.lookup(chave);
            }
            long tempoFimConsulta = System.nanoTime();
            System.out.println("Tempo de Consulta: " + (tempoFimConsulta - tempoInicioConsulta) + " ns");

            // 4. Medindo o tempo de REMOÇÃO
            long tempoInicioRemocao = System.nanoTime();
            for (Integer chave : chaves) {
                arvore.remove(chave);
            }
            long tempoFimRemocao = System.nanoTime();
            System.out.println("Tempo de Remoção: " + (tempoFimRemocao - tempoInicioRemocao) + " ns");

            System.out.println("--- Fim do teste ---");
            System.out.println();
        }
    }
}