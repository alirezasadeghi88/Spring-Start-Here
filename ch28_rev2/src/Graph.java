public interface Graph<V> {
    public int getSize();
    public java.util.List<V> getVertices();
    public V getVertex(int index);
    public int getIndex(V v);
}
