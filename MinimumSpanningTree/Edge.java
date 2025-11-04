package MinimumSpanningTree;

public class Edge implements Comparable<Edge> {
    private int source;
    private int destination;
    private int weight;
    
    public Edge(int source, int destination, int weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }
    
    public int getSource() {
        return source;
    }
    
    public int getDestination() {
        return destination;
    }
    
    public int getWeight() {
        return weight;
    }
    
    @Override
    public int compareTo(Edge other) {
        return Integer.compare(this.weight, other.weight);
    }
    
    @Override
    public String toString() {
        return String.format("(%d) -- %d pesos -- (%d)", source, weight, destination);
    }
}
