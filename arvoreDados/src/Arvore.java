public class Arvore<K extends Comparable<K>,V> implements Dictionary<K, V>{
    private No<K, V> root;

    public Arvore(){
        this.root = null;
    }

    @Override
    public void insert(K key, V value) {
        root = insertRecursive(root, key, value);
    }

    private No<K,V> insertRecursive(No<K,V> current, K key, V value) {
        //Se a árvore estiver vazia, ou então achar uma folha, aqui criamos um novo nó
        if (current == null) {
            return new No<>(key, value);
        }
        //Comparamos a nova chave com a chave do nó atual
        int compareResult = key.compareTo(current.key);

        if (compareResult < 0) {
            //Insere na subárvore da esquerda se a nova chave for menor
            current.left = insertRecursive(current.left, key, value);
        }
        else if (compareResult > 0) {
            // Insere na subárvore da direita se a nova chave for maior
            current.right = insertRecursive(current.right, key, value);
        }
        else{
            // Se a chave já existe, atualiza o valor
            current.value = value;
        }
        return current;
    }

    @Override
    public V lookup(K key) {
        return lookupRecursive(root, key);
    }

    private V lookupRecursive(No<K, V> current, K key) {
        //A chave não pode ser encontrada se o nó atual é nulo
        if(current == null){
            return null;
        }
        int compareResult = key.compareTo(current.key);

        if (compareResult < 0) {
            //Busca na subárvore esquerda
            return lookupRecursive(current.left, key);
        }
        else if (compareResult > 0) {
            //Busca na subárvore direita
            return lookupRecursive(current.right, key);
        }
        else{
            //A chave foi encontrada, então retorna o valor associado
            return current.value;
        }
    }

    @Override
    public void remove(K key) {
        root = removeRecursive(root, key);
    }

    private No<K,V> removeRecursive(No<K,V> current, K key) {
        if (current == null) {
            return null;
        }
        int compareResult = key.compareTo(current.key);
        if (compareResult < 0) {
            current.left = removeRecursive(current.left, key);
        }
        else if (compareResult > 0) {
            current.right = removeRecursive(current.right, key);
        }
        else{
            //Se não tem filhos, ou tem apenas um:
            if (current.left == null) {
                return current.right;
            }
            else if (current.right == null) {
                return current.left;
            }
            //Se tem dois filhos, procuramos primeiro o menor nó na subárvore direita
            No<K, V> sucessor = findMin(current.right);

            //Copia o sucessor para o nó atual:
            current.key = sucessor.key;
            current.value = sucessor.value;

            //Remove o sucessor da posição original:
            current.right = removeRecursive(current.right, sucessor.key);
        }
        return current;
    }

    private No<K,V> findMin(No<K,V> no) {
        //Encontra o nó mais a esquerda
        while(no.left != null){
            no = no.left;
        }
        return no;
    }
}
