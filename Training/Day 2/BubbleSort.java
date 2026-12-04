import java.util.Scanner;
public class BubbleSort {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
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
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
            System.out.println("\nElements of array after pass "+(i+1)+":");
            for(int k=0;k<n;k++){
                System.out.print(arr[k]+" ");
            }
        }
        System.out.println("\nElements of array after sorting:");
        for (int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}