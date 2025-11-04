package MinimumSpanningTree;

public class Main {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════════════╗");
        System.out.println("║        INSTALACIÓN DE RED DE FIBRA ÓPTICA EN COLOMBIA             ║");
        System.out.println("║             Árbol de Recubrimiento Mínimo (MST)                    ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════╝");
        
        // Crear grafo con 7 municipios
        Graph graph = new Graph(7);
        
        // Nombrar los municipios
        graph.setMunicipalityName(0, "Medellín");
        graph.setMunicipalityName(1, "Envigado");
        graph.setMunicipalityName(2, "Bello");
        graph.setMunicipalityName(3, "Itagüí");
        graph.setMunicipalityName(4, "Rionegro");
        graph.setMunicipalityName(5, "Sabaneta");
        graph.setMunicipalityName(6, "La Estrella");
        
        // Agregar conexiones (costos en millones de pesos)
        graph.addEdge(0, 1, 50);   // Medellín - Envigado
        graph.addEdge(0, 2, 70);   // Medellín - Bello
        graph.addEdge(0, 3, 60);   // Medellín - Itagüí
        graph.addEdge(1, 3, 40);   // Envigado - Itagüí
        graph.addEdge(1, 4, 120);  // Envigado - Rionegro
        graph.addEdge(2, 4, 150);  // Bello - Rionegro
        graph.addEdge(3, 5, 30);   // Itagüí - Sabaneta
        graph.addEdge(3, 6, 35);   // Itagüí - La Estrella
        graph.addEdge(5, 6, 25);   // Sabaneta - La Estrella
        graph.addEdge(4, 6, 100);  // Rionegro - La Estrella
        
        graph.displayGraph();
        
        // Ejecutar Kruskal
        KruskalMST kruskal = new KruskalMST();
        kruskal.findMST(graph);
        
        // Ejecutar Prim
        PrimMST prim = new PrimMST();
        prim.findMST(graph);
        
        // Comparación de algoritmos
        System.out.println("\n" + "=".repeat(70));
        System.out.println("COMPARACIÓN: KRUSKAL vs PRIM");
        System.out.println("=".repeat(70));
        System.out.println("\n┌─────────────┬──────────────────────────────────────────────────────┐");
        System.out.println("│  KRUSKAL    │ - Mejor para grafos DISPERSOS (pocas aristas)        │");
        System.out.println("│             │ - Complejidad: O(E log E)                            │");
        System.out.println("│             │ - Ordena TODAS las aristas primero                   │");
        System.out.println("│             │ - Usa Union-Find para detectar ciclos                │");
        System.out.println("│             │ - Más simple de implementar                          │");
        System.out.println("├─────────────┼──────────────────────────────────────────────────────┤");
        System.out.println("│  PRIM       │ - Mejor para grafos DENSOS (muchas aristas)          │");
        System.out.println("│             │ - Complejidad: O(E log V) con heap                   │");
        System.out.println("│             │ - Crece el árbol desde un vértice inicial            │");
        System.out.println("│             │ - Usa Priority Queue para aristas candidatas         │");
        System.out.println("│             │ - Más eficiente en grafos densos                     │");
        System.out.println("└─────────────┴──────────────────────────────────────────────────────┘");
        
        System.out.println("\n✓ Ambos algoritmos encuentran el MISMO costo mínimo.");
        System.out.println("✓ El MST puede tener diferentes aristas pero SIEMPRE el mismo costo.");
        System.out.println("\nNOTA: Para este problema, ambos algoritmos son apropiados.");
        System.out.println("      La elección depende de la densidad del grafo de municipios.");
    }
}
