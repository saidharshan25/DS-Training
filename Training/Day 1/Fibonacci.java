import java.util.Scanner;
class Fibonacci {
    static int fibonacci(int n){
        if(n==0){
            return 0;
        }
        else if(n==1){
            return 1;
        }
        else{
            return fibonacci(n-1)+fibonacci(n-2);
        }
    }
    public static void main (String [] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter number to find Fibonacci:");
        int n = sc.nextInt();
        int a=0 , b=1 ,c;
        System.out.print("Fibonacci Series:");
        for(int i=1;i<=n;i++){
            System.out.print(fibonacci(i)+" ");
        }
    }
}