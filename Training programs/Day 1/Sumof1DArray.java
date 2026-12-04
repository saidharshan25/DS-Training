import java.util.Scanner;
public class Sumof1DArray {
    public static void main(String []args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("Enter elements of array:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Elements of array:");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        int sum=0;
        for(int i=0;i<n;i++){
            sum=sum+arr[i];
        }
        System.out.println("\nSum of array elements:"+sum);
    }
}