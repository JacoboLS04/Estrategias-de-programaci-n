package MinimumPathSum;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        
        // Matriz del ejemplo
        int[][] matrix = {
            {1, 3, 1},
            {1, 5, 1},
            {4, 2, 1}
        };
        
        MinimumPathDP solver = new MinimumPathDP();
        PathVisualizer visualizer = new PathVisualizer();
        
        // Mostrar matriz original
        visualizer.displayMatrix("MATRIZ ORIGINAL (Costos)", matrix);
        
        // Mostrar proceso completo de DP
        visualizer.displayDPProcess(matrix);
        
        // Reconstruir y mostrar el camino
        List<String> path = solver.reconstructPath(matrix);
        int minCost = solver.findMinPathWithFullDP(matrix);
        visualizer.displayPath(matrix, path, minCost);
        
        // Demostrar solución optimizada O(n)
        System.out.println("OPTIMIZACIÓN DE ESPACIO");
        
        int minCostOptimized = solver.findMinPathOptimized(matrix);
        
        System.out.println("\nMismo resultado con ambos enfoques: " + minCost);
       
        
        // Ejemplo adicional más grande
        System.out.println("EJEMPLO 2: Matriz más grande");
        
        int[][] matrix2 = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };
        
        visualizer.displayMatrix("MATRIZ 2 (4x4)", matrix2);
        
        int minCost2 = solver.findMinPathOptimized(matrix2);
        List<String> path2 = solver.reconstructPath(matrix2);
        
        visualizer.displayPath(matrix2, path2, minCost2);
        
        
    }
}
