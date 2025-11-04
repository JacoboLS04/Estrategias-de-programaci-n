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
        
        System.out.println("ENFOQUE 1: MEMOIZACIÓN (Top-Down)");
        
        int result = knapsackMemo(items, n, capacity);
        
        System.out.println("\nEstadísticas de Memoización:");
        System.out.println("  - Llamadas recursivas totales: " + recursiveCalls);
       
        return result;
    }
    
    private int knapsackMemo(Item[] items, int n, int W) {
        recursiveCalls++;
        
        // Caso base
        if (n == 0 || W == 0) {
            return 0;
        }
        
        if (memo[n][W] != -1) {
            memoHits++;
            return memo[n][W];
        }
        
        int itemIndex = n - 1;
        
        if (items[itemIndex].getWeight() > W) {
            memo[n][W] = knapsackMemo(items, n - 1, W);
        } else {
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
