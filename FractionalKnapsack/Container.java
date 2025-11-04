package FractionalKnapsack;

import java.util.ArrayList;
import java.util.List;

public class Container {
    private double maxWeight;
    private List<Item> items;
    
    public Container(double maxWeight) {
        this.maxWeight = maxWeight;
        this.items = new ArrayList<>();
    }
    
    public void addItem(int id, double quantity, double weight, double value) {
        items.add(new Item(id, quantity, weight, value));
    }
    
    public double getMaxWeight() {
        return maxWeight;
    }
    
    public List<Item> getItems() {
        return new ArrayList<>(items);
    }
    
    public void displaySelectedItems() {
        System.out.println("\nRESULTADO:");
        System.out.println("ID | Cant. Disponible | Cant. Seleccionada | Fracción | Peso Usado | Valor Obtenido");
        System.out.println("---|------------------|--------------------|---------:|------------|---------------");
        
        double totalWeight = 0;
        double totalValue = 0;
        
        for (Item item : items) {
            if (item.getSelectedQuantity() > 0) {
                double itemWeight = item.getSelectedQuantity() * item.getWeight();
                double itemValue = item.getSelectedQuantity() * item.getValue();
                double fraction = item.getSelectedQuantity() / item.getQuantity();
                
                System.out.printf("%2d | %16.2f | %18.4f | %8.2f | %10.2f | %14.2f\n", 
                    item.getId(), 
                    item.getQuantity(),
                    item.getSelectedQuantity(), 
                    fraction,
                    itemWeight, 
                    itemValue);
                
                totalWeight += itemWeight;
                totalValue += itemValue;
            }
        }
        
        System.out.println("---|------------------|--------------------|---------:|------------|---------------");
        System.out.printf("                                        TOTAL: %10.2f | %14.2f\n", totalWeight, totalValue);
        System.out.printf("\nCapacidad usada: %.2f / %.2f toneladas (%.1f%%)\n", 
            totalWeight, maxWeight, (totalWeight/maxWeight)*100);
        System.out.printf("VALOR TOTAL DE LA CARGA: %.2f\n", totalValue);
    }
    
    public void resetSelection() {
        for (Item item : items) {
            item.setSelectedQuantity(0);
        }
    }
}
