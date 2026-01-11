/*
 * 1. Insert the keys {23, 43, 13, 27} into a hash table of size 10 using
(a) Linear Probing, (b) Chaining.
Hash function: h(k) = k % 10.
Show the final table and number of collisions.
 */
import java.util.ArrayList;
import java.util.Scanner;

// 1. Linear Probing

class HashNode<K, V> {
    K key;
    V value;

    public HashNode(K key, V value) {
        this.key = key;
        this.value = value;
    }
}

class HashTable<K, V> {

    ArrayList<HashNode> table = new ArrayList<>();
    int hashTableSize = 10;
    int collisionCount = 0;

    // initialling the table is empty 
    public HashTable() {
        for(int i=0; i<hashTableSize; i++) {
            table.add(null);
        }   
    }
    
    public V get(K key) {
        int index = getIndexfromKey(key);
        HashNode<K,V> node = table.get(index);
        if(node == null) {
            return null;
        } else {
            return node.value;
        }
    }

    public void put(V value) {
        put((K) value, value);
    }

    public void put(K key, V value){
        int index = getIndexfromKey(key);
        HashNode node = table.get(index);
        if(node == null) {
            HashNode newNode = new HashNode(key, value);
            table.add(index, newNode);
        } else {
            collisionCount+=1;
            int tempIndex = (index+1)%hashTableSize;
            while(tempIndex != index) {
                HashNode tempNode = table.get(tempIndex);
                if(tempNode == null) {
                    HashNode newNode = new HashNode(key, value);
                    table.add(tempIndex, newNode);
                    break;
                } 
                collisionCount+=1;
                tempIndex = (tempIndex+1)%hashTableSize;
            }
        }
    }

    int getIndexfromKey(K key) {
        if(key instanceof Integer) {
            return ((Integer)key) % hashTableSize;
        } else {
            int hashCode = key.hashCode();
            return hashCode % hashTableSize;
        }
    }
}


public class HashTableDemo1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        HashTable<Integer, Integer> table = new HashTable<>();
        while(true){
            System.out.println("Options:");
            System.out.println("1. Insert");
            System.out.println("2. Print Table");
            System.out.println("3. Collision Count");
            System.out.println("4. Exit");
            System.out.print("Enter Your Option: ");
            Integer option = sc.nextInt();
            if(option == 4) {
                break;
            }
            switch (option) {
                case 1:
                    System.out.println("Enter size: ");
                    Integer size = sc.nextInt();
                    System.out.print("Enter values: ");
                    while(size != 0) {
                        Integer entryValue = sc.nextInt();
                        table.put(entryValue);
                        size-=1;
                    }
                    break;
                case 2:
                    for(int i=0; i<table.hashTableSize; i++) {
                        Integer value = table.get(i);
                        if(value != null) {
                            System.out.printf("key: %d Value: %d \n", i, value);
                        } else {
                            System.out.printf("key: %d Value: -- \n", i);
                        }
                    }
                    break;
                case 3:
                    System.out.printf("Collision Count: %d\n",table.collisionCount);
                    break;
                default:
                    System.out.println("Enter valid option.");
                    break;
            }
        }

    }
}
// -----------------------
class LinearProbingHashTable {
    private int[] table;
    private int size;
    private static final int EMPTY = -1;

    public LinearProbingHashTable(int size) {
        this.size = size;
        table = new int[size];
        for (int i = 0; i < size; i++) {
            table[i] = EMPTY;
        }
    }

    private int hash(int key) {
        return key % size;
    }

    public void insert(int key) {
        int index = hash(key);

        // Linear probing
        while (table[index] != EMPTY) {
            index = (index + 1) % size;
        }
        table[index] = key;
    }

    public boolean search(int key) {
        int index = hash(key);
        int start = index;

        while (table[index] != EMPTY) {
            if (table[index] == key) return true;
            index = (index + 1) % size;

            if (index == start) return false; // full loop
        }
        return false;
    }

    public void display() {
        for (int i = 0; i < size; i++) {
            System.out.println(i + " → " + table[i]);
        }
    }

    public static void main(String[] args) {
        LinearProbingHashTable ht = new LinearProbingHashTable(7);

        ht.insert(10);
        ht.insert(20);
        ht.insert(5);
        ht.insert(15);

        ht.display();

        System.out.println("Search 20: " + ht.search(20));
        System.out.println("Search 99: " + ht.search(99));
    }
}
// --------------------