package Knapsack01;

import java.util.List;

public class KnapsackVisualizer {
    
    public void displayItems(Item[] items) {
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
        System.out.println("SOLUCIÓN ÓPTIMA");
        
        System.out.println("\nProductos seleccionados: " + selectedItems);
        System.out.println("Valor total: " + totalValue);
        System.out.println("Peso total: " + totalWeight + " / " + capacity);
        System.out.println("Espacio restante: " + (capacity - totalWeight));
    }
    
}
