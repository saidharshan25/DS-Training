import java.util.Scanner;
public class Marks{
    public static void main(String [] args){
        Scanner sc = new Scanner (System.in);
        int marks[], n;
        System.out.print("Enter the Number of Marks:");
        n=sc.nextInt();
        System.out.print("Enter the Marks:");
        marks = new int[n];
        for(int i=0;i<n;i++){
            marks[i]=sc.nextInt();
        }
        for(int j=0;j<=n;j++){
            for(int j=1;j<n;j++){
                int key=marks[j];
                int l=j-1;
                while(l>=0 && marks[l]>key){
                    marks[l+1]=marks[l];
                    l--;
                }
            }
            marks[l+1]=key;
        }
        System.out.println("Sorted Marks:");
        for(int i=0;i<n;i++){
            System.out.print(marks[i]+" ");
        }
    }
}
