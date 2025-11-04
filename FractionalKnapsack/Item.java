package FractionalKnapsack;

public class Item {
    private int id;
    private double quantity;
    private double weight;
    private double value;
    private double selectedQuantity;
    
    public Item(int id, double quantity, double weight, double value) {
        this.id = id;
        this.quantity = quantity;
        this.weight = weight;
        this.value = value;
        this.selectedQuantity = 0;
    }
    
    public int getId() {
        return id;
    }
    
    public double getQuantity() {
        return quantity;
    }
    
    public double getWeight() {
        return weight;
    }
    
    public double getValue() {
        return value;
    }
    
    public double getSelectedQuantity() {
        return selectedQuantity;
    }
    
    public void setSelectedQuantity(double selectedQuantity) {
        this.selectedQuantity = selectedQuantity;
    }
    
    public double getValuePerWeight() {
        return value / weight;
    }
    
    public double getTotalWeight() {
        return quantity * weight;
    }
    
    public double getTotalValue() {
        return quantity * value;
    }
    
    @Override
    public String toString() {
        return String.format("Item %d: q=%.2f, w=%.2f, v=%.2f, v/w=%.2f", 
            id, quantity, weight, value, getValuePerWeight());
    }
}
