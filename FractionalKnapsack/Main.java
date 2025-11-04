package FractionalKnapsack;

public class Main {
    public static void main(String[] args) {
        // Crear contenedor con peso máximo de 520 toneladas
        Container container = new Container(520);
        
        // Agregar los objetos según la tabla proporcionada
        // ID, Cantidad (q), Peso (w), Valor (v)
        container.addItem(1, 3, 210, 15);   // q=3, w=210, v=15, v/w=0.0714
        container.addItem(2, 2, 230, 50);   // q=2, w=230, v=50, v/w=0.2174
        container.addItem(3, 4, 150, 20);   // q=4, w=150, v=20, v/w=0.1333
        container.addItem(4, 5, 40, 55);    // q=5, w=40, v=55, v/w=1.3750
        container.addItem(5, 3, 80, 92);    // q=3, w=80, v=92, v/w=1.1500
        
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║     PROBLEMA DE LA MOCHILA FRACCIONARIA (GREEDY)          ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println("\nPeso máximo del contenedor: 520 toneladas\n");
        
        System.out.println("OBJETOS DISPONIBLES:");
        System.out.println("ID | Cantidad (q) | Peso (w) | Valor (v) | v/w Ratio  | Peso Total");
        System.out.println("---|--------------|----------|-----------|------------|------------");
        for (Item item : container.getItems()) {
            System.out.printf("%2d | %12.0f | %8.0f | %9.0f | %10.4f | %10.0f\n",
                item.getId(), 
                item.getQuantity(), 
                item.getWeight(), 
                item.getValue(), 
                item.getValuePerWeight(), 
                item.getTotalWeight());
        }
        
        KnapsackSolver solver = new KnapsackSolver();
        
        // Aplicar las 3 heurísticas según el orden correcto
        System.out.println("\n" + "=".repeat(80));
        System.out.println("COMPARACIÓN DE LAS 3 HEURÍSTICAS GREEDY");
        System.out.println("=".repeat(80));
        
        // Heurística 1: Maximizar valor
        solver.solveByMaxValue(container);
        
        // Heurística 2: Minimizar peso (más livianos primero)
        solver.solveByMinWeight(container);
        
        // Heurística 3: Maximizar valor/peso (ÓPTIMA para Knapsack Fraccionario)
        solver.solveByValuePerWeight(container);
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("CONCLUSIÓN: La estrategia de mayor Valor/Peso (v/w) es la ÓPTIMA");
        System.out.println("para el problema de la Mochila Fraccionaria.");
        System.out.println("=".repeat(80));
    }
}
