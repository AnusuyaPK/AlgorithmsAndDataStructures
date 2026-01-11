import java.util.Scanner;

class DoubleHashTable {
    int size = 10;
    Integer[] table = new Integer[size];
    int deleted = -1; // marker for deleted slot

    // Primary hash function
    int hash1(int key) {
        return key % size;
    }

    // Secondary hash function
    int hash2(int key) {
        return 7 - (key % 7);
    }

    // Insert operation
    void insert(int key) {
        int index = hash1(key);
        int step = hash2(key);
        int i = 0;

        while (table[(index + i * step) % size] != null && table[(index + i * step) % size] != deleted) {
            i++;
            if (i == size) {
                System.out.println("Hash table is full!");
                return;
            }
        }
        table[(index + i * step) % size] = key;
        System.out.println("Inserted " + key);
    }

    // Search operation
    void search(int key) {
        int index = hash1(key);
        int step = hash2(key);
        int i = 0;

        while (table[(index + i * step) % size] != null && i < size) {
            if (table[(index + i * step) % size] == key) {
                System.out.println("Found " + key + " at index " + ((index + i * step) % size));
                return;
            }
            i++;
        }
        System.out.println("Not found!");
    }

    // Delete operation
    void delete(int key) {
        int index = hash1(key);
        int step = hash2(key);
        int i = 0;

        while (table[(index + i * step) % size] != null && i < size) {
            if (table[(index + i * step) % size] == key) {
                table[(index + i * step) % size] = deleted;
                System.out.println("Deleted " + key);
                return;
            }
            i++;
        }
        System.out.println("Not found!");
    }

    // Display hash table
    void display() {
        System.out.println("\nHash Table:");
        for (int i = 0; i < size; i++) {
            System.out.println(i + " -> " + table[i]);
        }
    }
}

public class DoubleHashing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DoubleHashTable ht = new DoubleHashTable();

        while (true) {
            System.out.println("\n1. Insert  2. Search  3. Delete  4. Display  5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();  

            if (choice == 5) break;

            switch (choice) {
                case 1:
                    System.out.print("Enter key to insert: ");
                    ht.insert(sc.nextInt());
                    break;
                case 2:
                    System.out.print("Enter key to search: ");
                    ht.search(sc.nextInt());
                    break;
                case 3:
                    System.out.print("Enter key to delete: ");
                    ht.delete(sc.nextInt());
                    break;
                case 4:
                    ht.display();
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }
}
