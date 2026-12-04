import java.util.Scanner;
import java.util.Arrays;
public class BinarySearch {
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
        System.out.println(Arrays.toString(arr));
        Arrays.sort(arr);
        int low=0,high=n-1,mid,key;
        System.out.print("Enter element to search:");
        key=sc.nextInt();
        while(low<=high){
            mid=(low+high)/2;
            if(arr[mid]==key){
                System.out.println("Element found at position:"+(mid+1));
                break;
            }
            else if(arr[mid]<key){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
    }
}