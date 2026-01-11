import java.util.Arrays;
import java.util.Scanner;

public class QuickSort {
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int size;
        System.out.print("Enter the size of the array for Quick Sort: ");
        size = sc.nextInt();
        int[] array = new int[size];
        System.out.println("Enter "+size+" elements:");
        for(int i=0; i<size; i++) {
            array[i] = sc.nextInt();
        }
        quickSort(array, 0, array.length-1);
        System.out.println("Sorted Array: " + Arrays.toString(array));
    }

    public static void quickSort(int[] array, int low, int high) {

        // Base Condition
        if(low >= high) {
            return;
        }

        // choose last element as pivot
        int pivotIndex = high;
        int newPivotIndex = partition(array, low, high, pivotIndex);

        //recursive sort
        quickSort(array, low, newPivotIndex-1);
        quickSort(array, newPivotIndex+1, high);

    }

    public static int partition(int[] array, int low, int high, int pivotIndex) {
        int pivot = array[pivotIndex];

        // i - end of small array
        // j - end of large array
        int i = low - 1;
        for(int j=low; j<=high; j++) {
            if(array[j] < pivot) {
                i+=1;
                swap(array, i, j);
            }
        }

        int newPivotIndex = i+1;
        swap(array, newPivotIndex, pivotIndex);
        
        return newPivotIndex;
    }

    public static void swap(int[] array, int index1, int index2) {
        int temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }
}
