public class No<K, V> {
    K key;
    V value;
    No<K, V> left;
    No<K, V> right;

    public No(K key, V value) {
        this.key = key;
        this.value = value;
        this.left = null;
        this.right = null;
    }
}