import java.util.Scanner;
public class Salary {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of employees: ");
        int emp = sc.nextInt();
        int arr[] = new int[emp];
        System.out.println("Enter the salaries:");
        for(int i=0;i<emp;i++){
            arr[i] = sc.nextInt();
        }
        int high=arr[0];
        int low=arr[0];
        for(int i=1;i<emp;i++){
            if(arr[i]>high){
                high=arr[i];
            }
            if(arr[i]<low){
                low=arr[i];
            }
        }
        System.out.println("Highest Salary: " + high);
        System.out.println("Lowest Salary: " + low);
        sc.close();
    }
}