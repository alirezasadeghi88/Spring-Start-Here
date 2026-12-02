import java.util.ArrayList;
import java.util.List;

public class UnweightedGraph <V> implements Graph<V>{
    protected List<V> vertices = new ArrayList<>();
      protected List<List<Edge>> neighbors
        = new ArrayList<>();

    protected UnweightedGraph() {
    }

    protected UnweightedGraph(V[] vertices, int[][] edges) {
        for (int i = 0; i < vertices.length; i++)
            addVertex(vertices[i]);

        createAdjacencyLists(edges, vertices.length);
    }

    protected UnweightedGraph(List<V> vertices, List<Edge> edges) {
        for (int i = 0; i < vertices.size(); i++)
            addVertex(vertices.get(i));
        createAdjacencyLists(edges, vertices.size());
    }

    protected UnweightedGraph(List<Edge> edges, int numberOfVertices) {
        for (int i = 0; i < numberOfVertices; i++)
            addVertex((V)(Integer.valueOf(i)));

        createAdjacencyLists(edges, numberOfVertices);
    }

    protected UnweightedGraph(int[][] edges, int numberOfVertices) {
          for (int i = 0; i < numberOfVertices; i++)
              addVertex((V)(Integer.valueOf(i)));
          createAdjacencyLists(edges, numberOfVertices);
    }
}
