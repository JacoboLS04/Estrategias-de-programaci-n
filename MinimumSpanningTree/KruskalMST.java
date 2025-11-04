package MinimumSpanningTree;

import java.util.*;

public class KruskalMST {
    
    public List<Edge> findMST(Graph graph) {
        List<Edge> mst = new ArrayList<>();
        List<Edge> edges = graph.getEdges();
        
        // Ordenar aristas por peso (Greedy: escoger la más barata)
        Collections.sort(edges);
        
        UnionFind uf = new UnionFind(graph.getVertices());
        int totalCost = 0;
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ALGORITMO DE KRUSKAL (Greedy)");
        System.out.println("=".repeat(70));
        System.out.println("Estrategia: Ordenar aristas por peso y agregar la más barata");
        System.out.println("            que no forme ciclo.\n");
        System.out.println("Proceso de selección:");
        
        int step = 1;
        for (Edge edge : edges) {
            // Verificar si agregar esta arista forma un ciclo
            if (uf.union(edge.getSource(), edge.getDestination())) {
                mst.add(edge);
                totalCost += edge.getWeight();
                
                System.out.printf("%2d. ✓ ACEPTADA: %s <--> %s (Costo: %,d)\n",
                    step++,
                    graph.getMunicipalityName(edge.getSource()),
                    graph.getMunicipalityName(edge.getDestination()),
                    edge.getWeight());
                
                if (mst.size() == graph.getVertices() - 1) {
                    break; // Ya tenemos un MST completo
                }
            } else {
                System.out.printf("    ✗ Rechazada: %s <--> %s (formaría ciclo)\n",
                    graph.getMunicipalityName(edge.getSource()),
                    graph.getMunicipalityName(edge.getDestination()));
            }
        }
        
        displayResult(graph, mst, totalCost);
        return mst;
    }
    
    private void displayResult(Graph graph, List<Edge> mst, int totalCost) {
        System.out.println("\n" + "-".repeat(70));
        System.out.println("RESULTADO - ÁRBOL DE RECUBRIMIENTO MÍNIMO:");
        System.out.println("-".repeat(70));
        
        for (Edge edge : mst) {
            System.out.printf("  %s <--> %s : %,d pesos\n",
                graph.getMunicipalityName(edge.getSource()),
                graph.getMunicipalityName(edge.getDestination()),
                edge.getWeight());
        }
        
        System.out.println("-".repeat(70));
        System.out.printf("COSTO TOTAL DE INSTALACIÓN: %,d pesos\n", totalCost);
        System.out.printf("Conexiones utilizadas: %d de %d posibles\n", 
            mst.size(), graph.getEdges().size());
    }
}
