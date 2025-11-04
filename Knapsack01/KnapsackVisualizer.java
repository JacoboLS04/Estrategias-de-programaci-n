package Knapsack01;

import java.util.List;

public class KnapsackVisualizer {
    
    public void displayItems(Item[] items) {
        System.out.println("\n=== PRODUCTOS DISPONIBLES ===");
        System.out.println("┌──────┬────────┬─────────┐");
        System.out.println("│ Item │ Valor  │  Peso   │");
        System.out.println("├──────┼────────┼─────────┤");
        
        for (Item item : items) {
            System.out.printf("│  %s   │   %2d   │    %d    │\n",
                item.getName(), item.getValue(), item.getWeight());
        }
        
        System.out.println("└──────┴────────┴─────────┘");
    }
    
    public void displayDPTable(String title, int[][] table, Item[] items, int capacity) {
        System.out.println("\n" + title);
        System.out.println("=".repeat(title.length()));
        
        // Encabezado
        System.out.print("        │");
        for (int w = 0; w <= capacity; w++) {
            System.out.printf(" W=%d │", w);
        }
        System.out.println();
        
        System.out.print("────────┼");
        for (int w = 0; w <= capacity; w++) {
            System.out.print("─────┼");
        }
        System.out.println();
        
        // Fila 0 (sin items)
        System.out.print("   0    │");
        for (int w = 0; w <= capacity; w++) {
            System.out.printf("  %2d │", table[0][w]);
        }
        System.out.println();
        
        // Filas de items
        for (int i = 1; i <= items.length; i++) {
            System.out.printf(" %s(v=%d) │", items[i-1].getName(), items[i-1].getValue());
            for (int w = 0; w <= capacity; w++) {
                System.out.printf("  %2d │", table[i][w]);
            }
            System.out.println();
        }
    }
    
    public void displayResult(List<String> selectedItems, int totalValue, int totalWeight, int capacity) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("SOLUCIÓN ÓPTIMA");
        System.out.println("=".repeat(70));
        
        System.out.println("\nProductos seleccionados: " + selectedItems);
        System.out.println("Valor total: " + totalValue);
        System.out.println("Peso total: " + totalWeight + " / " + capacity);
        System.out.println("Espacio restante: " + (capacity - totalWeight));
    }
    
    public void displayComparison() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("COMPARACIÓN: MEMOIZACIÓN vs TABULACIÓN");
        System.out.println("=".repeat(70));
        
        System.out.println("\n┌───────────────────┬────────────────────┬────────────────────┐");
        System.out.println("│   Característica  │    MEMOIZACIÓN     │    TABULACIÓN      │");
        System.out.println("├───────────────────┼────────────────────┼────────────────────┤");
        System.out.println("│ Enfoque           │ Top-Down           │ Bottom-Up          │");
        System.out.println("│                   │ (Recursivo)        │ (Iterativo)        │");
        System.out.println("├───────────────────┼────────────────────┼────────────────────┤");
        System.out.println("│ Implementación    │ Más intuitiva      │ Más mecánica       │");
        System.out.println("│                   │ Sigue el problema  │ Llena tabla        │");
        System.out.println("├───────────────────┼────────────────────┼────────────────────┤");
        System.out.println("│ Complejidad       │ O(n * W) tiempo    │ O(n * W) tiempo    │");
        System.out.println("│                   │ O(n * W) espacio   │ O(n * W) espacio   │");
        System.out.println("├───────────────────┼────────────────────┼────────────────────┤");
        System.out.println("│ Overhead          │ Stack de llamadas  │ Sin recursión      │");
        System.out.println("│                   │ Mayor overhead     │ Menor overhead     │");
        System.out.println("├───────────────────┼────────────────────┼────────────────────┤");
        System.out.println("│ Casos no          │ Solo calcula lo    │ Calcula TODOS los  │");
        System.out.println("│ necesarios        │ necesario          │ subproblemas       │");
        System.out.println("├───────────────────┼────────────────────┼────────────────────┤");
        System.out.println("│ Stack Overflow    │ Posible en casos   │ No hay riesgo      │");
        System.out.println("│                   │ muy grandes        │                    │");
        System.out.println("├───────────────────┼────────────────────┼────────────────────┤");
        System.out.println("│ Eficiencia        │ Ligeramente más    │ Más eficiente en   │");
        System.out.println("│                   │ lento (recursión)  │ la práctica        │");
        System.out.println("└───────────────────┴────────────────────┴────────────────────┘");
        
        System.out.println("\n📊 VEREDICTO:");
        System.out.println("═══════════════════════════════════════════════════════════════════");
        System.out.println("✓ TABULACIÓN es MEJOR en la mayoría de casos:");
        System.out.println("  • Más eficiente (sin overhead de recursión)");
        System.out.println("  • No hay riesgo de stack overflow");
        System.out.println("  • Más fácil de optimizar espacio a O(W)");
        System.out.println("\n✓ MEMOIZACIÓN es mejor cuando:");
        System.out.println("  • No necesitas calcular TODOS los subproblemas");
        System.out.println("  • El problema es más fácil de expresar recursivamente");
        System.out.println("  • Prefieres código más intuitivo");
        System.out.println("\n✓ Ambos tienen la MISMA complejidad asintótica O(n * W)");
        System.out.println("═══════════════════════════════════════════════════════════════════");
    }
}
