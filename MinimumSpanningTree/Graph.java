package MinimumSpanningTree;

import java.util.*;

public class Graph {
    private int vertices;
    private List<Edge> edges;
    private List<List<Edge>> adjacencyList;
    private Map<Integer, String> municipalityNames;
    
    public Graph(int vertices) {
        this.vertices = vertices;
        this.edges = new ArrayList<>();
        this.adjacencyList = new ArrayList<>(vertices);
        this.municipalityNames = new HashMap<>();
        
        for (int i = 0; i < vertices; i++) {
            adjacencyList.add(new ArrayList<>());
        }
    }
    
    public void setMunicipalityName(int id, String name) {
        municipalityNames.put(id, name);
    }
    
    public String getMunicipalityName(int id) {
        return municipalityNames.getOrDefault(id, "Municipio " + id);
    }
    
    public void addEdge(int source, int destination, int weight) {
        Edge edge = new Edge(source, destination, weight);
        edges.add(edge);
        adjacencyList.get(source).add(edge);
        adjacencyList.get(destination).add(new Edge(destination, source, weight));
    }
    
    public int getVertices() {
        return vertices;
    }
    
    public List<Edge> getEdges() {
        return new ArrayList<>(edges);
    }
    
    public List<Edge> getAdjacentEdges(int vertex) {
        return adjacencyList.get(vertex);
    }
    
    public void displayGraph() {
        System.out.println("\n=== GRAFO DE MUNICIPIOS ===");
        System.out.println("Municipios: " + vertices);
        System.out.println("Conexiones posibles: " + edges.size());
        System.out.println("\nConexiones:");
        for (Edge edge : edges) {
            System.out.printf("  %s <--> %s : %,d pesos\n", 
                getMunicipalityName(edge.getSource()),
                getMunicipalityName(edge.getDestination()),
                edge.getWeight());
        }
    }
}
