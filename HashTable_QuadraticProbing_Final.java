class HashTable_QuadraticProbing_Final {
    int size = 7;
    Integer[] table = new Integer[size];

    int hash(int key) {
        return key % size;
    }

    void insert(int key) {
        int index = hash(key);
        int i = 0;

        // Quadratic probing: (index + i*i) % size
        while (table[(index + i * i) % size] != null) {
            i++;
            if (i == size) {
                System.out.println("Hash table is full!");
                return;
            }
        }

        table[(index + i * i) % size] = key;
    }

    void display() {
        System.out.println("\nHash Table:");
        for (int i = 0; i < size; i++) {
            System.out.println("Index " + i + " -> " + table[i]);
        }
    }

    public static void main(String[] args) {
        HashTable_QuadraticProbing_Final qph = new HashTable_QuadraticProbing_Final();
        int[] keys = {25, 78, 42, 30, 69};

        System.out.print("Inserting: ");
        for (int key : keys) {
            System.out.print(key + " ");
            qph.insert(key);
        }

        qph.display();
    }
}
