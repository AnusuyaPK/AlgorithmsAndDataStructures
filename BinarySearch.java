import java.text.MessageFormat;
import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the element to search: ");
        int searchElement = sc.nextInt();
        int[] array = {1,2,3,4,5,6,7};
        binarySearch(array, 0, array.length-1, searchElement); 
    }
    public static void binarySearch(int[] array, int low, int high, int searchElement) {
        // base condition:
        if(low > high) {
            System.out.println("The element is not found!!");
            return;
        }
        int mid = (low+high)/2;
        if(array[mid] == searchElement) {
            System.out.println( MessageFormat.format("The element {0} is found at index {1}", searchElement, mid) );
            return;
        } else {
            if(searchElement < array[mid]) {
                binarySearch(array, low, mid, searchElement);
            } else {
                binarySearch(array, mid+1, high, searchElement);
            }
        }
    }
}
