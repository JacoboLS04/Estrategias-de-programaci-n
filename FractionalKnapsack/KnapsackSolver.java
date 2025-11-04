package FractionalKnapsack;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class KnapsackSolver {
    
    // Heurística 1: Mayor valor total (maximizar valor)
    public void solveByMaxValue(Container container) {
        System.out.println("\nHEURÍSTICA 1: MAXIMIZAR VALOR");
        System.out.println("Seleccionar objetos con mayor valor primero");
        System.out.println("-".repeat(70));
        
        container.resetSelection();
        List<Item> items = new ArrayList<>(container.getItems());
        
        // Ordenar por valor descendente
        items.sort(Comparator.comparingDouble(Item::getValue).reversed());
        
        System.out.println("Orden de selección por VALOR:");
        for (Item item : items) {
            System.out.printf("  Item %d: valor=%.0f, peso=%.0f\n", 
                item.getId(), item.getValue(), item.getWeight());
        }
        
        double remainingWeight = container.getMaxWeight();
        
        for (Item item : items) {
            if (remainingWeight <= 0) break;
            
            double maxQuantityByWeight = remainingWeight / item.getWeight();
            double quantityToTake = Math.min(item.getQuantity(), maxQuantityByWeight);
            
            item.setSelectedQuantity(quantityToTake);
            remainingWeight -= quantityToTake * item.getWeight();
        }
        
        container.displaySelectedItems();
    }
    
    // Heurística 2: Menor peso (minimizar peso, más livianos primero)
    public void solveByMinWeight(Container container) {
        System.out.println("\nHEURÍSTICA 2: MINIMIZAR PESO");
        System.out.println("Seleccionar objetos más livianos primero");
        System.out.println("-".repeat(70));
        
        container.resetSelection();
        List<Item> items = new ArrayList<>(container.getItems());
        
        // Ordenar por peso ascendente
        items.sort(Comparator.comparingDouble(Item::getWeight));
        
        System.out.println("Orden de selección por PESO (menor primero):");
        for (Item item : items) {
            System.out.printf("  Item %d: peso=%.0f, valor=%.0f\n", 
                item.getId(), item.getWeight(), item.getValue());
        }
        
        double remainingWeight = container.getMaxWeight();
        
        for (Item item : items) {
            if (remainingWeight <= 0) break;
            
            double maxQuantityByWeight = remainingWeight / item.getWeight();
            double quantityToTake = Math.min(item.getQuantity(), maxQuantityByWeight);
            
            item.setSelectedQuantity(quantityToTake);
            remainingWeight -= quantityToTake * item.getWeight();
        }
        
        container.displaySelectedItems();
    }
    
    // Heurística 3: Mayor valor por unidad de peso (v/w) - ÓPTIMA
    public void solveByValuePerWeight(Container container) {
        System.out.println("\nHEURÍSTICA 3: MAXIMIZAR VALOR/PESO (v/w) - ÓPTIMA");
        System.out.println("Seleccionar objetos con mayor valor por unidad de peso");
        System.out.println("-".repeat(70));
        
        container.resetSelection();
        List<Item> items = new ArrayList<>(container.getItems());
        
        // Ordenar por valor/peso descendente
        items.sort(Comparator.comparingDouble(Item::getValuePerWeight).reversed());
        
        System.out.println("Orden de selección por VALOR/PESO:");
        for (Item item : items) {
            System.out.printf("  Item %d: v/w=%.4f, valor=%.0f, peso=%.0f\n", 
                item.getId(), item.getValuePerWeight(), item.getValue(), item.getWeight());
        }
        
        double remainingWeight = container.getMaxWeight();
        
        for (Item item : items) {
            if (remainingWeight <= 0) break;
            
            double maxQuantityByWeight = remainingWeight / item.getWeight();
            double quantityToTake = Math.min(item.getQuantity(), maxQuantityByWeight);
            
            item.setSelectedQuantity(quantityToTake);
            remainingWeight -= quantityToTake * item.getWeight();
        }
        
        container.displaySelectedItems();
    }
}
