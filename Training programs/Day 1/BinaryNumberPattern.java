import java.util.Scanner;
public class BinaryNumberPattern {
    public static void main (String [] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            int num=1;
            System.out.print(num + " ");
            System.out.print((num -1) + " ");
            System.out.print(num +  " ");
            System.out.print((num -1) + " ");
            System.out.println();
        }
    }
}