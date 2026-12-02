import java.util.ArrayList;
import java.util.List;

public class UnweightedGraph <V> implements Graph<V>{
    protected List<V> vertices = new ArrayList<>();
      protected List<List<Edge>> neighbors
        = new ArrayList<>();

    protected UnweightedGraph() {
    }
}
