import java.util.Scanner;
public class Student{
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of Marks:");
        int n = sc.nextInt();
        int marks[] = new int[n];
        System.out.print("Enter the Marks:");
        for(int i=0;i<n;i++){
            marks[i]=sc.nextInt();
        }
        System.out.println("Marks before Sorting:");
        for(int i=0;i<n;i++){
            System.out.print(marks[i]+" ");
        }
        for(int i=0;i<marks.length-1;i++){
            int min=i;
            for(int j=i+1;j<marks.length;j++){
                if(marks[j]<marks[min]){
                    min=j;
                }
            }
            int temp=marks[i];
            marks[i]=marks[min];
            marks[min]=temp;
        }
        System.out.println("\nMarks after Sorting:");
        for (int i=0;i<n;i++){
            System.out.print(marks[i]+" ");
        }
    }
}
