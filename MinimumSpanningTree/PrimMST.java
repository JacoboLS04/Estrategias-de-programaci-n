package MinimumSpanningTree;

import java.util.*;

public class PrimMST {
    
    public List<Edge> findMST(Graph graph) {
        List<Edge> mst = new ArrayList<>();
        boolean[] visited = new boolean[graph.getVertices()];
        PriorityQueue<Edge> pq = new PriorityQueue<>();
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ALGORITMO DE PRIM (Greedy)");
        System.out.println("=".repeat(70));
        System.out.println("Estrategia: Desde un vértice inicial, siempre agregar la arista");
        System.out.println("            más barata que conecte con un nuevo municipio.\n");
        
        // Comenzar desde el vértice 0
        int startVertex = 0;
        visited[startVertex] = true;
        System.out.printf("Iniciando desde: %s\n\n", graph.getMunicipalityName(startVertex));
        System.out.println("Proceso de selección:");
        
        // Agregar todas las aristas del vértice inicial a la cola de prioridad
        for (Edge edge : graph.getAdjacentEdges(startVertex)) {
            pq.offer(edge);
        }
        
        int totalCost = 0;
        int step = 1;
        
        while (!pq.isEmpty() && mst.size() < graph.getVertices() - 1) {
            Edge edge = pq.poll();
            
            // Si el destino ya fue visitado, saltarlo (evita ciclos)
            if (visited[edge.getDestination()]) {
                continue;
            }
            
            // Agregar arista al MST
            mst.add(edge);
            totalCost += edge.getWeight();
            visited[edge.getDestination()] = true;
            
            System.out.printf("%2d. ✓ Conectar: %s <--> %s (Costo: %,d)\n",
                step++,
                graph.getMunicipalityName(edge.getSource()),
                graph.getMunicipalityName(edge.getDestination()),
                edge.getWeight());
            
            // Agregar todas las aristas del nuevo vértice visitado
            for (Edge adjacentEdge : graph.getAdjacentEdges(edge.getDestination())) {
                if (!visited[adjacentEdge.getDestination()]) {
                    pq.offer(adjacentEdge);
                }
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
