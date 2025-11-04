package Knapsack01;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════════════╗");
        System.out.println("║          PROBLEMA DE LA MOCHILA 0/1 (Programación Dinámica)       ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════╝");
        
        // Crear items según el ejercicio
        Item[] items = {
            new Item("A", 2, 1),
            new Item("B", 5, 3),
            new Item("C", 10, 4),
            new Item("D", 14, 5),
            new Item("E", 15, 7)
        };
        
        int capacity = 8;
        
        KnapsackVisualizer visualizer = new KnapsackVisualizer();
        
        System.out.println("\nCapacidad de la mochila: " + capacity + " kg");
        visualizer.displayItems(items);
        
        // ============ MEMOIZACIÓN ============
        KnapsackMemoization memoSolver = new KnapsackMemoization();
        long startMemo = System.nanoTime();
        int resultMemo = memoSolver.solve(items, capacity);
        long endMemo = System.nanoTime();
        
        List<String> selectedMemo = memoSolver.getSelectedItems(items, capacity);
        int totalWeightMemo = calculateTotalWeight(items, selectedMemo);
        
        visualizer.displayDPTable("TABLA DE MEMOIZACIÓN", 
            memoSolver.getMemoTable(), items, capacity);
        
        visualizer.displayResult(selectedMemo, resultMemo, totalWeightMemo, capacity);
        System.out.println("Tiempo de ejecución: " + (endMemo - startMemo) / 1000.0 + " μs");
        
        // ============ TABULACIÓN ============
        KnapsackTabulation tabSolver = new KnapsackTabulation();
        long startTab = System.nanoTime();
        int resultTab = tabSolver.solve(items, capacity);
        long endTab = System.nanoTime();
        
        List<String> selectedTab = tabSolver.getSelectedItems(items, capacity);
        int totalWeightTab = calculateTotalWeight(items, selectedTab);
        
        visualizer.displayDPTable("\nTABLA DE TABULACIÓN (FINAL)", 
            tabSolver.getDPTable(), items, capacity);
        
        visualizer.displayResult(selectedTab, resultTab, totalWeightTab, capacity);
        System.out.println("Tiempo de ejecución: " + (endTab - startTab) / 1000.0 + " μs");
        
        // Verificar que ambos dan el mismo resultado
        System.out.println("\n" + "=".repeat(70));
        if (resultMemo == resultTab) {
            System.out.println("✓ Ambos enfoques dan el MISMO resultado óptimo: " + resultMemo);
            System.out.println("✓ Solución verificada: Productos " + selectedTab + " con valor total " + resultTab);
        } else {
            System.out.println("✗ ERROR: Resultados diferentes");
        }
        
        // Comparación de enfoques
        visualizer.displayComparison();
        
        // Análisis de la solución
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ANÁLISIS DE LA SOLUCIÓN");
        System.out.println("=".repeat(70));
        System.out.println("\nProductos NO seleccionados:");
        for (Item item : items) {
            if (!selectedTab.contains(item.getName())) {
                System.out.printf("  %s: valor=%d, peso=%d (no cabe o no es óptimo)\n",
                    item.getName(), item.getValue(), item.getWeight());
            }
        }
        
        System.out.println("\nProductos SELECCIONADOS:");
        for (String name : selectedTab) {
            for (Item item : items) {
                if (item.getName().equals(name)) {
                    System.out.printf("  %s: valor=%d, peso=%d (ratio: %.2f)\n",
                        item.getName(), item.getValue(), item.getWeight(),
                        (double)item.getValue() / item.getWeight());
                }
            }
        }
        
        System.out.println("\n✓ Esta es la combinación que maximiza el valor sin exceder el peso.");
    }
    
    private static int calculateTotalWeight(Item[] items, List<String> selectedNames) {
        int totalWeight = 0;
        for (String name : selectedNames) {
            for (Item item : items) {
                if (item.getName().equals(name)) {
                    totalWeight += item.getWeight();
                    break;
                }
            }
        }
        return totalWeight;
    }
}
