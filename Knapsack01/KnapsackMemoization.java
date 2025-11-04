package Knapsack01;

import java.util.*;

public class KnapsackMemoization {
    private int[][] memo;
    private int memoHits = 0;
    private int recursiveCalls = 0;
    
    public int solve(Item[] items, int capacity) {
        int n = items.length;
        memo = new int[n + 1][capacity + 1];
        
        // Inicializar memo con -1 (indica no calculado)
        for (int i = 0; i <= n; i++) {
            Arrays.fill(memo[i], -1);
        }
        
        memoHits = 0;
        recursiveCalls = 0;
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ENFOQUE 1: MEMOIZACIÓN (Top-Down)");
        System.out.println("=".repeat(70));
        System.out.println("Estrategia: Recursión + Cache (guardar resultados ya calculados)");
        System.out.println("Complejidad: O(n * W) tiempo, O(n * W) espacio\n");
        
        int result = knapsackMemo(items, n, capacity);
        
        System.out.println("\nEstadísticas de Memoización:");
        System.out.println("  - Llamadas recursivas totales: " + recursiveCalls);
        System.out.println("  - Hits de caché (reutilizados): " + memoHits);
        System.out.println("  - Cálculos nuevos: " + (recursiveCalls - memoHits));
        System.out.println("  - Eficiencia: " + String.format("%.1f%%", (memoHits * 100.0 / recursiveCalls)));
        
        return result;
    }
    
    private int knapsackMemo(Item[] items, int n, int W) {
        recursiveCalls++;
        
        // Caso base
        if (n == 0 || W == 0) {
            return 0;
        }
        
        // Si ya está calculado, retornar valor guardado
        if (memo[n][W] != -1) {
            memoHits++;
            return memo[n][W];
        }
        
        // Índice del item actual (n-1 porque n va de 1 a n)
        int itemIndex = n - 1;
        
        // Si el peso del item actual es mayor que la capacidad, no se puede incluir
        if (items[itemIndex].getWeight() > W) {
            memo[n][W] = knapsackMemo(items, n - 1, W);
        } else {
            // Máximo entre incluir o no incluir el item actual
            int includeItem = items[itemIndex].getValue() + knapsackMemo(items, n - 1, W - items[itemIndex].getWeight());
            int excludeItem = knapsackMemo(items, n - 1, W);
            memo[n][W] = Math.max(includeItem, excludeItem);
        }
        
        return memo[n][W];
    }
    
    public List<String> getSelectedItems(Item[] items, int capacity) {
        List<String> selected = new ArrayList<>();
        int n = items.length;
        int w = capacity;
        
        while (n > 0 && w > 0) {
            // Si el valor cambió respecto a no incluir este item, entonces fue incluido
            if (memo[n][w] != memo[n - 1][w]) {
                selected.add(items[n - 1].getName());
                w -= items[n - 1].getWeight();
            }
            n--;
        }
        
        Collections.reverse(selected);
        return selected;
    }
    
    public int[][] getMemoTable() {
        return memo;
    }
}
