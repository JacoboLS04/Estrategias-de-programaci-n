package MinimumPathSum;

import java.util.*;

public class MinimumPathDP {
    
    // Solución con complejidad espacial O(m*n) para visualización completa
    public int findMinPathWithFullDP(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] dp = new int[m][n];
        
        // Caso base: celda inicial
        dp[0][0] = matrix[0][0];
        
        // Primera fila: solo se puede llegar desde la izquierda
        for (int j = 1; j < n; j++) {
            dp[0][j] = dp[0][j-1] + matrix[0][j];
        }
        
        // Primera columna: solo se puede llegar desde arriba
        for (int i = 1; i < m; i++) {
            dp[i][0] = dp[i-1][0] + matrix[i][0];
        }
        
        // Resto de celdas: min(arriba, izquierda) + costo actual
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = matrix[i][j] + Math.min(dp[i-1][j], dp[i][j-1]);
            }
        }
        
        return dp[m-1][n-1];
    }
    
    // Solución OPTIMIZADA con complejidad espacial O(n)
    public int findMinPathOptimized(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        
        // Solo necesitamos una fila para almacenar los resultados
        int[] dp = new int[n];
        
        System.out.println("\n=== SOLUCIÓN OPTIMIZADA: COMPLEJIDAD ESPACIAL O(n) ===\n");
        System.out.println("Solo mantenemos UNA fila en memoria (espacio O(n))");
        System.out.println("En lugar de matriz completa dp[m][n] (espacio O(m*n))\n");
        
        // Inicializar primera celda
        dp[0] = matrix[0][0];
        
        // Inicializar primera fila
        for (int j = 1; j < n; j++) {
            dp[j] = dp[j-1] + matrix[0][j];
        }
        
        System.out.println("Fila 0: " + Arrays.toString(dp));
        
        // Procesar fila por fila, reutilizando el array dp
        for (int i = 1; i < m; i++) {
            // Actualizar primera columna de esta fila
            dp[0] = dp[0] + matrix[i][0];
            
            // Actualizar resto de columnas
            for (int j = 1; j < n; j++) {
                // dp[j] contiene el valor de arriba (fila anterior)
                // dp[j-1] contiene el valor de la izquierda (misma fila, ya actualizado)
                dp[j] = matrix[i][j] + Math.min(dp[j], dp[j-1]);
            }
            
            System.out.println("Fila " + i + ": " + Arrays.toString(dp));
        }
        
        System.out.println("\nResultado final: dp[" + (n-1) + "] = " + dp[n-1]);
        
        return dp[n-1];
    }
    
    // Método para reconstruir el camino óptimo
    public List<String> reconstructPath(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] dp = new int[m][n];
        
        // Construir tabla DP completa
        dp[0][0] = matrix[0][0];
        
        for (int j = 1; j < n; j++) {
            dp[0][j] = dp[0][j-1] + matrix[0][j];
        }
        
        for (int i = 1; i < m; i++) {
            dp[i][0] = dp[i-1][0] + matrix[i][0];
        }
        
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = matrix[i][j] + Math.min(dp[i-1][j], dp[i][j-1]);
            }
        }
        
        // Reconstruir camino desde el final
        List<String> path = new ArrayList<>();
        int i = m - 1;
        int j = n - 1;
        
        while (i > 0 || j > 0) {
            path.add(0, "(" + i + "," + j + ")=" + matrix[i][j]);
            
            if (i == 0) {
                j--;
            } else if (j == 0) {
                i--;
            } else if (dp[i-1][j] < dp[i][j-1]) {
                i--;
            } else {
                j--;
            }
        }
        
        path.add(0, "(0,0)=" + matrix[0][0]);
        return path;
    }
    
    public int[][] getDPTable(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] dp = new int[m][n];
        
        dp[0][0] = matrix[0][0];
        
        for (int j = 1; j < n; j++) {
            dp[0][j] = dp[0][j-1] + matrix[0][j];
        }
        
        for (int i = 1; i < m; i++) {
            dp[i][0] = dp[i-1][0] + matrix[i][0];
        }
        
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = matrix[i][j] + Math.min(dp[i-1][j], dp[i][j-1]);
            }
        }
        
        return dp;
    }
}
