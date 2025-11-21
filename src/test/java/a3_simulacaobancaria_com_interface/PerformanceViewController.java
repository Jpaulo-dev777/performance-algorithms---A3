package a3_simulacaobancaria_com_interface;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

import java.util.Random;

public class PerformanceViewController {

    @FXML
    private TextArea resultArea;

    private static final int DATA_SIZE = 50000;

    // Método para gerar dados (pode ser movido para uma classe Utility)
    private int[] generateRandomData() {
        int[] data = new int[DATA_SIZE];
        Random random = new Random();
        for (int i = 0; i < DATA_SIZE; i++) {
            data[i] = random.nextInt(1000000);
        }
        return data;
    }

    // --- Métodos de Ação dos Botões ---

    @FXML
    public void runBubbleSort() {
        runSortTest("Bubble Sort", this::executeBubbleSort);
    }

    @FXML
    public void runSelectionSort() {
        runSortTest("Selection Sort", this::executeSelectionSort);
    }

    @FXML
    public void runQuickSort() {
        runSortTest("Quick Sort", this::executeQuickSort);
    }

    // --- Lógica de Execução em Segundo Plano (Performance) ---

    private void runSortTest(String name, Runnable sortAction) {
        resultArea.appendText("\nIniciando teste: " + name + "...");

        // 1. Cria a tarefa para rodar em Thread separada
        PerformanceTask task = new PerformanceTask(name, sortAction);

        // 2. Define o que fazer quando a tarefa terminar
        task.setOnSucceeded(e -> {
            // Atualiza a interface (GUI Thread) com o resultado
            double time = task.getValue();
            resultArea.appendText(String.format("\n%s COMPLETO: %.3f ms", name.toUpperCase(), time));
        });

        // 3. Inicia a Thread
        new Thread(task).start();
    }

    // --- Métodos Wrapper para SortAlgorithms ---

    private void executeBubbleSort() {
        int[] data = generateRandomData();
        SortAlgorithms.bubbleSort(data);
    }

    private void executeSelectionSort() {
        int[] data = generateRandomData();
        SortAlgorithms.selectionSort(data);
    }

    private void executeQuickSort() {
        int[] data = generateRandomData();
        SortAlgorithms.quickSort(data, 0, DATA_SIZE - 1);
    }
}