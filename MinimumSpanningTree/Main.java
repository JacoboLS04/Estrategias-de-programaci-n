package MinimumSpanningTree;

public class Main {
    public static void main(String[] args) {
        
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
        
        
    }
}
