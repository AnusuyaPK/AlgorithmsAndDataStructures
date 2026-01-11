import java.util.Scanner;

class Main {
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        // Selection Sort
        System.out.println("Selection Sort:");
        int[] array = getArray();
        selectionSort(array);
        printArray(array);

        // Insertion Sort
        System.out.println("Insertion Sort:");
        array = getArray();
        insertionSort(array);
        printArray(array);

        // Bubble Sort
        System.out.println("Bubble Sort:");
        array = getArray();
        bubbleSort(array);
        printArray(array);
    }
    public static void selectionSort(int[] array){
        for(int i=0; i<array.length-1; i++) {
            int minIndex = i;
            for(int j=i+1; j<array.length; j++) {
                if(array[minIndex] > array[j]) {
                    minIndex = j;
                }
            }
            swap(array, i, minIndex);
        }
    }
    public static void insertionSort(int[] array) {
        for(int i=0; i<array.length; i++) {
            int value = array[i];
            int correctIndex = 0;
            for(int j=0; j<=i; j++) {
                correctIndex = j;
                if(array[j] > value ){
                    break;
                }
            }
            int valueToUpdate = array[i];
            for(int k=correctIndex; k<=i; k++){
                int currentValue = array[k];
                array[k] = valueToUpdate;
                valueToUpdate = currentValue;
            }
        }
    }
    public static void bubbleSort(int[] array){
        for(int i=0; i<array.length; i++){
            for(int j=0; j<array.length-i-1; j++) {
                if(array[j] > array[j+1]) {
                    swap(array, j, j+1);
                }
            }
        }
    }
    public static void swap(int[] array, int index1, int index2) {
        int temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }

    public static void printArray(int[] array) {
        for(int i=0; i<array.length; i++) {
            System.out.print(array[i]+" ");
        }
        System.out.println();
    }

    public static int[] getArray() {
        System.out.println("Enter the size:");
        int size = sc.nextInt();
        int[] array = new int[size];
        System.out.println("Enter the elements to be sorted:");
        for(int i=0; i<size; i++) {
            if(sc.hasNextInt()) {
                array[i] = sc.nextInt();
            }
        }
        return array;
    }
}
