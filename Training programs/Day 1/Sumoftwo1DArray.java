import java.util.Scanner;
public class Sumoftwo1DArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of array elements: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        int arr2[] = new int[n];
        System.out.println("Enter elements of array 1:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter elements of array 2:");
        for(int i = 0; i < n; i++) {
            arr2[i] = sc.nextInt();
        }
        System.out.println("Sum of two arrays:");
        for(int i = 0; i < n; i++) {
            System.out.print((arr[i] + arr2[i]) + " ");
        }
    }
}
