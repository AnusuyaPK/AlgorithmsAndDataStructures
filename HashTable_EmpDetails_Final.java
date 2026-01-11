import java.util.*;

class Employee {
    int id;
    String name;
    String department;

    Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Dept: " + department;
    }
}

class HashTable {
    private int size;
    private LinkedList<Employee>[] table;

    @SuppressWarnings("unchecked")
    HashTable(int size) {
        this.size = size;
        table = new LinkedList[size];
        for (int i = 0; i < size; i++) {
            table[i] = new LinkedList<>();
        }
    }

    private int hash(int key) {
        return key % size;
    }

    void insert(Employee emp) {
        int index = hash(emp.id);
        for (Employee e : table[index]) {
            if (e.id == emp.id) {
                System.out.println("Employee ID already exists!");
                return;
            }
        }
        table[index].add(emp);
        System.out.println("Employee inserted successfully!");
    }

    void delete(int id) {
        int index = hash(id);
        Iterator<Employee> it = table[index].iterator();
        while (it.hasNext()) {
            Employee e = it.next();
            if (e.id == id) {
                it.remove();
                System.out.println("Employee deleted successfully!");
                return;
            }
        }
        System.out.println("Employee not found!");
    }

    void search(int id) {
        int index = hash(id);
        for (Employee e : table[index]) {
            if (e.id == id) {
                System.out.println("Employee Found: " + e);
                return;
            }
        }
        System.out.println("Employee not found!");
    }

    void display() {
        for (int i = 0; i < size; i++) {
            System.out.print("Bucket " + i + ": ");
            for (Employee e : table[i]) {
                System.out.print(e + " -> ");
            }
            System.out.println("null");
        }
    }
}

public class HashTable_EmpDetails_Final {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashTable ht = new HashTable(5);

        while (true) {
            System.out.println("\n1. Insert  2. Delete  3. Search  4. Display  5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    ht.insert(new Employee(id, name, dept));
                    break;

                case 2:
                    System.out.print("Enter ID to delete: ");
                    ht.delete(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    ht.search(sc.nextInt());
                    break;

                case 4:
                    ht.display();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
