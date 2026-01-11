import java.util.*;

class HashTable<K, V> {

    // Node class to store key-value pairs
    private class HashNode<K, V> {
        K key;
        V value;
        HashNode<K, V> next;

        public HashNode(K key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    private ArrayList<HashNode<K, V>> bucketArray; // Array of buckets
    private int numBuckets; // Capacity
    private int size;       // Current size

    public HashTable() {
        bucketArray = new ArrayList<>();
        numBuckets = 10; // default number of buckets
        size = 0;

        // Initialize buckets with null
        for (int i = 0; i < numBuckets; i++)
            bucketArray.add(null);
    }

    private int getBucketIndex(K key) {
        int hashCode = key.hashCode();
        int index = Math.abs(hashCode) % numBuckets;
        return index;
    }

    // Add key-value pair
    public void put(K key, V value) {
        int bucketIndex = getBucketIndex(key);
        HashNode<K, V> head = bucketArray.get(bucketIndex);

        // Check if key already exists
        while (head != null) {
            if (head.key.equals(key)) {
                head.value = value; // Update value
                return;
            }
            head = head.next;
        }

        // Insert key at head of chain
        size++;
        head = bucketArray.get(bucketIndex);
        HashNode<K, V> newNode = new HashNode<>(key, value);
        newNode.next = head;
        bucketArray.set(bucketIndex, newNode);

        // If load factor > 0.7, rehash
        if ((1.0 * size) / numBuckets >= 0.7) {
            rehash();
        }
    }

    // Get value for a key
    public V get(K key) {
        int bucketIndex = getBucketIndex(key);
        HashNode<K, V> head = bucketArray.get(bucketIndex);

        while (head != null) {
            if (head.key.equals(key))
                return head.value;
            head = head.next;
        }
        return null;
    }

    // Remove key-value pair
    public V remove(K key) {
        int bucketIndex = getBucketIndex(key);
        HashNode<K, V> head = bucketArray.get(bucketIndex);
        HashNode<K, V> prev = null;

        while (head != null) {
            if (head.key.equals(key))
                break;
            prev = head;
            head = head.next;
        }

        if (head == null)
            return null;

        size--;

        if (prev != null)
            prev.next = head.next;
        else
            bucketArray.set(bucketIndex, head.next);

        return head.value;
    }

    // Resize table when load factor is high
    private void rehash() {
        ArrayList<HashNode<K, V>> temp = bucketArray;
        bucketArray = new ArrayList<>();
        numBuckets = 2 * numBuckets;
        size = 0;

        for (int i = 0; i < numBuckets; i++)
            bucketArray.add(null);

        for (HashNode<K, V> headNode : temp) {
            while (headNode != null) {
                put(headNode.key, headNode.value);
                headNode = headNode.next;
            }
        }
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}

// ---------- Test Program ----------
public class HashTableDemoFromChetan {
    public static void main(String[] args) {
        HashTable<String, Integer> table = new HashTable<>();

        table.put("Apple", 10);
        table.put("Banana", 20);
        table.put("Orange", 30);
        table.put("Mango", 40);

        System.out.println("Size of table: " + table.size());
        System.out.println("Value for key 'Banana': " + table.get("Banana"));

        table.remove("Orange");
        System.out.println("After removing 'Orange', size: " + table.size());

        System.out.println("Value for key 'Orange': " + table.get("Orange"));
    }
}
