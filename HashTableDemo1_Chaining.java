/*
 *1. Insert the keys {23, 43, 13, 27} into a hash table of size 10 using
(a) Linear Probing, (b) Chaining.
Hash function: h(k) = k % 10.
Show the final table and number of collisions.
 */
import java.util.ArrayList;
import java.util.Scanner;
import java.util.stream.Collectors;

// 1. Chaining

class HashNode<K, V> {
    K key;
    V value;
    HashNode<K, V> next;

    public HashNode(K key, V value) {
        this.key = key;
        this.value = value;
        this.next = null;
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
    
    public ArrayList<V> get(K key) {
        int index = getIndexfromKey(key);
        HashNode<K,V> node = table.get(index);
        ArrayList<V> returnList = new ArrayList<>();
        while(node != null) {
            returnList.add(node.value);
            node = node.next;
        }
        return returnList;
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
            while(node.next != null) {
                node = node.next;
            }
            HashNode newNode = new HashNode(key, value);
            node.next = newNode;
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


public class HashTableDemo1_Chaining {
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
                        ArrayList<Integer> valueList = table.get(i);
                        if(valueList != null) {
                            String joinedOp = valueList.stream()
                                 .map(String::valueOf)   // Integer -> String
                                 .collect(Collectors.joining(" "));
                            System.out.printf("key: %d Value: %s \n", i, joinedOp);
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
