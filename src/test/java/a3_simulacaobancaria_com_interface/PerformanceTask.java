package a3_simulacaobancaria_com_interface;

import javafx.concurrent.Task;

// Esta classe executa o algoritmo de ordenação em uma thread de fundo.
public class PerformanceTask extends Task<Double> {

    private final String algorithmName;
    private final Runnable sortAction;

    public PerformanceTask(String algorithmName, Runnable sortAction) {
        this.algorithmName = algorithmName;
        this.sortAction = sortAction;
    }

    @Override
    protected Double call() throws Exception {
        // O código aqui roda fora da Thread da interface (GUI)
        long startTime = System.nanoTime();

        // Executa o algoritmo pesado (Bubble Sort, Selection Sort, etc.)
        sortAction.run();

        long endTime = System.nanoTime();
        double elapsedTime = (endTime - startTime) / 1_000_000.0;

        return elapsedTime; // Retorna o tempo decorrido em milissegundos
    }
}