package MinimumPathSum;

public class PathVisualizer {
    
    public void displayMatrix(String title, int[][] matrix) {
        System.out.println("\n" + title);
        System.out.println("-".repeat(title.length()));
        
        for (int i = 0; i < matrix.length; i++) {
            System.out.print("[");
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%2d", matrix[i][j]);
                if (j < matrix[i].length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
    }
    
    public void displayDPProcess(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] dp = new int[m][n];
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("PROCESO DE PROGRAMACIÓN DINÁMICA (Paso a Paso)");
        System.out.println("=".repeat(60));
        System.out.println("\nFórmula: dp[i][j] = matriz[i][j] + min(dp[i-1][j], dp[i][j-1])");
        
        // Paso 1: Inicialización
        dp[0][0] = matrix[0][0];
        System.out.println("\n--- Paso 1: Celda inicial ---");
        System.out.println("dp[0][0] = " + matrix[0][0]);
        displayDPState(dp, 0, 0);
        
        // Paso 2: Primera fila
        System.out.println("\n--- Paso 2: Primera fila (solo desde izquierda) ---");
        for (int j = 1; j < n; j++) {
            dp[0][j] = dp[0][j-1] + matrix[0][j];
            System.out.printf("dp[0][%d] = dp[0][%d] + matriz[0][%d] = %d + %d = %d\n",
                j, j-1, j, dp[0][j-1], matrix[0][j], dp[0][j]);
        }
        displayDPState(dp, 0, n-1);
        
        // Paso 3: Primera columna
        System.out.println("\n--- Paso 3: Primera columna (solo desde arriba) ---");
        for (int i = 1; i < m; i++) {
            dp[i][0] = dp[i-1][0] + matrix[i][0];
            System.out.printf("dp[%d][0] = dp[%d][0] + matriz[%d][0] = %d + %d = %d\n",
                i, i-1, i, dp[i-1][0], matrix[i][0], dp[i][0]);
        }
        displayDPState(dp, m-1, 0);
        
        // Paso 4: Resto de celdas
        System.out.println("\n--- Paso 4: Resto de celdas (min de arriba o izquierda) ---");
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                int fromTop = dp[i-1][j];
                int fromLeft = dp[i][j-1];
                int minPath = Math.min(fromTop, fromLeft);
                dp[i][j] = matrix[i][j] + minPath;
                
                System.out.printf("dp[%d][%d] = matriz[%d][%d] + min(dp[%d][%d], dp[%d][%d])\n",
                    i, j, i, j, i-1, j, i, j-1);
                System.out.printf("         = %d + min(%d, %d) = %d + %d = %d\n",
                    matrix[i][j], fromTop, fromLeft, matrix[i][j], minPath, dp[i][j]);
            }
        }
        
        System.out.println("\n--- Tabla DP Final ---");
        displayDPState(dp, m-1, n-1);
    }
    
    private void displayDPState(int[][] dp, int highlightI, int highlightJ) {
        for (int i = 0; i < dp.length; i++) {
            System.out.print("[");
            for (int j = 0; j < dp[i].length; j++) {
                if (dp[i][j] == 0) {
                    System.out.print(" ?");
                } else {
                    System.out.printf("%2d", dp[i][j]);
                }
                
                if (i == highlightI && j == highlightJ) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
                
                if (j < dp[i].length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
    }
    
    public void displayPath(int[][] matrix, java.util.List<String> path, int totalCost) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("CAMINO MÍNIMO ENCONTRADO");
        System.out.println("=".repeat(60));
        System.out.println("\nCamino: " + String.join(" → ", path));
        System.out.println("\nCosto total: " + totalCost);
    }
}
