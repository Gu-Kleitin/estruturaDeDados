public interface Dictionary<K, V>{
    void insert(K key, V value);
    V lookup(K key);
    void remove(K key);
}
