import java.util.Scanner;
public class SelectionSort {
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter size of arrray:");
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
        for (int i=0;i<arr.length-1;i++){
            int min=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[min]){
                    min=j;
                }
            }
            int temp=arr[i];
            arr[i]=arr[min];
            arr[min]=temp;
        }
        System.out.println("Elements of array after sorting:");
        for (int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}