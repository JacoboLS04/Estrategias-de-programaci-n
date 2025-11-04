package Knapsack01;

import java.util.*;

public class KnapsackTabulation {
    private int[][] dp;
    
    public int solve(Item[] items, int capacity) {
        int n = items.length;
        dp = new int[n + 1][capacity + 1];
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ENFOQUE 2: TABULACIÓN (Bottom-Up)");
        System.out.println("=".repeat(70));
        System.out.println("Estrategia: Iterativo, llenar tabla desde casos base");
        System.out.println("Complejidad: O(n * W) tiempo, O(n * W) espacio\n");
        
        // Inicializar casos base (primera fila y columna son 0)
        for (int i = 0; i <= n; i++) {
            dp[i][0] = 0;
        }
        for (int w = 0; w <= capacity; w++) {
            dp[0][w] = 0;
        }
        
        System.out.println("Construyendo tabla DP...\n");
        
        // Llenar la tabla de forma iterativa
        for (int i = 1; i <= n; i++) {
            Item currentItem = items[i - 1];
            
            for (int w = 1; w <= capacity; w++) {
                if (currentItem.getWeight() > w) {
                    // No cabe, tomar valor anterior
                    dp[i][w] = dp[i - 1][w];
                } else {
                    // Máximo entre incluir o no incluir
                    int includeItem = currentItem.getValue() + dp[i - 1][w - currentItem.getWeight()];
                    int excludeItem = dp[i - 1][w];
                    dp[i][w] = Math.max(includeItem, excludeItem);
                }
            }
            
            // Mostrar progreso
            System.out.printf("Fila %d (%s): ", i, currentItem.getName());
            for (int w = 0; w <= capacity; w++) {
                System.out.printf("%2d ", dp[i][w]);
            }
            System.out.println();
        }
        
        return dp[n][capacity];
    }
    
    public List<String> getSelectedItems(Item[] items, int capacity) {
        List<String> selected = new ArrayList<>();
        int n = items.length;
        int w = capacity;
        
        while (n > 0 && w > 0) {
            // Si el valor es diferente de la fila anterior, este item fue incluido
            if (dp[n][w] != dp[n - 1][w]) {
                selected.add(items[n - 1].getName());
                w -= items[n - 1].getWeight();
            }
            n--;
        }
        
        Collections.reverse(selected);
        return selected;
    }
    
    public int[][] getDPTable() {
        return dp;
    }
}
