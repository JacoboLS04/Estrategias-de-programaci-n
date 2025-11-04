package Knapsack01;

import java.util.*;

public class KnapsackTabulation {
    private int[][] dp;
    
    public int solve(Item[] items, int capacity) {
        int n = items.length;
        dp = new int[n + 1][capacity + 1];
        
        System.out.println("ENFOQUE 2: TABULACIÓN (Bottom-Up)");
        
        for (int i = 0; i <= n; i++) {
            dp[i][0] = 0;
        }
        for (int w = 0; w <= capacity; w++) {
            dp[0][w] = 0;
        }
        
        
        for (int i = 1; i <= n; i++) {
            Item currentItem = items[i - 1];
            
            for (int w = 1; w <= capacity; w++) {
                if (currentItem.getWeight() > w) {
                    dp[i][w] = dp[i - 1][w];
                } else {
                    int includeItem = currentItem.getValue() + dp[i - 1][w - currentItem.getWeight()];
                    int excludeItem = dp[i - 1][w];
                    dp[i][w] = Math.max(includeItem, excludeItem);
                }
            }
            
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
