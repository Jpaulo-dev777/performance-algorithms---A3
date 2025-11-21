package a3_simulacaobancaria_com_interface;

import java.util.Arrays;
import java.util.Random;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PerformanceTester {

    private static final int DATA_SIZE = 5000;

    // --- GERA DADOS ALEATÓRIOS ---
    public static int[] generateRandomData() {
        int[] data = new int[DATA_SIZE];
        Random random = new Random();
        for (int i = 0; i < DATA_SIZE; i++) {
            data[i] = random.nextInt(10000);
        }
        return data;
    }

    // --- CARREGA DADOS DO CSV (COM LIMITADOR) ---
    // Agora aceita um argumento 'limit'. Se for 0, lê tudo.
    public static int[] loadDataFromCSV(String filePath, int limit) {
        List<Integer> dataList = new ArrayList<>();
        int count = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            // br.readLine(); // Descomente se precisar pular cabeçalho

            while ((line = br.readLine()) != null) {
                // VERIFICA O LIMITE
                if (limit > 0 && count >= limit) {
                    break; // Para de ler se atingiu o limite
                }

                try {
                    String[] parts = line.split(",");
                    String valorLimpo = parts[0].trim();
                    int value = Integer.parseInt(valorLimpo);
                    dataList.add(value);
                    count++;
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                    // Ignora erros
                }
            }
        } catch (IOException e) {
            System.err.println("Erro Crítico: " + e.getMessage());
            return new int[0];
        }
        return dataList.stream().mapToInt(i -> i).toArray();
    }

    // ========================================================================
    // 🚀 MÉTODO MAIN
    // ========================================================================
    public static void main(String[] args) {
        int[] originalArray;
        int n;

        System.out.println("\n==================================================");
        System.out.println("       SISTEMA DE ANÁLISE DE ALGORITMOS");
        System.out.println("==================================================");

        if (args.length > 0) {
            String csvFilePath = args[0];
            int limit = 9000; // 0 significa "Ler Tudo"

            // VERIFICA SE O USUÁRIO PASSOU UM SEGUNDO NÚMERO
            if (args.length > 1) {
                try {
                    limit = Integer.parseInt(args[1]);
                    System.out.println("⚠️  LIMITADOR ATIVADO: Lendo apenas as primeiras " + limit + " linhas.");
                } catch (NumberFormatException e) {
                    System.out.println("Aviso: O segundo argumento não é um número válido. Lendo tudo.");
                }
            }

            System.out.println("📂 Fonte de Dados: ARQUIVO CSV");
            System.out.println("📄 Arquivo: " + csvFilePath);

            // Chama a função passando o limite
            originalArray = loadDataFromCSV(csvFilePath, limit);

            if (originalArray.length == 0) {
                System.out.println("❌ Erro: Arquivo vazio ou não encontrado.");
                return;
            }
        } else {
            System.out.println("🎲 Fonte de Dados: GERAÇÃO ALEATÓRIA (RAM)");
            originalArray = generateRandomData();
        }

        n = originalArray.length;
        System.out.println("📊 Quantidade de Registros processados: " + n);
        System.out.println("--------------------------------------------------");
        System.out.println("Executando testes... Por favor, aguarde.");

        // --- Execução dos Testes ---

        // Bubble Sort
        int[] arrBubble = Arrays.copyOf(originalArray, n);
        long start = System.nanoTime();
        SortAlgorithms.bubbleSort(arrBubble);
        long timeBubble = System.nanoTime() - start;

        // Selection Sort
        int[] arrSelection = Arrays.copyOf(originalArray, n);
        start = System.nanoTime();
        SortAlgorithms.selectionSort(arrSelection);
        long timeSelection = System.nanoTime() - start;

        // Quick Sort
        int[] arrQuick = Arrays.copyOf(originalArray, n);
        start = System.nanoTime();
        SortAlgorithms.quickSort(arrQuick, 0, n - 1);
        long timeQuick = System.nanoTime() - start;

        // Relatório
        printReport(timeBubble, timeSelection, timeQuick);
    }

    private static void printReport(long tBubble, long tSelection, long tQuick) {
        double msBubble = tBubble / 1_000_000.0;
        double msSelection = tSelection / 1_000_000.0;
        double msQuick = tQuick / 1_000_000.0;

        System.out.println("\n============================================================");
        System.out.println("               RELATÓRIO FINAL DE PERFORMANCE");
        System.out.println("============================================================");
        System.out.printf("%-20s | %-15s | %-20s%n", "ALGORITMO", "TEMPO (ms)", "PERFORMANCE RELATIVA");
        System.out.println("---------------------|-----------------|---------------------");

        System.out.printf("%-20s | %12.3f ms | %-20s%n", "Quick Sort", msQuick, "REFERÊNCIA (1x)");

        double razaoSelection = msSelection / msQuick;
        System.out.printf("%-20s | %12.3f ms | %.1fx mais lento%n", "Selection Sort", msSelection, razaoSelection);

        double razaoBubble = msBubble / msQuick;
        System.out.printf("%-20s | %12.3f ms | %.1fx mais lento%n", "Bubble Sort", msBubble, razaoBubble);

        System.out.println("------------------------------------------------------------");
    }
}