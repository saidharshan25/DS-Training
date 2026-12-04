import java.util.Scanner;
public class BinarySearch1{
    public static void main(String [] args){
        Scanner sc = new Scanner (System.in);
        int []arr ={10,20,30,40,45};
        System.out.println("Elements in array:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        int target;
        System.out.print("Enter element to search:");
        target = sc.nextInt();
        int low = 0 , high = arr.length-1, mid;
        while(low<=high){
            mid = (low+high)/2;
            if(arr[mid]==target){
                System.out.println("Element found and its Index is:"+(mid+1));
                break;
            }
            else if(arr[mid]<target){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
    }
}