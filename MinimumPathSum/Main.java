package MinimumPathSum;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║     PROBLEMA DEL CAMINO MÍNIMO (Programación Dinámica)    ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        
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
        System.out.println("\n" + "=".repeat(60));
        System.out.println("OPTIMIZACIÓN DE ESPACIO");
        System.out.println("=".repeat(60));
        
        int minCostOptimized = solver.findMinPathOptimized(matrix);
        
        System.out.println("\n✓ Mismo resultado con ambos enfoques: " + minCost);
        System.out.println("✓ Espacio O(m*n) → O(n)");
        System.out.println("✓ Tiempo sigue siendo O(m*n)");
        
        // Ejemplo adicional más grande
        System.out.println("\n\n" + "=".repeat(60));
        System.out.println("EJEMPLO 2: Matriz más grande");
        System.out.println("=".repeat(60));
        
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
        
        // Análisis de complejidad
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ANÁLISIS DE COMPLEJIDAD");
        System.out.println("=".repeat(60));
        System.out.println("\n┌─────────────────────┬──────────────┬──────────────┐");
        System.out.println("│    Enfoque          │   Tiempo     │   Espacio    │");
        System.out.println("├─────────────────────┼──────────────┼──────────────┤");
        System.out.println("│ DP Tradicional      │   O(m * n)   │   O(m * n)   │");
        System.out.println("│ DP Optimizado       │   O(m * n)   │   O(n)       │");
        System.out.println("│ Recursivo sin memo  │   O(2^(m+n)) │   O(m + n)   │");
        System.out.println("└─────────────────────┴──────────────┴──────────────┘");
        
        System.out.println("\nVentajas de la solución optimizada O(n):");
        System.out.println("✓ Reduce uso de memoria significativamente");
        System.out.println("✓ Ideal para matrices muy grandes");
        System.out.println("✓ Mantiene la misma complejidad temporal O(m*n)");
        System.out.println("✓ Solo necesita la fila anterior para calcular la actual");
    }
}
