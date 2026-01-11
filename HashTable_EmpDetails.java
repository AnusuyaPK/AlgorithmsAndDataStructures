
import java.util.ArrayList;
import java.util.Scanner;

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

    void deleteKey(K key) {
        int index = getIndexfromKey(key);
        HashNode<K,V> node = table.get(index);
        HashNode prev = null;

        if(node == null) {
            System.out.println("The ID is not present");
            return;
        }
        while(node.key != key) {
            prev = node;
            node = node.next;
        }
        if(node == null) {
            System.out.println("The ID is not present");
            return;
        }
        if(prev == null) {
            table.add(index, null);
        } else {
            prev.next = node.next;
        }
    }

    void search(K key) {
        int index = getIndexfromKey(key);
        HashNode node = table.get(index);
        while(node != null) {
            if(node.key == key) {
                System.out.println("Employee Present");
                System.out.printf("ID: %d Name: %s \n", node.key, node.value);
                return;
            }
            node = node.next;
        }
        System.out.println("Employee Not Present");
    }
}


public class HashTable_EmpDetails {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        HashTable<Integer, String> table = new HashTable<>();
        while(true){
            System.out.println("Options:");
            System.out.println("1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Search");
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
                    while(size != 0) {
                        System.out.print("Enter Employee ID and Name: ");
                        Integer id = sc.nextInt();
                        String name = sc.next();
                        table.put(id, name);
                        size-=1;
                    }
                    break;
                case 2:
                    System.out.println("Enter Employee ID: ");
                    Integer id = sc.nextInt();
                    table.deleteKey(id);
                    break;
                case 3:
                    System.out.println("Enter Employee ID: ");
                    Integer id2 = sc.nextInt();
                    table.search(id2);
                    break;
                default:
                    System.out.println("Enter valid option.");
                    break;
            }
        }

    }
}
