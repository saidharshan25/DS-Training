import java.util.Scanner;
public class Water{
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        int n=5;
        int []water = new int[n];
        System.out.print("water Comsumed in 5 days:");
        for(int i=0;i<n;i++){
            water[i]=sc.nextInt();
        }
        int target=2000;
        int sum=0;
        for(int i=0;i<n;i++){
            sum += water[i];
            if (water[i]>target){
                System.out.println("Target Achived on Day"+(i+1));
            }
            else{
                System.out.println("Target Not Achived on Day"+(i+1));
            }
            System.out.println("Cumulative Water intake:"+sum+"ml");
        }
    }
}