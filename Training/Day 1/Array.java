import java.util.Scanner;
import java.util.Arrays;
import java.util.Collections;
public class Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        Integer arr[] = new Integer[n];
        System.out.print("Enter elements of array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Elements of array:");
        System.out.println(Arrays.toString(arr));
        Arrays.sort(arr);
        System.out.println("Ascending order of array:");
        System.out.println(Arrays.toString(arr));
        System.out.print("Enter element to search: ");
        int key = sc.nextInt();
        int result = Arrays.binarySearch(arr, key);
        if (result >= 0) {
            System.out.println("Element found at position: " + (result + 1));
        } else {
            System.out.println("Element not found");
        }
        Arrays.sort(arr, Collections.reverseOrder());
        System.out.println("Descending order of array:");
        System.out.println(Arrays.toString(arr));
       
    }
}
