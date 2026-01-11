/*
 Implement a hash table to store roll numbers of students using h(k) = k % 7. 
 Insert {25, 78, 42, 30, 69} using quadratic probing and display the table.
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
    int hashTableSize = 7;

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
            int collisionCount = 1;
            int tempIndex = (index+collisionCount)%hashTableSize;
            int count = 5;
            while(count != 0) {
                HashNode tempNode = table.get(tempIndex);
                if(tempNode == null) {
                    HashNode newNode = new HashNode(key, value);
                    table.add(tempIndex, newNode);
                    break;
                } 
                collisionCount+=1;
                count-=1;
                tempIndex = (tempIndex + (int)Math.pow(2, collisionCount) )%hashTableSize;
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


public class HashTable_QuadraticProbing {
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
